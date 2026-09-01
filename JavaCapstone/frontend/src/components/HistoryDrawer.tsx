import React from 'react';
import { TranslationHistoryItem } from '../types';
import { X, Trash2, ArrowRight, Clock, Code2, RotateCcw } from 'lucide-react';

interface HistoryDrawerProps {
  isOpen: boolean;
  onClose: () => void;
  history: TranslationHistoryItem[];
  onRestore: (item: TranslationHistoryItem) => void;
  onDelete: (id: string) => void;
  onClearAll: () => void;
}

export const HistoryDrawer: React.FC<HistoryDrawerProps> = ({
  isOpen,
  onClose,
  history,
  onRestore,
  onDelete,
  onClearAll,
}) => {
  if (!isOpen) return null;

  return (
    <div className="fixed inset-0 z-50 overflow-hidden bg-slate-950/60 flex justify-end">
      <div className="w-full max-w-md bg-slate-900 border-l border-slate-800 h-full flex flex-col shadow-xl">
        {/* Header */}
        <div className="px-5 py-4 border-b border-slate-800 flex items-center justify-between bg-slate-900">
          <div className="flex items-center space-x-2">
            <Clock className="w-4 h-4 text-blue-400" />
            <h2 className="text-sm font-semibold text-slate-100">Translation History</h2>
            <span className="text-xs text-slate-400 bg-slate-800 px-2 py-0.5 rounded border border-slate-700">
              {history.length}
            </span>
          </div>
          <button
            onClick={onClose}
            className="p-1 rounded text-slate-400 hover:text-white hover:bg-slate-800 transition-colors"
            title="Close drawer"
            type="button"
          >
            <X className="w-4 h-4" />
          </button>
        </div>

        {/* History List */}
        <div className="flex-1 overflow-y-auto p-4 space-y-3">
          {history.length === 0 ? (
            <div className="text-center py-12 text-slate-500 space-y-2">
              <Code2 className="w-8 h-8 mx-auto text-slate-600 mb-1" />
              <p className="text-xs font-medium text-slate-400">No translation history yet</p>
              <p className="text-[11px] text-slate-500">Your recent translations will be saved here.</p>
            </div>
          ) : (
            history.map((item) => (
              <div
                key={item.id}
                className="bg-slate-950 border border-slate-800 hover:border-slate-700 rounded-lg p-3 transition-colors space-y-2"
              >
                <div className="flex items-center justify-between text-xs">
                  <div className="flex items-center space-x-1.5 font-medium text-slate-200">
                    <span className="uppercase text-slate-300">{item.sourceLanguage}</span>
                    <ArrowRight className="w-3 h-3 text-slate-500" />
                    <span className="uppercase text-blue-400">{item.targetLanguage}</span>
                  </div>
                  <span className="text-[11px] text-slate-500">
                    {new Date(item.createdAt).toLocaleTimeString([], { hour: '2-digit', minute: '2-digit' })}
                  </span>
                </div>

                <div className="text-xs font-mono text-slate-300 bg-slate-900 p-2 rounded border border-slate-800/80 line-clamp-2">
                  {item.sourceCodeSnippet}
                </div>

                <div className="flex items-center justify-between pt-1 border-t border-slate-800/60">
                  <button
                    onClick={() => {
                      onRestore(item);
                      onClose();
                    }}
                    className="flex items-center space-x-1 text-xs font-medium text-blue-400 hover:text-blue-300 transition-colors"
                    type="button"
                  >
                    <RotateCcw className="w-3 h-3" />
                    <span>Load in Editor</span>
                  </button>

                  <button
                    onClick={() => onDelete(item.id)}
                    className="p-1 text-slate-500 hover:text-rose-400 hover:bg-slate-900 rounded transition-colors"
                    title="Delete record"
                    type="button"
                  >
                    <Trash2 className="w-3.5 h-3.5" />
                  </button>
                </div>
              </div>
            ))
          )}
        </div>

        {/* Footer */}
        {history.length > 0 && (
          <div className="p-3 border-t border-slate-800 bg-slate-900/90 flex justify-between items-center text-xs">
            <span className="text-slate-400">{history.length} saved</span>
            <button
              onClick={onClearAll}
              className="text-xs font-medium text-rose-400 hover:text-rose-300 transition-colors flex items-center space-x-1"
              type="button"
            >
              <Trash2 className="w-3.5 h-3.5" />
              <span>Clear all</span>
            </button>
          </div>
        )}
      </div>
    </div>
  );
};

