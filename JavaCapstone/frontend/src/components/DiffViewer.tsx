import React from 'react';
import { DiffEditor } from '@monaco-editor/react';
import { Language } from '../types';
import { GitCompare, X } from 'lucide-react';

interface DiffViewerProps {
  originalCode: string;
  translatedCode: string;
  sourceLanguage: Language;
  targetLanguage: Language;
  onClose: () => void;
}

export const DiffViewer: React.FC<DiffViewerProps> = ({
  originalCode,
  translatedCode,
  sourceLanguage,
  targetLanguage,
  onClose,
}) => {
  return (
    <div className="bg-slate-950 border border-slate-800 rounded-lg overflow-hidden flex flex-col h-[560px] shadow-sm">
      {/* Header */}
      <div className="bg-slate-900/90 px-4 py-2.5 border-b border-slate-800 flex items-center justify-between">
        <div className="flex items-center space-x-2">
          <GitCompare className="w-4 h-4 text-blue-400" />
          <h2 className="text-sm font-medium text-slate-200">
            Side-by-Side Diff: {sourceLanguage.name} vs {targetLanguage.name}
          </h2>
        </div>
        <button
          onClick={onClose}
          className="flex items-center space-x-1 px-2.5 py-1 rounded text-xs font-medium bg-slate-800 text-slate-300 hover:bg-slate-700 hover:text-white border border-slate-700 transition-colors"
          title="Exit Compare Mode"
          type="button"
        >
          <X className="w-3.5 h-3.5" />
          <span>Exit Diff Mode</span>
        </button>
      </div>

      {/* Monaco Diff Editor */}
      <div className="flex-1">
        <DiffEditor
          height="100%"
          original={originalCode}
          modified={translatedCode}
          language={targetLanguage.monacoId}
          theme="vs-dark"
          options={{
            renderSideBySide: true,
            fontSize: 13,
            fontFamily: "'Fira Code', 'Consolas', monospace",
            minimap: { enabled: false },
            readOnly: true,
            automaticLayout: true,
            scrollBeyondLastLine: false,
          }}
        />
      </div>
    </div>
  );
};

