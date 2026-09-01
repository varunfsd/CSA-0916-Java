import React from 'react';
import { Code2, History, GitCompare, CheckCircle2, AlertCircle } from 'lucide-react';
import { HealthStatus } from '../types';

interface HeaderProps {
  health: HealthStatus | null;
  historyCount: number;
  onOpenHistory: () => void;
  isDiffMode: boolean;
  onToggleDiffMode: () => void;
}

export const Header: React.FC<HeaderProps> = ({
  health,
  historyCount,
  onOpenHistory,
  isDiffMode,
  onToggleDiffMode,
}) => {
  const isAiReady = health?.details?.aiService?.configured;

  return (
    <header className="border-b border-slate-800 bg-slate-900 sticky top-0 z-40">
      <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 h-16 flex items-center justify-between">
        {/* Brand */}
        <div className="flex items-center space-x-3">
          <div className="p-2 bg-blue-600 text-white rounded-lg flex items-center justify-center shadow-sm">
            <Code2 className="w-5 h-5" />
          </div>
          <div>
            <div className="flex items-center space-x-2">
              <h1 className="text-base sm:text-lg font-semibold text-slate-100">
                AI Code Translator
              </h1>
              <span className="px-1.5 py-0.5 text-[11px] font-medium bg-slate-800 text-slate-400 border border-slate-700 rounded">
                v1.0
              </span>
            </div>
            <p className="text-xs text-slate-400 hidden sm:block">
              Source-to-Source Code Translation & Syntax Converter
            </p>
          </div>
        </div>

        {/* Action Controls */}
        <div className="flex items-center space-x-2 sm:space-x-3">
          {/* Status Indicator */}
          <div className="hidden md:flex items-center space-x-2 px-3 py-1.5 rounded-lg bg-slate-800/80 border border-slate-700 text-xs">
            <div className="flex items-center text-emerald-400 space-x-1">
              <span className="w-2 h-2 rounded-full bg-emerald-500 inline-block"></span>
              <span className="font-medium text-slate-300">Backend Ready</span>
            </div>
            <span className="text-slate-600">|</span>
            <span className="flex items-center space-x-1 font-medium">
              {isAiReady ? (
                <span className="text-blue-400 flex items-center space-x-1">
                  <CheckCircle2 className="w-3.5 h-3.5" />
                  <span>AI Connected</span>
                </span>
              ) : (
                <span className="text-amber-400 flex items-center space-x-1" title="Simulation mode using fallback converter">
                  <AlertCircle className="w-3.5 h-3.5" />
                  <span>Simulation Mode</span>
                </span>
              )}
            </span>
          </div>

          {/* Diff Mode Toggle */}
          <button
            onClick={onToggleDiffMode}
            className={`flex items-center space-x-1.5 px-3 py-1.5 rounded-lg text-xs font-medium transition-colors ${
              isDiffMode
                ? 'bg-blue-600 text-white shadow-sm'
                : 'bg-slate-800 text-slate-300 hover:bg-slate-700 hover:text-white border border-slate-700'
            }`}
            title="Toggle Side-by-Side Diff View"
          >
            <GitCompare className="w-3.5 h-3.5" />
            <span className="hidden sm:inline">Compare Diff</span>
          </button>

          {/* History Button */}
          <button
            onClick={onOpenHistory}
            className="flex items-center space-x-1.5 px-3 py-1.5 rounded-lg text-xs font-medium bg-slate-800 text-slate-300 hover:bg-slate-700 hover:text-white border border-slate-700 transition-colors relative"
            title="View Translation History"
          >
            <History className="w-3.5 h-3.5" />
            <span>History</span>
            {historyCount > 0 && (
              <span className="ml-1 px-1.5 py-0.5 bg-blue-600 text-white text-[10px] font-semibold rounded-full">
                {historyCount}
              </span>
            )}
          </button>
        </div>
      </div>
    </header>
  );
};

