# Architecture Overview - AI Code Translator

## Layered System Architecture

The AI Code Translator follows a decoupled, clean layered architecture:

```
[ User Browser ]
       │
       ▼ (HTTPS / REST)
[ React 18 + TS Frontend (Vite + Nginx) ]
       │
       ▼ (REST API)
[ Spring Boot 3 Backend Controller ]
       │
       ├──► [ CodeTranslationService (AI Abstraction) ]
       │            │
       │            ├─► [ OpenAI / LLM API (Live Model) ]
       │            └─► [ Built-in Simulation Engine (Fallback) ]
       │
       └──► [ TranslationHistoryService ] ──► [ JPA Repository ] ──► [ PostgreSQL / H2 DB ]
```

## Core Backend Modules
- **`controller`**: Handles HTTP requests, Bean Validation (`@Valid`), RFC-7807 global exception handling.
- **`service`**: Implements translation logic, prompt engineering, supported language configuration, and history persistence.
- **`repository`**: Spring Data JPA abstraction over Flyway-managed PostgreSQL / H2 database.
- **`config`**: Configures CORS headers, OpenAI settings, and application profiles (`dev`, `prod`).

## Core Frontend Components
- **Monaco Editor Panel**: Dual editor setup providing syntax highlighting, line count, character count, auto-formatting.
- **Monaco Diff Viewer**: Side-by-side diff comparison mode.
- **History Drawer**: Manages past translation records with instant restore.
