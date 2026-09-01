package com.example.codetranslator.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class TranslationRequest {

    @NotBlank(message = "Source language is required")
    @Size(max = 50, message = "Source language must not exceed 50 characters")
    private String sourceLanguage;

    @NotBlank(message = "Target language is required")
    @Size(max = 50, message = "Target language must not exceed 50 characters")
    private String targetLanguage;

    @NotBlank(message = "Source code cannot be empty")
    @Size(max = 50000, message = "Source code exceeds the maximum allowed size of 50,000 characters")
    private String sourceCode;

    private Boolean explain;

    public TranslationRequest() {}

    public TranslationRequest(String sourceLanguage, String targetLanguage, String sourceCode, Boolean explain) {
        this.sourceLanguage = sourceLanguage;
        this.targetLanguage = targetLanguage;
        this.sourceCode = sourceCode;
        this.explain = explain;
    }

    public String getSourceLanguage() { return sourceLanguage; }
    public void setSourceLanguage(String sourceLanguage) { this.sourceLanguage = sourceLanguage; }

    public String getTargetLanguage() { return targetLanguage; }
    public void setTargetLanguage(String targetLanguage) { this.targetLanguage = targetLanguage; }

    public String getSourceCode() { return sourceCode; }
    public void setSourceCode(String sourceCode) { this.sourceCode = sourceCode; }

    public Boolean getExplain() { return explain; }
    public void setExplain(Boolean explain) { this.explain = explain; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private String sourceLanguage;
        private String targetLanguage;
        private String sourceCode;
        private Boolean explain;

        public Builder sourceLanguage(String sourceLanguage) { this.sourceLanguage = sourceLanguage; return this; }
        public Builder targetLanguage(String targetLanguage) { this.targetLanguage = targetLanguage; return this; }
        public Builder sourceCode(String sourceCode) { this.sourceCode = sourceCode; return this; }
        public Builder explain(Boolean explain) { this.explain = explain; return this; }

        public TranslationRequest build() {
            return new TranslationRequest(sourceLanguage, targetLanguage, sourceCode, explain);
        }
    }
}
