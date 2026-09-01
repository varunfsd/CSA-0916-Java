package com.example.codetranslator.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "app.ai.openai")
public class AiConfig {

    private String apiKey;
    private String model = "codestral-latest";
    private String baseUrl = "https://api.mistral.ai/v1";
    private int timeoutSeconds = 60;

    public AiConfig() {}

    public String getApiKey() {
        if (apiKey != null && !apiKey.trim().isEmpty()) {
            return apiKey.trim();
        }
        String key = System.getProperty("MISTRAL_API_KEY");
        if (key == null || key.trim().isEmpty()) key = System.getProperty("MISTRALAI_API_KEY");
        if (key == null || key.trim().isEmpty()) key = System.getProperty("OPENAI_API_KEY");
        if (key == null || key.trim().isEmpty()) key = System.getenv("MISTRAL_API_KEY");
        if (key == null || key.trim().isEmpty()) key = System.getenv("MISTRALAI_API_KEY");
        if (key == null || key.trim().isEmpty()) key = System.getenv("OPENAI_API_KEY");
        return key != null ? key.trim() : "";
    }

    public void setApiKey(String apiKey) { this.apiKey = apiKey; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public String getBaseUrl() { return baseUrl; }
    public void setBaseUrl(String baseUrl) { this.baseUrl = baseUrl; }

    public int getTimeoutSeconds() { return timeoutSeconds; }
    public void setTimeoutSeconds(int timeoutSeconds) { this.timeoutSeconds = timeoutSeconds; }

    public boolean isApiKeyPresent() {
        String key = getApiKey();
        return key != null && !key.trim().isEmpty();
    }
}
