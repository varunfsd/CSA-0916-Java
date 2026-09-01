import React, { useRef } from 'react';
import Editor, { OnMount } from '@monaco-editor/react';
import { Copy, Download, Trash2, Check, Loader2 } from 'lucide-react';
import { Language } from '../types';

interface EditorPanelProps {
  sourceCode: string;
  translatedCode: string;
  sourceLanguage: Language;
  targetLanguage: Language;
  onSourceCodeChange: (code: string) => void;
  onClearSource: () => void;
  isLoading: boolean;
  onCopyTranslated: () => void;
  isCopied: boolean;
  onDownloadTranslated: () => void;
}

export const EditorPanel: React.FC<EditorPanelProps> = ({
  sourceCode,
  translatedCode,
  sourceLanguage,
  targetLanguage,
  onSourceCodeChange,
  onClearSource,
  isLoading,
  onCopyTranslated,
  isCopied,
  onDownloadTranslated,
}) => {
  const sourceEditorRef = useRef<any>(null);
  const targetEditorRef = useRef<any>(null);

  const handleSourceMount: OnMount = (editor) => {
    sourceEditorRef.current = editor;
  };

  const handleTargetMount: OnMount = (editor) => {
    targetEditorRef.current = editor;
  };

  const sourceLines = sourceCode ? sourceCode.split('\n').length : 0;
  const sourceChars = sourceCode.length;

  const targetLines = translatedCode ? translatedCode.split('\n').length : 0;
  const targetChars = translatedCode ? translatedCode.length : 0;

  return (
    <div className="grid grid-cols-1 lg:grid-cols-2 gap-4 lg:gap-6">
      {/* Source Code Panel */}
      <div className="bg-slate-950 border border-slate-800 rounded-lg overflow-hidden flex flex-col h-[520px] shadow-sm">
        {/* Panel Header */}
        <div className="bg-slate-900/90 px-4 py-2.5 border-b border-slate-800 flex items-center justify-between">
          <div className="flex items-center space-x-2">
            <span className="text-sm font-medium text-slate-200">
              Source Code
            </span>
            <span className="text-xs px-2 py-0.5 bg-slate-800 text-slate-300 rounded border border-slate-700">
              {sourceLanguage.name} (.{sourceLanguage.extension})
            </span>
          </div>

          <div className="flex items-center space-x-2 sm:space-x-3">
            <span className="text-xs text-slate-500 hidden sm:inline font-mono">
              {sourceLines} lines · {sourceChars} chars
            </span>
            <button
              onClick={onClearSource}
              disabled={!sourceCode}
              className="p-1 rounded text-slate-400 hover:text-rose-400 hover:bg-slate-800 disabled:opacity-30 transition-colors"
              title="Clear source editor"
              type="button"
            >
              <Trash2 className="w-3.5 h-3.5" />
            </button>
          </div>
        </div>

        {/* Monaco Editor Container */}
        <div className="flex-1 relative">
          <Editor
            height="100%"
            language={sourceLanguage.monacoId}
            value={sourceCode}
            onChange={(value) => onSourceCodeChange(value || '')}
            onMount={handleSourceMount}
            theme="vs-dark"
            options={{
              fontSize: 13,
              fontFamily: "'Fira Code', 'Consolas', monospace",
              minimap: { enabled: false },
              scrollBeyondLastLine: false,
              automaticLayout: true,
              tabSize: 4,
              padding: { top: 10, bottom: 10 },
              lineNumbers: 'on',
              folding: true,
              wordWrap: 'on',
            }}
          />
        </div>
      </div>

      {/* Translated Code Panel */}
      <div className="bg-slate-950 border border-slate-800 rounded-lg overflow-hidden flex flex-col h-[520px] shadow-sm relative">
        {/* Panel Header */}
        <div className="bg-slate-900/90 px-4 py-2.5 border-b border-slate-800 flex items-center justify-between">
          <div className="flex items-center space-x-2">
            <span className="text-sm font-medium text-slate-200">
              Translated Output
            </span>
            <span className="text-xs px-2 py-0.5 bg-slate-800 text-blue-400 rounded border border-slate-700">
              {targetLanguage.name} (.{targetLanguage.extension})
            </span>
          </div>

          <div className="flex items-center space-x-2">
            <span className="text-xs text-slate-500 hidden sm:inline font-mono mr-1">
              {targetLines} lines · {targetChars} chars
            </span>

            {/* Copy Button */}
            <button
              onClick={onCopyTranslated}
              disabled={!translatedCode || isLoading}
              className={`flex items-center space-x-1 px-2.5 py-1 rounded text-xs font-medium transition-colors ${
                isCopied
                  ? 'bg-emerald-950 text-emerald-300 border border-emerald-700'
                  : 'bg-slate-800 text-slate-300 hover:bg-slate-700 hover:text-white border border-slate-700 disabled:opacity-40'
              }`}
              title="Copy translated code"
              type="button"
            >
              {isCopied ? (
                <>
                  <Check className="w-3.5 h-3.5 text-emerald-400" />
                  <span>Copied</span>
                </>
              ) : (
                <>
                  <Copy className="w-3.5 h-3.5" />
                  <span>Copy</span>
                </>
              )}
            </button>

            {/* Download Button */}
            <button
              onClick={onDownloadTranslated}
              disabled={!translatedCode || isLoading}
              className="flex items-center space-x-1 px-2.5 py-1 rounded text-xs font-medium bg-slate-800 text-slate-300 hover:bg-slate-700 hover:text-white border border-slate-700 disabled:opacity-40 transition-colors"
              title="Download translated file"
              type="button"
            >
              <Download className="w-3.5 h-3.5" />
              <span>Download</span>
            </button>
          </div>
        </div>

        {/* Monaco Editor Container */}
        <div className="flex-1 relative">
          {isLoading && (
            <div className="absolute inset-0 bg-slate-950/80 backdrop-blur-[1px] z-20 flex flex-col items-center justify-center space-y-2">
              <Loader2 className="w-6 h-6 text-blue-400 animate-spin" />
              <p className="text-xs font-medium text-slate-300">Translating code...</p>
            </div>
          )}

          <Editor
            height="100%"
            language={targetLanguage.monacoId}
            value={translatedCode}
            onMount={handleTargetMount}
            theme="vs-dark"
            options={{
              readOnly: true,
              fontSize: 13,
              fontFamily: "'Fira Code', 'Consolas', monospace",
              minimap: { enabled: false },
              scrollBeyondLastLine: false,
              automaticLayout: true,
              tabSize: 4,
              padding: { top: 10, bottom: 10 },
              lineNumbers: 'on',
              folding: true,
              wordWrap: 'on',
            }}
          />

          {!translatedCode && !isLoading && (
            <div className="absolute inset-0 pointer-events-none flex flex-col items-center justify-center text-slate-500 space-y-1.5 p-6 text-center">
              <p className="text-sm font-medium text-slate-400">No translation output yet</p>
              <p className="text-xs text-slate-500 max-w-xs">
                Click <span className="text-blue-400">Translate Code</span> or press <kbd className="px-1.5 py-0.5 bg-slate-800 text-slate-300 rounded text-[11px] border border-slate-700">Ctrl + Enter</kbd> to run translation.
              </p>
            </div>
          )}
        </div>
      </div>
    </div>
  );
};

