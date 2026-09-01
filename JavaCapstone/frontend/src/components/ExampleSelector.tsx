import React from 'react';
import { CodeExample } from '../types';
import { FileCode } from 'lucide-react';

interface ExampleSelectorProps {
  examples: CodeExample[];
  onSelectExample: (example: CodeExample) => void;
  currentLanguageName: string;
}

export const ExampleSelector: React.FC<ExampleSelectorProps> = ({
  examples,
  onSelectExample,
  currentLanguageName,
}) => {
  if (!examples || examples.length === 0) return null;

  return (
    <div className="bg-slate-900/80 border border-slate-800 rounded-lg px-3.5 py-2.5 flex flex-col sm:flex-row items-start sm:items-center justify-between gap-2.5">
      <div className="flex items-center space-x-1.5 text-xs text-slate-400 font-medium shrink-0">
        <FileCode className="w-4 h-4 text-slate-400" />
        <span>Sample snippets ({currentLanguageName}):</span>
      </div>

      <div className="flex flex-wrap items-center gap-1.5">
        {examples.map((ex) => (
          <button
            key={ex.id}
            onClick={() => onSelectExample(ex)}
            className="px-2.5 py-1 rounded-md text-xs font-medium bg-slate-800 hover:bg-slate-700 text-slate-300 hover:text-white border border-slate-700 transition-colors"
            title={ex.description}
            type="button"
          >
            {ex.title}
          </button>
        ))}
      </div>
    </div>
  );
};

