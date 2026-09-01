# REST API Documentation - AI Code Translator

Base URL: `/api`

## 1. Translate Code
**Endpoint:** `POST /api/translate` or `POST /api/translations/translate`

**Request Body:**
```json
{
  "sourceLanguage": "java",
  "targetLanguage": "python",
  "sourceCode": "public class Main {\n    public static void main(String[] args) {\n        System.out.println(\"Hello World\");\n    }\n}"
}
```

**Response (200 OK):**
```json
{
  "id": "e4a7d3f2-1b9c-4d5e-8f6a-7b8c9d0e1f2a",
  "success": true,
  "sourceLanguage": "java",
  "targetLanguage": "python",
  "sourceCode": "...",
  "translatedCode": "print(\"Hello World\")",
  "executionTime": 145,
  "modelName": "gpt-4o-mini",
  "status": "SUCCESS",
  "createdAt": "2026-08-21T08:00:00"
}
```

## 2. Get Translation History
**Endpoint:** `GET /api/translations`

**Response (200 OK):**
```json
[
  {
    "id": "e4a7d3f2-1b9c-4d5e-8f6a-7b8c9d0e1f2a",
    "sourceLanguage": "java",
    "targetLanguage": "python",
    "sourceCodeSnippet": "public class Main...",
    "translatedCodeSnippet": "print(\"Hello World\")...",
    "status": "SUCCESS",
    "executionTime": 145,
    "createdAt": "2026-08-21T08:00:00"
  }
]
```

## 3. Get Single Translation
**Endpoint:** `GET /api/translations/{id}`

## 4. Delete Translation Record
**Endpoint:** `DELETE /api/translations/{id}`

## 5. Supported Languages
**Endpoint:** `GET /api/languages`

## 6. Sample Code Examples
**Endpoint:** `GET /api/examples/{language}`

## 7. System Health Status
**Endpoint:** `GET /api/health`
