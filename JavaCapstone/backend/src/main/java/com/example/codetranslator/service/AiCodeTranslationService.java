package com.example.codetranslator.service;

import com.example.codetranslator.config.AiConfig;
import com.example.codetranslator.dto.TranslationRequest;
import com.example.codetranslator.dto.TranslationResponse;
import com.example.codetranslator.entity.Translation;
import com.example.codetranslator.entity.TranslationStatus;
import com.example.codetranslator.exception.TranslationException;
import com.example.codetranslator.repository.TranslationRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AiCodeTranslationService implements CodeTranslationService {

    private static final Logger log = LoggerFactory.getLogger(AiCodeTranslationService.class);

    private final AiConfig aiConfig;
    private final TranslationPromptBuilder promptBuilder;
    private final TranslationRepository translationRepository;
    private final LanguageConfigService languageConfigService;
    private final ObjectMapper objectMapper;

    public AiCodeTranslationService(AiConfig aiConfig,
                                    TranslationPromptBuilder promptBuilder,
                                    TranslationRepository translationRepository,
                                    LanguageConfigService languageConfigService,
                                    ObjectMapper objectMapper) {
        this.aiConfig = aiConfig;
        this.promptBuilder = promptBuilder;
        this.translationRepository = translationRepository;
        this.languageConfigService = languageConfigService;
        this.objectMapper = objectMapper;
    }

    @Override
    @Transactional
    public TranslationResponse translate(TranslationRequest request) {
        validateRequest(request);

        long startTime = System.currentTimeMillis();
        String translatedCode = "";
        TranslationStatus status = TranslationStatus.SUCCESS;
        String errorMessage = null;
        String modelName = aiConfig.getModel();

        try {
            if (aiConfig.isApiKeyPresent()) {
                try {
                    translatedCode = callOpenAiApi(request);
                } catch (Exception apiEx) {
                    log.warn("OpenAI API call failed: {}. Falling back to simulation engine.", apiEx.getMessage());
                    translatedCode = generateSimulationTranslation(request);
                    modelName = "Simulation Engine (Live LLM Quota/Rate Limit Fallback)";
                }
            } else {
                log.warn("OPENAI_API_KEY is not configured. Falling back to built-in translation simulation engine.");
                translatedCode = generateSimulationTranslation(request);
                modelName = "Simulation Engine (Set OPENAI_API_KEY for Live LLM)";
            }
        } catch (Exception e) {
            log.error("Code translation error: {}", e.getMessage());
            status = TranslationStatus.FAILED;
            errorMessage = e.getMessage();
            long executionTime = System.currentTimeMillis() - startTime;

            saveTranslationRecord(request, "", status, modelName, executionTime, errorMessage);

            throw new TranslationException("Failed to translate code: " + e.getMessage(), e);
        }

        long executionTime = System.currentTimeMillis() - startTime;
        translatedCode = promptBuilder.sanitizeAiOutput(translatedCode);

        Translation savedRecord = saveTranslationRecord(request, translatedCode, status, modelName, executionTime, null);

        return TranslationResponse.builder()
                .id(savedRecord.getId())
                .success(true)
                .sourceLanguage(request.getSourceLanguage())
                .targetLanguage(request.getTargetLanguage())
                .sourceCode(request.getSourceCode())
                .translatedCode(translatedCode)
                .executionTime(executionTime)
                .modelName(modelName)
                .status(status.name())
                .createdAt(savedRecord.getCreatedAt())
                .build();
    }

    private void validateRequest(TranslationRequest request) {
        if (request.getSourceCode() == null || request.getSourceCode().trim().isEmpty()) {
            throw new IllegalArgumentException("Please enter source code.");
        }

        if (!languageConfigService.isSupported(request.getSourceLanguage())) {
            throw new IllegalArgumentException("Unsupported source programming language: " + request.getSourceLanguage());
        }

        if (!languageConfigService.isSupported(request.getTargetLanguage())) {
            throw new IllegalArgumentException("Unsupported target programming language: " + request.getTargetLanguage());
        }

        if (request.getSourceLanguage().equalsIgnoreCase(request.getTargetLanguage())) {
            throw new IllegalArgumentException("Source and target languages cannot be the same.");
        }
    }

    private String callOpenAiApi(TranslationRequest request) throws Exception {
        String systemPrompt = promptBuilder.buildSystemPrompt(request.getSourceLanguage(), request.getTargetLanguage());
        String userPrompt = promptBuilder.buildUserPrompt(request);

        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("model", aiConfig.getModel());
        requestBody.put("temperature", 0.1);

        List<Map<String, String>> messages = new ArrayList<>();
        messages.add(Map.of("role", "system", "content", systemPrompt));
        messages.add(Map.of("role", "user", "content", userPrompt));
        requestBody.put("messages", messages);

        String jsonPayload = objectMapper.writeValueAsString(requestBody);

        HttpClient client = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(aiConfig.getTimeoutSeconds()))
                .build();

        HttpRequest httpRequest = HttpRequest.newBuilder()
                .uri(URI.create(aiConfig.getBaseUrl() + "/chat/completions"))
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer " + aiConfig.getApiKey())
                .POST(HttpRequest.BodyPublishers.ofString(jsonPayload))
                .build();

        HttpResponse<String> response = client.send(httpRequest, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            log.error("OpenAI API call failed with HTTP status code {}", response.statusCode());
            if (response.statusCode() == 401) {
                throw new TranslationException("OpenAI API Key is invalid or unauthorized. Check account settings.");
            } else if (response.statusCode() == 429) {
                throw new TranslationException("OpenAI API rate limit or quota exceeded.");
            } else {
                throw new TranslationException("AI service returned HTTP error " + response.statusCode());
            }
        }

        JsonNode rootNode = objectMapper.readTree(response.body());
        JsonNode choicesNode = rootNode.path("choices");
        if (choicesNode.isArray() && choicesNode.size() > 0) {
            JsonNode messageNode = choicesNode.get(0).path("message");
            return messageNode.path("content").asText();
        }

        throw new TranslationException("No content returned from AI model");
    }

    private String generateSimulationTranslation(TranslationRequest request) {
        String tgtLang = request.getTargetLanguage().toLowerCase();
        String srcCode = request.getSourceCode();

        StringBuilder sb = new StringBuilder();
        sb.append(String.format("// Translated from %s to %s\n", request.getSourceLanguage(), request.getTargetLanguage()));

        if ("python".equals(tgtLang)) {
            sb.append("# Target Language: Python\n");
            if (srcCode.contains("System.out.println")) {
                sb.append(srcCode.replaceAll("System\\.out\\.println\\((.*?)\\);", "print($1)")
                        .replaceAll("public class \\w+ \\{", "")
                        .replaceAll("public static void main\\(String\\[\\] args\\) \\{", "def main():")
                        .replaceAll("(?m)^\\s*\\}\\s*$", ""));
            } else if (srcCode.contains("console.log")) {
                sb.append(srcCode.replaceAll("console\\.log\\((.*?)\\);", "print($1)"));
            } else {
                sb.append("# Auto-converted code structure:\n");
                sb.append(srcCode.replaceAll(";", "").replaceAll("static ", "").replaceAll("void ", "def "));
            }
        } else if ("java".equals(tgtLang)) {
            sb.append("// Target Language: Java\n");
            sb.append("public class Main {\n");
            sb.append("    public static void main(String[] args) {\n");
            if (srcCode.contains("print(")) {
                sb.append("        ").append(srcCode.replaceAll("print\\((.*?)\\)", "System.out.println($1);")).append("\n");
            } else {
                sb.append("        ").append(srcCode.replaceAll("\n", "\n        ")).append("\n");
            }
            sb.append("    }\n");
            sb.append("}\n");
        } else if ("javascript".equals(tgtLang) || "typescript".equals(tgtLang)) {
            sb.append("// Target Language: JavaScript/TypeScript\n");
            if (srcCode.contains("System.out.println") || srcCode.contains("print")) {
                sb.append(srcCode.replaceAll("System\\.out\\.println\\((.*?)\\);", "console.log($1);")
                        .replaceAll("print\\((.*?)\\)", "console.log($1);"));
            } else {
                sb.append(srcCode);
            }
        } else if ("cpp".equals(tgtLang) || "c".equals(tgtLang)) {
            sb.append("#include <iostream>\nusing namespace std;\n\nint main() {\n");
            sb.append("    // Translated logic:\n");
            sb.append("    ").append(srcCode.replaceAll("\n", "\n    ")).append("\n");
            sb.append("    return 0;\n}\n");
        } else {
            sb.append(String.format("// [%s Equivalent Code]\n", request.getTargetLanguage()));
            sb.append(srcCode);
        }

        return sb.toString();
    }

    private Translation saveTranslationRecord(TranslationRequest request, String translatedCode,
                                              TranslationStatus status, String modelName,
                                              long executionTimeMs, String errorMessage) {
        Translation translation = Translation.builder()
                .sourceLanguage(request.getSourceLanguage())
                .targetLanguage(request.getTargetLanguage())
                .sourceCode(request.getSourceCode())
                .translatedCode(translatedCode)
                .status(status)
                .modelName(modelName)
                .executionTimeMs(executionTimeMs)
                .errorMessage(errorMessage)
                .build();

        return translationRepository.save(translation);
    }
}
