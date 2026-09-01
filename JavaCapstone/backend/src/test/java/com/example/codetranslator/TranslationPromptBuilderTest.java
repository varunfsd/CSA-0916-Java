package com.example.codetranslator;

import com.example.codetranslator.dto.TranslationRequest;
import com.example.codetranslator.service.TranslationPromptBuilder;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TranslationPromptBuilderTest {

    private TranslationPromptBuilder promptBuilder;

    @BeforeEach
    void setUp() {
        promptBuilder = new TranslationPromptBuilder();
    }

    @Test
    @DisplayName("buildSystemPrompt should contain source and target languages")
    void testBuildSystemPrompt() {
        String prompt = promptBuilder.buildSystemPrompt("Java", "Python");
        assertNotNull(prompt);
        assertTrue(prompt.contains("Java"));
        assertTrue(prompt.contains("Python"));
        assertTrue(prompt.contains("CRITICAL CODE & TEXT TRANSLATION RULES"));
    }

    @Test
    @DisplayName("buildSystemPrompt for English target should contain natural language instructions")
    void testBuildSystemPromptEnglishTarget() {
        String prompt = promptBuilder.buildSystemPrompt("Spanish", "English");
        assertNotNull(prompt);
        assertTrue(prompt.contains("FLUENCY & NATURAL PHRASING"));
        assertTrue(prompt.contains("PRESERVE UNTRANSLATABLE LITERALS"));
    }

    @Test
    @DisplayName("sanitizeAiOutput should strip markdown code fences")
    void testSanitizeAiOutputWithFences() {
        String rawOutput = "```python\nprint('Hello World')\n```";
        String sanitized = promptBuilder.sanitizeAiOutput(rawOutput);
        assertEquals("print('Hello World')", sanitized);
    }

    @Test
    @DisplayName("sanitizeAiOutput should strip conversational preambles")
    void testSanitizeAiOutputPreamble() {
        String rawOutput = "Here is the translation:\nThis is natural English text.";
        String sanitized = promptBuilder.sanitizeAiOutput(rawOutput);
        assertEquals("This is natural English text.", sanitized);
    }

    @Test
    @DisplayName("sanitizeAiOutput should handle raw text without fences or preambles")
    void testSanitizeAiOutputRaw() {
        String rawOutput = "print('Hello World')";
        String sanitized = promptBuilder.sanitizeAiOutput(rawOutput);
        assertEquals("print('Hello World')", sanitized);
    }
}
