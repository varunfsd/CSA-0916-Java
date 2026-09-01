package com.example.codetranslator.service;

import com.example.codetranslator.dto.TranslationRequest;
import org.springframework.stereotype.Component;

@Component
public class TranslationPromptBuilder {

    public String buildSystemPrompt(String sourceLanguage, String targetLanguage) {
        boolean isTargetEnglish = "english".equalsIgnoreCase(targetLanguage);
        boolean isSourceEnglish = "english".equalsIgnoreCase(sourceLanguage);

        if (isTargetEnglish || isSourceEnglish) {
            return String.format("""
                    You are an elite polyglot translator and senior software engineer specializing in natural human text, technical documentation, code comments, and programming languages.
                    Your task is to translate content from %s into accurate, fluent, and natural %s.

                    CRITICAL TRANSLATION INSTRUCTIONS:
                    1. FLUENCY & NATURAL PHRASING: Translate into grammatically correct, natural, and idiomatic %s. Avoid awkward literal or word-for-word translations.
                    2. PRESERVE INTENT & MEANING: Faithfully capture the exact meaning, context, tone, and intent of the original text.
                    3. PRESERVE UNTRANSLATABLE LITERALS: Preserve proper names, numbers, dates, URLs, email addresses, code tokens, variable names, path names, and technical terms without translating or altering them.
                    4. STRUCTURAL & FORMATTING INTEGRITY: Maintain all original formatting, paragraph breaks, line breaks, bullet points, lists, code fences, and punctuation.
                    5. NO HALLUCINATION OR OMISSIONS: Do NOT invent, extrapolate, or add information not present in the original input. Do NOT omit any information.
                    6. CLEAN OUTPUT: Output ONLY the translated result. Do NOT include introductory text (e.g., "Here is the translation:") or trailing explanations.
                    """,
                    sourceLanguage, targetLanguage, targetLanguage);
        }

        return String.format("""
                You are an expert polyglot software engineer and code translator.
                Your task is to translate source code, technical text, and comments from %s into equivalent, idiomatic, syntactically valid %s.

                CRITICAL CODE & TEXT TRANSLATION RULES:
                1. ACCURACY & LOGIC: Preserve exact program logic, algorithms, control flow, math operations, and variable meanings.
                2. SYNTAX & IDIOMS: Convert language-specific syntax, type declarations, keywords, and standard library calls to idiomatic %s equivalents.
                3. NATURAL COMMENTS: Translate code comments, docstrings, and embedded text into natural, fluent %s while preserving original meaning and formatting.
                4. LITERAL PRESERVATION: Keep variable names, proper names, numbers, URLs, email addresses, and static string literals consistent unless translation is explicitly requested.
                5. STRUCTURAL INTEGRITY: Maintain code structure, line breaks, indentation, and formatting.
                6. NO HALLUCINATION OR OMISSIONS: Do NOT add extra code or drop existing logic/comments.
                7. CLEAN OUTPUT ONLY: Output ONLY the raw translated target content. Do NOT wrap output in conversational preamble or Markdown fences (such as ```%s).
                """,
                sourceLanguage, targetLanguage, targetLanguage, targetLanguage, targetLanguage.toLowerCase());
    }

    public String buildUserPrompt(TranslationRequest request) {
        return String.format("""
                Source Language: %s
                Target Language: %s

                Content to Translate:
                %s

                Generate equivalent %s output while preserving original meaning, structure, and functionality.
                """,
                request.getSourceLanguage(),
                request.getTargetLanguage(),
                request.getSourceCode(),
                request.getTargetLanguage());
    }

    public String sanitizeAiOutput(String rawOutput) {
        if (rawOutput == null) return "";

        String trimmed = rawOutput.trim();

        // Strip conversational preambles
        trimmed = trimmed.replaceAll("(?i)^(Here is the (translated )?(code|text|translation):?|Translation:?|Sure,!?\\s*here is[^\\n]*:?)\\s*", "");

        // Strip leading code fences like ```python or ```
        if (trimmed.startsWith("```")) {
            int firstNewlineIndex = trimmed.indexOf('\n');
            if (firstNewlineIndex != -1) {
                trimmed = trimmed.substring(firstNewlineIndex + 1);
            } else {
                trimmed = trimmed.replace("```", "");
            }
        }

        // Strip trailing code fences
        if (trimmed.endsWith("```")) {
            trimmed = trimmed.substring(0, trimmed.length() - 3);
        }

        return trimmed.trim();
    }
}
