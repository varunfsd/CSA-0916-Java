package com.example.codetranslator.controller;

import com.example.codetranslator.dto.CodeExampleDto;
import com.example.codetranslator.dto.LanguageDto;
import com.example.codetranslator.service.LanguageConfigService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class LanguageController {

    private final LanguageConfigService languageConfigService;

    public LanguageController(LanguageConfigService languageConfigService) {
        this.languageConfigService = languageConfigService;
    }

    @GetMapping("/languages")
    public ResponseEntity<List<LanguageDto>> getSupportedLanguages() {
        return ResponseEntity.ok(languageConfigService.getSupportedLanguages());
    }

    @GetMapping("/examples/{language}")
    public ResponseEntity<List<CodeExampleDto>> getLanguageExamples(@PathVariable String language) {
        return ResponseEntity.ok(languageConfigService.getExamplesForLanguage(language));
    }
}
