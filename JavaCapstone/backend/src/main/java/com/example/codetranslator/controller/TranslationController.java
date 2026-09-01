package com.example.codetranslator.controller;

import com.example.codetranslator.dto.TranslationHistoryDto;
import com.example.codetranslator.dto.TranslationRequest;
import com.example.codetranslator.dto.TranslationResponse;
import com.example.codetranslator.service.CodeTranslationService;
import com.example.codetranslator.service.TranslationHistoryService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/translations")
public class TranslationController {

    private final CodeTranslationService translationService;
    private final TranslationHistoryService historyService;

    public TranslationController(CodeTranslationService translationService, TranslationHistoryService historyService) {
        this.translationService = translationService;
        this.historyService = historyService;
    }

    @PostMapping
    public ResponseEntity<TranslationResponse> translateCode(@Valid @RequestBody TranslationRequest request) {
        TranslationResponse response = translationService.translate(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/translate")
    public ResponseEntity<TranslationResponse> translateCodeLegacyEndpoint(@Valid @RequestBody TranslationRequest request) {
        TranslationResponse response = translationService.translate(request);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping
    public ResponseEntity<List<TranslationHistoryDto>> getTranslationHistory() {
        List<TranslationHistoryDto> history = historyService.getAllHistory();
        return ResponseEntity.ok(history);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TranslationResponse> getTranslationById(@PathVariable String id) {
        TranslationResponse translation = historyService.getTranslationById(id);
        return ResponseEntity.ok(translation);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTranslationById(@PathVariable String id) {
        historyService.deleteTranslationById(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping
    public ResponseEntity<Void> clearAllHistory() {
        historyService.clearAllHistory();
        return ResponseEntity.noContent().build();
    }
}
