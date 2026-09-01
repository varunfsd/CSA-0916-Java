# AI Code Translator - Enterprise Polyglot Developer Platform

An AI-powered, multi-language **Code Translator** web application that converts source code between programming languages while preserving original logic, algorithm structures, variable scope, error handling, and performance characteristics.

---

## Technical Stack

### Backend
- **Core Framework**: Java 21+ with Spring Boot 3.2.5
- **Data Persistence**: Spring Data JPA, Hibernate, PostgreSQL & embedded H2 DB
- **Database Migrations**: Flyway Migration Engine
- **Build Tool**: Apache Maven 3.9+
- **APIs & Validation**: Spring Web, Bean Validation (`jakarta.validation`)

### Frontend
- **Framework**: React 18, TypeScript, Vite
- **Styling**: Tailwind CSS, Lucide React Icons
- **Code Editor**: Monaco Editor (`@monaco-editor/react`)
- **Diff Comparison**: Monaco Side-by-Side Diff Editor

### Infrastructure
- **Containerization**: Docker, Docker Compose, Nginx

---

## Key Features

1. **Multi-Language Logic Conversion**:
   - Supports 12 primary languages: **Java, Python, C, C++, JavaScript, TypeScript, C#, Go, Rust, Kotlin, PHP, Swift**.
2. **Side-by-Side Monaco Diff Editor**:
   - Visual comparison mode comparing source code vs translated code highlighting structural changes.
3. **Developer Utilities**:
   - One-click copy with feedback toast.
   - Code download using language-specific file extensions (`.java`, `.py`, `.cpp`, `.ts`, `.rs`, `.go`, etc.).
   - Language Swap button (`←→`).
   - Clear source code & format.
4. **Pre-Built Sample Programs**:
   - Hello World, Fibonacci Recursion, Simple Calculator, Palindrome Verification, Binary Search, Quick Sort.
5. **Translation History**:
   - Full persistence with preview, date/time timestamps, execution metrics, single record restoration, and deletion.
6. **Graceful Fallback / Demo Mode**:
   - Integrates live LLM APIs (`OPENAI_API_KEY`) or operates via an intelligent built-in simulation converter when unconfigured.

---

## Project Structure

```text
ai-code-translator/
├── backend/                  # Spring Boot 3 Java Application
│   ├── src/main/java/        # Layered Java Architecture (Controller, Service, Entity, DTO, Config)
│   ├── src/main/resources/   # Application YAMLs & Flyway Migration Scripts
│   ├── src/test/java/        # JUnit 5 & MockMvc Test Suite
│   ├── pom.xml               # Maven Dependencies
│   └── Dockerfile            # Multi-stage Java Container Build
│
├── frontend/                 # React 18 + TypeScript Web App
│   ├── src/                  # Components, Hooks, Services, Types
│   ├── package.json          # Dependencies & Scripts
│   ├── vite.config.ts        # Vite + Proxy Config
│   ├── tailwind.config.js    # Tailwind Styling System
│   ├── nginx.conf            # Nginx Reverse Proxy Config
│   └── Dockerfile            # Multi-stage Web Container Build
│
├── database/                 # Flyway Schema Migrations
│   └── migrations/
│
├── docs/                     # Detailed Technical Documentation
│   ├── architecture.md
│   ├── api.md
│   ├── database.md
│   ├── ai-translation.md
│   └── deployment.md
│
├── docker-compose.yml        # Full-stack Container Orchestration
├── .env.example              # Environment Configuration Template
├── .gitignore                # Git Exclusions
└── README.md                 # System Overview & Getting Started
```

---

## Quick Start

### 1. Running with Docker Compose (Recommended)
```bash
# Clone or navigate to the root directory
cd ai-code-translator

# Copy environment template
cp .env.example .env

# Start PostgreSQL, Backend, and Frontend containers
docker compose up -d --build
```
- **Frontend App**: http://localhost
- **Backend API**: http://localhost:8080/api/health

### 2. Manual Bare-Metal Execution

#### Backend (Spring Boot)
```bash
cd backend

# Execute unit tests
mvn test

# Start server on http://localhost:8080
mvn spring-boot:run
```

#### Frontend (React + Vite)
```bash
cd frontend

# Install node dependencies
npm install

# Start Vite dev server on http://localhost:5173
npm run dev
```

---

## API Summary

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `POST` | `/api/translate` | Translate source code |
| `GET` | `/api/translations` | List translation history |
| `GET` | `/api/translations/{id}` | Get single translation record |
| `DELETE` | `/api/translations/{id}` | Delete history record |
| `GET` | `/api/languages` | Get supported languages |
| `GET` | `/api/examples/{language}` | Load sample programs |
| `GET` | `/api/health` | Application & AI health status |

---

## Verification & Testing

Both backend and frontend are fully tested and verified:
- **Backend**: `mvn test` (10/10 JUnit 5 & MockMvc tests pass cleanly).
- **Frontend**: `npm run build` (Clean TypeScript & Vite bundle compilation).
