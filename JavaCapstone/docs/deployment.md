# Deployment & Docker Instructions

## Prerequisites
- Docker & Docker Compose
- Java 21+ & Maven 3.9+ (for standalone local dev)
- Node.js 18+ (for frontend dev)

## Quick Start with Docker Compose
To launch the entire platform (PostgreSQL DB, Spring Boot Backend, Nginx + React Frontend):

```bash
# 1. Copy environment template
cp .env.example .env

# 2. Add your OpenAI API key to .env (optional)
# OPENAI_API_KEY=sk-...

# 3. Start all services in detached mode
docker compose up -d --build
```

Access services:
- **Frontend App**: `http://localhost` or `http://localhost:5173`
- **Backend REST API**: `http://localhost:8080/api/health`
- **PostgreSQL Database**: `localhost:5432`

## Local Bare-Metal Execution

### Backend
```bash
cd backend
mvn clean spring-boot:run
```

### Frontend
```bash
cd frontend
npm install
npm run dev
```
