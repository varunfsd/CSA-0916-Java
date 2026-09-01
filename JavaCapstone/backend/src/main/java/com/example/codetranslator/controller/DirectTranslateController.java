package com.example.codetranslator.controller;

import com.example.codetranslator.dto.TranslationRequest;
import com.example.codetranslator.dto.TranslationResponse;
import com.example.codetranslator.service.CodeTranslationService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/translate")
public class DirectTranslateController {

    private final CodeTranslationService translationService;

    public DirectTranslateController(CodeTranslationService translationService) {
        this.translationService = translationService;
    }

    @PostMapping
    public ResponseEntity<TranslationResponse> translateCode(@Valid @RequestBody TranslationRequest request) {
        TranslationResponse response = translationService.translate(request);
        return ResponseEntity.ok(response);
    }
}
