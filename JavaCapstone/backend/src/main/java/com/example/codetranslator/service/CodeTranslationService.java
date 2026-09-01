package com.example.codetranslator.service;

import com.example.codetranslator.dto.TranslationRequest;
import com.example.codetranslator.dto.TranslationResponse;

public interface CodeTranslationService {

    /**
     * Translates source code from source language to target language.
     *
     * @param request Translation request containing source code and languages
     * @return Translation response with translated code and performance metrics
     */
    TranslationResponse translate(TranslationRequest request);
}
