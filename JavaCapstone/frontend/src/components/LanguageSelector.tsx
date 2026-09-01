import React from 'react';
import { ArrowLeftRight, Loader2, ArrowRight } from 'lucide-react';
import { Language } from '../types';

interface LanguageSelectorProps {
  languages: Language[];
  sourceLanguage: string;
  targetLanguage: string;
  onSourceChange: (lang: string) => void;
  onTargetChange: (lang: string) => void;
  onSwap: () => void;
  onTranslate: () => void;
  isLoading: boolean;
  canTranslate: boolean;
}

export const LanguageSelector: React.FC<LanguageSelectorProps> = ({
  languages,
  sourceLanguage,
  targetLanguage,
  onSourceChange,
  onTargetChange,
  onSwap,
  onTranslate,
  isLoading,
  canTranslate,
}) => {
  return (
    <div className="bg-slate-900 border border-slate-800 rounded-lg p-3 sm:p-4 shadow-sm flex flex-col md:flex-row items-stretch md:items-center justify-between gap-3">
      {/* Source & Target Controls */}
      <div className="flex-1 flex flex-col sm:flex-row items-center gap-2 sm:gap-3">
        {/* Source Language */}
        <div className="w-full flex-1 flex items-center space-x-2">
          <label htmlFor="source-lang-select" className="text-xs font-medium text-slate-400 shrink-0 w-12 sm:w-auto">
            From:
          </label>
          <select
            id="source-lang-select"
            value={sourceLanguage}
            onChange={(e) => onSourceChange(e.target.value)}
            className="w-full bg-slate-950 border border-slate-700 text-slate-200 text-sm rounded-md px-3 py-2 focus:ring-1 focus:ring-blue-500 focus:border-blue-500 outline-none cursor-pointer transition-colors"
          >
            {languages.map((lang) => (
              <option key={lang.id} value={lang.id}>
                {lang.name} (.{lang.extension})
              </option>
            ))}
          </select>
        </div>

        {/* Swap Button */}
        <button
          onClick={onSwap}
          disabled={isLoading}
          className="p-2 rounded-md bg-slate-800 border border-slate-700 text-slate-300 hover:text-white hover:bg-slate-700 disabled:opacity-50 transition-colors shrink-0"
          title="Swap source and target languages"
          type="button"
        >
          <ArrowLeftRight className="w-4 h-4" />
        </button>

        {/* Target Language */}
        <div className="w-full flex-1 flex items-center space-x-2">
          <label htmlFor="target-lang-select" className="text-xs font-medium text-slate-400 shrink-0 w-12 sm:w-auto">
            To:
          </label>
          <select
            id="target-lang-select"
            value={targetLanguage}
            onChange={(e) => onTargetChange(e.target.value)}
            className="w-full bg-slate-950 border border-slate-700 text-slate-200 text-sm rounded-md px-3 py-2 focus:ring-1 focus:ring-blue-500 focus:border-blue-500 outline-none cursor-pointer transition-colors"
          >
            {languages.map((lang) => (
              <option key={lang.id} value={lang.id}>
                {lang.name} (.{lang.extension})
              </option>
            ))}
          </select>
        </div>
      </div>

      {/* Translate Action Button */}
      <div className="shrink-0 flex items-center">
        <button
          onClick={onTranslate}
          disabled={isLoading || !canTranslate}
          className={`w-full md:w-auto px-5 py-2 rounded-md font-medium text-sm flex items-center justify-center space-x-2 transition-colors ${
            isLoading || !canTranslate
              ? 'bg-slate-800 text-slate-500 border border-slate-700 cursor-not-allowed'
              : 'bg-blue-600 hover:bg-blue-500 text-white shadow-sm active:bg-blue-700'
          }`}
          type="button"
        >
          {isLoading ? (
            <>
              <Loader2 className="w-4 h-4 animate-spin text-white" />
              <span>Translating...</span>
            </>
          ) : (
            <>
              <span>Translate Code</span>
              <ArrowRight className="w-4 h-4 opacity-75" />
            </>
          )}
        </button>
      </div>
    </div>
  );
};

