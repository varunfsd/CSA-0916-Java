package com.example.codetranslator.service;

import com.example.codetranslator.dto.TranslationHistoryDto;
import com.example.codetranslator.dto.TranslationResponse;
import com.example.codetranslator.entity.Translation;
import com.example.codetranslator.exception.ResourceNotFoundException;
import com.example.codetranslator.repository.TranslationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TranslationHistoryService {

    private final TranslationRepository translationRepository;

    public TranslationHistoryService(TranslationRepository translationRepository) {
        this.translationRepository = translationRepository;
    }

    @Transactional(readOnly = true)
    public List<TranslationHistoryDto> getAllHistory() {
        return translationRepository.findAllByOrderByCreatedAtDesc().stream()
                .map(this::mapToHistoryDto)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public TranslationResponse getTranslationById(String id) {
        Translation translation = translationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Translation history not found with ID: " + id));

        return mapToResponseDto(translation);
    }

    @Transactional
    public void deleteTranslationById(String id) {
        if (!translationRepository.existsById(id)) {
            throw new ResourceNotFoundException("Translation history not found with ID: " + id);
        }
        translationRepository.deleteById(id);
    }

    @Transactional
    public void clearAllHistory() {
        translationRepository.deleteAll();
    }

    private TranslationHistoryDto mapToHistoryDto(Translation translation) {
        String srcSnippet = getSnippet(translation.getSourceCode(), 100);
        String tgtSnippet = getSnippet(translation.getTranslatedCode(), 100);

        return TranslationHistoryDto.builder()
                .id(translation.getId())
                .sourceLanguage(translation.getSourceLanguage())
                .targetLanguage(translation.getTargetLanguage())
                .sourceCodeSnippet(srcSnippet)
                .translatedCodeSnippet(tgtSnippet)
                .status(translation.getStatus().name())
                .executionTime(translation.getExecutionTimeMs())
                .createdAt(translation.getCreatedAt())
                .build();
    }

    private TranslationResponse mapToResponseDto(Translation translation) {
        return TranslationResponse.builder()
                .id(translation.getId())
                .success(translation.getErrorMessage() == null)
                .sourceLanguage(translation.getSourceLanguage())
                .targetLanguage(translation.getTargetLanguage())
                .sourceCode(translation.getSourceCode())
                .translatedCode(translation.getTranslatedCode())
                .executionTime(translation.getExecutionTimeMs())
                .modelName(translation.getModelName())
                .status(translation.getStatus().name())
                .errorMessage(translation.getErrorMessage())
                .createdAt(translation.getCreatedAt())
                .build();
    }

    private String getSnippet(String code, int maxLength) {
        if (code == null) return "";
        String singleLine = code.replaceAll("\\s+", " ").trim();
        if (singleLine.length() <= maxLength) return singleLine;
        return singleLine.substring(0, maxLength) + "...";
    }
}
