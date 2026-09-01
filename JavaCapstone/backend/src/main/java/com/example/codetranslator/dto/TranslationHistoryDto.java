package com.example.codetranslator.dto;

import java.time.LocalDateTime;

public class TranslationHistoryDto {

    private String id;
    private String sourceLanguage;
    private String targetLanguage;
    private String sourceCodeSnippet;
    private String translatedCodeSnippet;
    private String status;
    private long executionTime;
    private LocalDateTime createdAt;

    public TranslationHistoryDto() {}

    public TranslationHistoryDto(String id, String sourceLanguage, String targetLanguage,
                                 String sourceCodeSnippet, String translatedCodeSnippet,
                                 String status, long executionTime, LocalDateTime createdAt) {
        this.id = id;
        this.sourceLanguage = sourceLanguage;
        this.targetLanguage = targetLanguage;
        this.sourceCodeSnippet = sourceCodeSnippet;
        this.translatedCodeSnippet = translatedCodeSnippet;
        this.status = status;
        this.executionTime = executionTime;
        this.createdAt = createdAt;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getSourceLanguage() { return sourceLanguage; }
    public void setSourceLanguage(String sourceLanguage) { this.sourceLanguage = sourceLanguage; }

    public String getTargetLanguage() { return targetLanguage; }
    public void setTargetLanguage(String targetLanguage) { this.targetLanguage = targetLanguage; }

    public String getSourceCodeSnippet() { return sourceCodeSnippet; }
    public void setSourceCodeSnippet(String sourceCodeSnippet) { this.sourceCodeSnippet = sourceCodeSnippet; }

    public String getTranslatedCodeSnippet() { return translatedCodeSnippet; }
    public void setTranslatedCodeSnippet(String translatedCodeSnippet) { this.translatedCodeSnippet = translatedCodeSnippet; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public long getExecutionTime() { return executionTime; }
    public void setExecutionTime(long executionTime) { this.executionTime = executionTime; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private String id;
        private String sourceLanguage;
        private String targetLanguage;
        private String sourceCodeSnippet;
        private String translatedCodeSnippet;
        private String status;
        private long executionTime;
        private LocalDateTime createdAt;

        public Builder id(String id) { this.id = id; return this; }
        public Builder sourceLanguage(String sourceLanguage) { this.sourceLanguage = sourceLanguage; return this; }
        public Builder targetLanguage(String targetLanguage) { this.targetLanguage = targetLanguage; return this; }
        public Builder sourceCodeSnippet(String sourceCodeSnippet) { this.sourceCodeSnippet = sourceCodeSnippet; return this; }
        public Builder translatedCodeSnippet(String translatedCodeSnippet) { this.translatedCodeSnippet = translatedCodeSnippet; return this; }
        public Builder status(String status) { this.status = status; return this; }
        public Builder executionTime(long executionTime) { this.executionTime = executionTime; return this; }
        public Builder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }

        public TranslationHistoryDto build() {
            return new TranslationHistoryDto(id, sourceLanguage, targetLanguage, sourceCodeSnippet, translatedCodeSnippet, status, executionTime, createdAt);
        }
    }
}
