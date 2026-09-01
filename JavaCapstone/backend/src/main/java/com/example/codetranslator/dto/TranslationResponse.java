package com.example.codetranslator.dto;

import java.time.LocalDateTime;

public class TranslationResponse {

    private String id;
    private boolean success;
    private String sourceLanguage;
    private String targetLanguage;
    private String sourceCode;
    private String translatedCode;
    private long executionTime;
    private String modelName;
    private String status;
    private String errorMessage;
    private LocalDateTime createdAt;

    public TranslationResponse() {}

    public TranslationResponse(String id, boolean success, String sourceLanguage, String targetLanguage,
                               String sourceCode, String translatedCode, long executionTime, String modelName,
                               String status, String errorMessage, LocalDateTime createdAt) {
        this.id = id;
        this.success = success;
        this.sourceLanguage = sourceLanguage;
        this.targetLanguage = targetLanguage;
        this.sourceCode = sourceCode;
        this.translatedCode = translatedCode;
        this.executionTime = executionTime;
        this.modelName = modelName;
        this.status = status;
        this.errorMessage = errorMessage;
        this.createdAt = createdAt;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public boolean isSuccess() { return success; }
    public void setSuccess(boolean success) { this.success = success; }

    public String getSourceLanguage() { return sourceLanguage; }
    public void setSourceLanguage(String sourceLanguage) { this.sourceLanguage = sourceLanguage; }

    public String getTargetLanguage() { return targetLanguage; }
    public void setTargetLanguage(String targetLanguage) { this.targetLanguage = targetLanguage; }

    public String getSourceCode() { return sourceCode; }
    public void setSourceCode(String sourceCode) { this.sourceCode = sourceCode; }

    public String getTranslatedCode() { return translatedCode; }
    public void setTranslatedCode(String translatedCode) { this.translatedCode = translatedCode; }

    public long getExecutionTime() { return executionTime; }
    public void setExecutionTime(long executionTime) { this.executionTime = executionTime; }

    public String getModelName() { return modelName; }
    public void setModelName(String modelName) { this.modelName = modelName; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getErrorMessage() { return errorMessage; }
    public void setErrorMessage(String errorMessage) { this.errorMessage = errorMessage; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private String id;
        private boolean success;
        private String sourceLanguage;
        private String targetLanguage;
        private String sourceCode;
        private String translatedCode;
        private long executionTime;
        private String modelName;
        private String status;
        private String errorMessage;
        private LocalDateTime createdAt;

        public Builder id(String id) { this.id = id; return this; }
        public Builder success(boolean success) { this.success = success; return this; }
        public Builder sourceLanguage(String sourceLanguage) { this.sourceLanguage = sourceLanguage; return this; }
        public Builder targetLanguage(String targetLanguage) { this.targetLanguage = targetLanguage; return this; }
        public Builder sourceCode(String sourceCode) { this.sourceCode = sourceCode; return this; }
        public Builder translatedCode(String translatedCode) { this.translatedCode = translatedCode; return this; }
        public Builder executionTime(long executionTime) { this.executionTime = executionTime; return this; }
        public Builder modelName(String modelName) { this.modelName = modelName; return this; }
        public Builder status(String status) { this.status = status; return this; }
        public Builder errorMessage(String errorMessage) { this.errorMessage = errorMessage; return this; }
        public Builder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }

        public TranslationResponse build() {
            return new TranslationResponse(id, success, sourceLanguage, targetLanguage, sourceCode, translatedCode, executionTime, modelName, status, errorMessage, createdAt);
        }
    }
}
