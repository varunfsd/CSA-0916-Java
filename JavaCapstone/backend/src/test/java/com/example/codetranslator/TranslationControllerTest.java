package com.example.codetranslator;

import com.example.codetranslator.dto.TranslationRequest;
import com.example.codetranslator.dto.TranslationResponse;
import com.example.codetranslator.service.CodeTranslationService;
import com.example.codetranslator.service.TranslationHistoryService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.Collections;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("dev")
class TranslationControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private CodeTranslationService translationService;

    @MockBean
    private TranslationHistoryService historyService;

    @Test
    @DisplayName("POST /api/translate should return translation response")
    void testTranslateCodeSuccess() throws Exception {
        TranslationRequest request = TranslationRequest.builder()
                .sourceLanguage("java")
                .targetLanguage("python")
                .sourceCode("System.out.println(\"Hello World\");")
                .build();

        TranslationResponse mockResponse = TranslationResponse.builder()
                .id("test-id-123")
                .success(true)
                .sourceLanguage("java")
                .targetLanguage("python")
                .sourceCode(request.getSourceCode())
                .translatedCode("print(\"Hello World\")")
                .executionTime(120)
                .modelName("gpt-4o-mini")
                .status("SUCCESS")
                .createdAt(LocalDateTime.now())
                .build();

        when(translationService.translate(any(TranslationRequest.class))).thenReturn(mockResponse);

        mockMvc.perform(post("/api/translate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.sourceLanguage").value("java"))
                .andExpect(jsonPath("$.targetLanguage").value("python"))
                .andExpect(jsonPath("$.translatedCode").value("print(\"Hello World\")"));
    }

    @Test
    @DisplayName("POST /api/translate should return 400 when source code is empty")
    void testTranslateCodeEmptySourceCode() throws Exception {
        TranslationRequest request = TranslationRequest.builder()
                .sourceLanguage("java")
                .targetLanguage("python")
                .sourceCode("")
                .build();

        mockMvc.perform(post("/api/translate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.error").value("Validation Error"));
    }

    @Test
    @DisplayName("GET /api/translations should return history list")
    void testGetTranslationHistory() throws Exception {
        when(historyService.getAllHistory()).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/api/translations"))
                .andExpect(status().isOk())
                .andExpect(content().json("[]"));
    }

    @Test
    @DisplayName("GET /api/health should return health status")
    void testGetHealthStatus() throws Exception {
        mockMvc.perform(get("/api/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("UP"));
    }
}
