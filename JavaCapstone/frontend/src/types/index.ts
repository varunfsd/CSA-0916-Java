export interface Language {
  id: string;
  name: string;
  extension: string;
  monacoId: string;
  icon: string;
}

export interface CodeExample {
  id: string;
  title: string;
  description: string;
  language: string;
  code: string;
}

export interface TranslationRequest {
  sourceLanguage: string;
  targetLanguage: string;
  sourceCode: string;
  explain?: boolean;
}

export interface TranslationResponse {
  id: string;
  success: boolean;
  sourceLanguage: string;
  targetLanguage: string;
  sourceCode: string;
  translatedCode: string;
  executionTime: number;
  modelName: string;
  status: string;
  errorMessage?: string;
  createdAt: string;
}

export interface TranslationHistoryItem {
  id: string;
  sourceLanguage: string;
  targetLanguage: string;
  sourceCodeSnippet: string;
  translatedCodeSnippet: string;
  status: string;
  executionTime: number;
  createdAt: string;
}

export interface HealthStatus {
  status: string;
  version: string;
  timestamp: string;
  details: {
    database: string;
    aiService: {
      configured: boolean;
      model: string;
      status: string;
    };
  };
}
