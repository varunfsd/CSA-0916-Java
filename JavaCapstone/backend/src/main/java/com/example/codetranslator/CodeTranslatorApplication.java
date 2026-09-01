package com.example.codetranslator;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

@SpringBootApplication
public class CodeTranslatorApplication {

    private static final Logger log = LoggerFactory.getLogger(CodeTranslatorApplication.class);

    public static void main(String[] args) {
        loadDotEnv();
        SpringApplication.run(CodeTranslatorApplication.class, args);
    }

    private static void loadDotEnv() {
        List<Path> candidatePaths = List.of(
            Paths.get(".env"),
            Paths.get("../.env"),
            Paths.get("backend/.env")
        );

        for (Path path : candidatePaths) {
            if (Files.exists(path)) {
                try {
                    log.info("Loading environment configuration from {}", path.toAbsolutePath());
                    List<String> lines = Files.readAllLines(path);
                    for (String line : lines) {
                        line = line.trim();
                        if (line.isEmpty() || line.startsWith("#")) {
                            continue;
                        }
                        int eqIndex = line.indexOf('=');
                        if (eqIndex > 0) {
                            String key = line.substring(0, eqIndex).trim();
                            String value = line.substring(eqIndex + 1).trim();

                            if ((value.startsWith("\"") && value.endsWith("\"")) ||
                                (value.startsWith("'") && value.endsWith("'"))) {
                                value = value.substring(1, value.length() - 1);
                            }

                            if (System.getProperty(key) == null && System.getenv(key) == null) {
                                System.setProperty(key, value);
                            }
                        }
                    }
                    break;
                } catch (Exception e) {
                    log.warn("Could not parse .env file at {}: {}", path, e.getMessage());
                }
            }
        }
    }
}
