# Database Schema & Migrations - AI Code Translator

## Flyway Migrations
Migration scripts reside in `src/main/resources/db/migration` and `database/migrations/`.

### Migration `V1__create_translations_table.sql`
```sql
CREATE TABLE IF NOT EXISTS translations (
    id VARCHAR(36) PRIMARY KEY,
    source_language VARCHAR(50) NOT NULL,
    target_language VARCHAR(50) NOT NULL,
    source_code TEXT NOT NULL,
    translated_code TEXT,
    status VARCHAR(20) NOT NULL,
    model_name VARCHAR(100),
    execution_time_ms BIGINT NOT NULL DEFAULT 0,
    error_message TEXT,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX IF NOT EXISTS idx_translations_created_at ON translations(created_at DESC);
CREATE INDEX IF NOT EXISTS idx_translations_status ON translations(status);
CREATE INDEX IF NOT EXISTS idx_translations_src_tgt ON translations(source_language, target_language);
```

## Profiles
- **`dev`**: Embedded H2 in-memory DB (`jdbc:h2:mem:translator_db`), Flyway optional/disabled for ultra-fast development and testing.
- **`prod`**: PostgreSQL 16 managed database with Flyway schema migration execution.
