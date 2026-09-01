import { useState, useEffect, useCallback } from 'react';
import { api } from '../services/api';
import {
  Language,
  CodeExample,
  TranslationHistoryItem,
  HealthStatus,
} from '../types';

const DEFAULT_LANGUAGES: Language[] = [
  { id: 'english', name: 'English (Text & Docs)', extension: 'txt', monacoId: 'plaintext', icon: '🇬🇧' },
  { id: 'java', name: 'Java', extension: 'java', monacoId: 'java', icon: '☕' },
  { id: 'python', name: 'Python', extension: 'py', monacoId: 'python', icon: '🐍' },
  { id: 'cpp', name: 'C++', extension: 'cpp', monacoId: 'cpp', icon: '🚀' },
  { id: 'javascript', name: 'JavaScript', extension: 'js', monacoId: 'javascript', icon: '🌐' },
  { id: 'typescript', name: 'TypeScript', extension: 'ts', monacoId: 'typescript', icon: '📘' },
  { id: 'csharp', name: 'C#', extension: 'cs', monacoId: 'csharp', icon: '🎯' },
  { id: 'go', name: 'Go', extension: 'go', monacoId: 'go', icon: '🐹' },
  { id: 'rust', name: 'Rust', extension: 'rs', monacoId: 'rust', icon: '🦀' },
  { id: 'kotlin', name: 'Kotlin', extension: 'kt', monacoId: 'kotlin', icon: '💜' },
  { id: 'c', name: 'C', extension: 'c', monacoId: 'c', icon: '⚡' },
  { id: 'php', name: 'PHP', extension: 'php', monacoId: 'php', icon: '🐘' },
  { id: 'swift', name: 'Swift', extension: 'swift', monacoId: 'swift', icon: '🐦' },
];

export function useTranslator() {
  const [languages, setLanguages] = useState<Language[]>(DEFAULT_LANGUAGES);
  const [sourceLanguageId, setSourceLanguageId] = useState<string>('java');
  const [targetLanguageId, setTargetLanguageId] = useState<string>('python');
  
  const [sourceCode, setSourceCode] = useState<string>(
    `public class Main {\n    public static void main(String[] args) {\n        System.out.println("Hello, AI Code Translator!");\n    }\n}`
  );
  const [translatedCode, setTranslatedCode] = useState<string>('');
  
  const [examples, setExamples] = useState<CodeExample[]>([]);
  const [history, setHistory] = useState<TranslationHistoryItem[]>([]);
  const [health, setHealth] = useState<HealthStatus | null>(null);

  const [isLoading, setIsLoading] = useState<boolean>(false);
  const [isCopied, setIsCopied] = useState<boolean>(false);
  const [isHistoryOpen, setIsHistoryOpen] = useState<boolean>(false);
  const [isDiffMode, setIsDiffMode] = useState<boolean>(false);
  
  const [toast, setToast] = useState<{ message: string; type: 'success' | 'error' } | null>(null);

  const showToast = (message: string, type: 'success' | 'error' = 'success') => {
    setToast({ message, type });
    setTimeout(() => setToast(null), 4000);
  };

  // Fetch languages & initial health
  useEffect(() => {
    const init = async () => {
      try {
        const langData = await api.getLanguages();
        if (langData && langData.length > 0) {
          setLanguages(langData);
        }
      } catch (err) {
        console.warn('Failed to load server language list, using fallback defaults.');
      }

      try {
        const healthData = await api.getHealth();
        setHealth(healthData);
      } catch (err) {
        console.warn('Backend health check unreadable.');
      }

      fetchHistory();
    };

    init();
  }, []);

  // Fetch code examples whenever source language changes
  useEffect(() => {
    const loadExamples = async () => {
      try {
        const exList = await api.getExamples(sourceLanguageId);
        setExamples(exList);
      } catch (err) {
        setExamples([]);
      }
    };
    loadExamples();
  }, [sourceLanguageId]);

  const fetchHistory = async () => {
    try {
      const historyData = await api.getHistory();
      setHistory(historyData);
    } catch (err) {
      console.warn('Failed to fetch translation history.');
    }
  };

  const currentSourceLanguage = languages.find((l) => l.id === sourceLanguageId) || DEFAULT_LANGUAGES[0];
  const currentTargetLanguage = languages.find((l) => l.id === targetLanguageId) || DEFAULT_LANGUAGES[1];

  const handleSwap = () => {
    setSourceLanguageId(targetLanguageId);
    setTargetLanguageId(sourceLanguageId);
    if (translatedCode) {
      setSourceCode(translatedCode);
      setTranslatedCode(sourceCode);
    }
    showToast('Languages swapped!');
  };

  const handleTranslate = useCallback(async () => {
    if (!sourceCode || !sourceCode.trim()) {
      showToast('Please enter source code to translate.', 'error');
      return;
    }

    if (sourceLanguageId === targetLanguageId) {
      showToast('Source and target languages cannot be the same.', 'error');
      return;
    }

    setIsLoading(true);
    try {
      const res = await api.translateCode({
        sourceLanguage: sourceLanguageId,
        targetLanguage: targetLanguageId,
        sourceCode: sourceCode,
      });

      if (res.success && res.translatedCode) {
        setTranslatedCode(res.translatedCode);
        showToast(`Successfully translated code in ${res.executionTime}ms`);
        fetchHistory();
      } else {
        showToast(res.errorMessage || 'Translation failed.', 'error');
      }
    } catch (err: any) {
      const msg = err.response?.data?.message || err.message || 'Translation error occurred.';
      showToast(msg, 'error');
    } finally {
      setIsLoading(false);
    }
  }, [sourceCode, sourceLanguageId, targetLanguageId]);

  // Keyboard shortcut Ctrl + Enter
  useEffect(() => {
    const handleKeyDown = (e: KeyboardEvent) => {
      if ((e.ctrlKey || e.metaKey) && e.key === 'Enter') {
        e.preventDefault();
        handleTranslate();
      }
    };

    window.addEventListener('keydown', handleKeyDown);
    return () => window.removeEventListener('keydown', handleKeyDown);
  }, [handleTranslate]);

  const handleCopyTranslated = () => {
    if (!translatedCode) return;
    navigator.clipboard.writeText(translatedCode);
    setIsCopied(true);
    showToast('Copied translated code to clipboard!');
    setTimeout(() => setIsCopied(false), 2500);
  };

  const handleDownloadTranslated = () => {
    if (!translatedCode) return;
    const blob = new Blob([translatedCode], { type: 'text/plain;charset=utf-8' });
    const url = URL.createObjectURL(blob);
    const link = document.createElement('a');
    const filename = `translated_code.${currentTargetLanguage.extension}`;
    link.href = url;
    link.download = filename;
    document.body.appendChild(link);
    link.click();
    document.body.removeChild(link);
    URL.revokeObjectURL(url);
    showToast(`Downloaded as ${filename}`);
  };

  const handleClearSource = () => {
    setSourceCode('');
    setTranslatedCode('');
  };

  const handleSelectExample = (ex: CodeExample) => {
    setSourceCode(ex.code);
    setTranslatedCode('');
    showToast(`Loaded example: ${ex.title}`);
  };

  const handleRestoreHistory = async (item: TranslationHistoryItem) => {
    setSourceLanguageId(item.sourceLanguage.toLowerCase());
    setTargetLanguageId(item.targetLanguage.toLowerCase());
    
    try {
      const fullItem = await api.getTranslationById(item.id);
      setSourceCode(fullItem.sourceCode);
      setTranslatedCode(fullItem.translatedCode || '');
      showToast('Restored translation from history');
    } catch (err) {
      setSourceCode(item.sourceCodeSnippet);
      setTranslatedCode(item.translatedCodeSnippet);
    }
  };

  const handleDeleteHistoryItem = async (id: string) => {
    try {
      await api.deleteTranslation(id);
      showToast('Record deleted');
      fetchHistory();
    } catch (err) {
      showToast('Failed to delete history record', 'error');
    }
  };

  const handleClearAllHistory = async () => {
    try {
      await api.clearHistory();
      showToast('All translation history cleared');
      fetchHistory();
    } catch (err) {
      showToast('Failed to clear history', 'error');
    }
  };

  return {
    languages,
    sourceLanguageId,
    targetLanguageId,
    setSourceLanguageId,
    setTargetLanguageId,
    sourceCode,
    setSourceCode,
    translatedCode,
    currentSourceLanguage,
    currentTargetLanguage,
    examples,
    history,
    health,
    isLoading,
    isCopied,
    isHistoryOpen,
    setIsHistoryOpen,
    isDiffMode,
    setIsDiffMode,
    toast,
    setToast,
    handleSwap,
    handleTranslate,
    handleCopyTranslated,
    handleDownloadTranslated,
    handleClearSource,
    handleSelectExample,
    handleRestoreHistory,
    handleDeleteHistoryItem,
    handleClearAllHistory,
  };
}
