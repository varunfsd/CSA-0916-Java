# AI Code Translation & Prompt Engineering

## Translation Engine Abstraction
The core translation layer is abstracted via `CodeTranslationService`:

```java
public interface CodeTranslationService {
    TranslationResponse translate(TranslationRequest request);
}
```

The primary implementation `AiCodeTranslationService` inspects the environment configuration (`OPENAI_API_KEY`, `AI_MODEL`).

- **Live Mode**: Executes HTTP POST calls to OpenAI Chat Completions API using system & user prompts constructed by `TranslationPromptBuilder`.
- **Fallback Simulation Mode**: If no API key is provided, gracefully converts language structures natively without breaking application operations or tests.

## Prompt Engineering Strategy (`TranslationPromptBuilder`)
System prompts enforce strict polyglot rules:
1. **Logic Preservation**: Original algorithm structure, variables, loops, and math operations are retained.
2. **Library Replacement**: Standard library functions (e.g. `System.out.println` vs `print` vs `console.log`) are idiomatic.
3. **Markdown Sanitization**: `sanitizeAiOutput` automatically strips code fences (```python ... ```) so only pure executable code displays in Monaco Editor.
