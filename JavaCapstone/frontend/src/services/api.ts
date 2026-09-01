import axios from 'axios';
import {
  Language,
  CodeExample,
  TranslationRequest,
  TranslationResponse,
  TranslationHistoryItem,
  HealthStatus,
} from '../types';

const API_BASE = '/api';

const client = axios.create({
  baseURL: API_BASE,
  headers: {
    'Content-Type': 'application/json',
  },
  timeout: 60000,
});

export const api = {
  async translateCode(request: TranslationRequest): Promise<TranslationResponse> {
    const response = await client.post<TranslationResponse>('/translate', request);
    return response.data;
  },

  async getLanguages(): Promise<Language[]> {
    const response = await client.get<Language[]>('/languages');
    return response.data;
  },

  async getExamples(language: string): Promise<CodeExample[]> {
    const response = await client.get<CodeExample[]>(`/examples/${language}`);
    return response.data;
  },

  async getHistory(): Promise<TranslationHistoryItem[]> {
    const response = await client.get<TranslationHistoryItem[]>('/translations');
    return response.data;
  },

  async getTranslationById(id: string): Promise<TranslationResponse> {
    const response = await client.get<TranslationResponse>(`/translations/${id}`);
    return response.data;
  },

  async deleteTranslation(id: string): Promise<void> {
    await client.delete(`/translations/${id}`);
  },

  async clearHistory(): Promise<void> {
    await client.delete('/translations');
  },

  async getHealth(): Promise<HealthStatus> {
    const response = await client.get<HealthStatus>('/health');
    return response.data;
  },
};
