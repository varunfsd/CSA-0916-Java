package com.example.codetranslator;

import com.example.codetranslator.config.AiConfig;
import com.example.codetranslator.dto.TranslationRequest;
import com.example.codetranslator.dto.TranslationResponse;
import com.example.codetranslator.entity.Translation;
import com.example.codetranslator.entity.TranslationStatus;
import com.example.codetranslator.exception.TranslationException;
import com.example.codetranslator.repository.TranslationRepository;
import com.example.codetranslator.service.AiCodeTranslationService;
import com.example.codetranslator.service.LanguageConfigService;
import com.example.codetranslator.service.TranslationPromptBuilder;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

class AiCodeTranslationServiceTest {

    @Mock
    private AiConfig aiConfig;

    @Mock
    private TranslationRepository translationRepository;

    private LanguageConfigService languageConfigService;
    private TranslationPromptBuilder promptBuilder;
    private AiCodeTranslationService service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        languageConfigService = new LanguageConfigService();
        promptBuilder = new TranslationPromptBuilder();
        service = new AiCodeTranslationService(aiConfig, promptBuilder, translationRepository, languageConfigService, new ObjectMapper());
    }

    @Test
    @DisplayName("translate should throw IllegalArgumentException when source and target languages are identical")
    void testSameLanguageError() {
        TranslationRequest request = TranslationRequest.builder()
                .sourceLanguage("java")
                .targetLanguage("java")
                .sourceCode("int x = 5;")
                .build();

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> service.translate(request));
        assertEquals("Source and target languages cannot be the same.", ex.getMessage());
    }

    @Test
    @DisplayName("translate should throw IllegalArgumentException when source code is blank")
    void testEmptyCodeError() {
        TranslationRequest request = TranslationRequest.builder()
                .sourceLanguage("java")
                .targetLanguage("python")
                .sourceCode("   ")
                .build();

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> service.translate(request));
        assertEquals("Please enter source code.", ex.getMessage());
    }

    @Test
    @DisplayName("translate in simulation mode should succeed and save translation record")
    void testSimulationTranslationSuccess() {
        when(aiConfig.isApiKeyPresent()).thenReturn(false);
        when(aiConfig.getModel()).thenReturn("gpt-4o-mini");

        Translation mockTranslation = Translation.builder()
                .id("sim-id-1")
                .sourceLanguage("java")
                .targetLanguage("python")
                .sourceCode("System.out.println(\"Hi\");")
                .translatedCode("print(\"Hi\")")
                .status(TranslationStatus.SUCCESS)
                .executionTimeMs(50L)
                .createdAt(LocalDateTime.now())
                .build();

        when(translationRepository.save(any(Translation.class))).thenReturn(mockTranslation);

        TranslationRequest request = TranslationRequest.builder()
                .sourceLanguage("java")
                .targetLanguage("python")
                .sourceCode("System.out.println(\"Hi\");")
                .build();

        TranslationResponse response = service.translate(request);

        assertNotNull(response);
        assertTrue(response.isSuccess());
        assertEquals("java", response.getSourceLanguage());
        assertEquals("python", response.getTargetLanguage());
        assertNotNull(response.getTranslatedCode());
    }
}
