package com.example.codetranslator.controller;

import com.example.codetranslator.config.AiConfig;
import com.example.codetranslator.dto.HealthStatusDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/health")
public class HealthController {

    private final AiConfig aiConfig;

    public HealthController(AiConfig aiConfig) {
        this.aiConfig = aiConfig;
    }

    @GetMapping
    public ResponseEntity<HealthStatusDto> getHealthStatus() {
        Map<String, Object> details = new HashMap<>();
        details.put("database", "UP");

        Map<String, Object> aiDetails = new HashMap<>();
        aiDetails.put("configured", aiConfig.isApiKeyPresent());
        aiDetails.put("model", aiConfig.getModel());
        aiDetails.put("status", aiConfig.isApiKeyPresent() ? "LIVE_LLM_READY" : "SIMULATION_MODE_READY");

        details.put("aiService", aiDetails);

        HealthStatusDto health = HealthStatusDto.builder()
                .status("UP")
                .version("1.0.0")
                .timestamp(LocalDateTime.now())
                .details(details)
                .build();

        return ResponseEntity.ok(health);
    }
}
