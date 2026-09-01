import React from 'react';
import { useTranslator } from './hooks/useTranslator';
import { Header } from './components/Header';
import { LanguageSelector } from './components/LanguageSelector';
import { EditorPanel } from './components/EditorPanel';
import { DiffViewer } from './components/DiffViewer';
import { ExampleSelector } from './components/ExampleSelector';
import { HistoryDrawer } from './components/HistoryDrawer';
import { HealthBanner } from './components/HealthBanner';
import { Toast } from './components/Toast';

export const App: React.FC = () => {
  const {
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
  } = useTranslator();

  return (
    <div className="min-h-screen flex flex-col bg-slate-900 text-slate-100">
      {/* Header */}
      <Header
        health={health}
        historyCount={history.length}
        onOpenHistory={() => setIsHistoryOpen(true)}
        isDiffMode={isDiffMode}
        onToggleDiffMode={() => setIsDiffMode(!isDiffMode)}
      />

      {/* Main Container */}
      <main className="flex-1 max-w-7xl w-full mx-auto px-4 sm:px-6 lg:px-8 py-5 space-y-4">
        {/* Health / AI Status Banner (only shown when in simulation mode) */}
        <HealthBanner health={health} />

        {/* Top Control Bar: Language Selection & Action Buttons */}
        <LanguageSelector
          languages={languages}
          sourceLanguage={sourceLanguageId}
          targetLanguage={targetLanguageId}
          onSourceChange={setSourceLanguageId}
          onTargetChange={setTargetLanguageId}
          onSwap={handleSwap}
          onTranslate={handleTranslate}
          isLoading={isLoading}
          canTranslate={!!sourceCode && sourceCode.trim().length > 0}
        />

        {/* Sample Snippets Selector */}
        <ExampleSelector
          examples={examples}
          onSelectExample={handleSelectExample}
          currentLanguageName={currentSourceLanguage.name}
        />

        {/* Diff Mode or Dual Editor Panels */}
        {isDiffMode ? (
          <DiffViewer
            originalCode={sourceCode}
            translatedCode={translatedCode}
            sourceLanguage={currentSourceLanguage}
            targetLanguage={currentTargetLanguage}
            onClose={() => setIsDiffMode(false)}
          />
        ) : (
          <EditorPanel
            sourceCode={sourceCode}
            translatedCode={translatedCode}
            sourceLanguage={currentSourceLanguage}
            targetLanguage={currentTargetLanguage}
            onSourceCodeChange={setSourceCode}
            onClearSource={handleClearSource}
            isLoading={isLoading}
            onCopyTranslated={handleCopyTranslated}
            isCopied={isCopied}
            onDownloadTranslated={handleDownloadTranslated}
          />
        )}
      </main>

      {/* History Drawer */}
      <HistoryDrawer
        isOpen={isHistoryOpen}
        onClose={() => setIsHistoryOpen(false)}
        history={history}
        onRestore={handleRestoreHistory}
        onDelete={handleDeleteHistoryItem}
        onClearAll={handleClearAllHistory}
      />

      {/* Toast Notification */}
      {toast && (
        <Toast
          message={toast.message}
          type={toast.type}
          onClose={() => setToast(null)}
        />
      )}

      {/* Footer */}
      <footer className="border-t border-slate-800 bg-slate-900/90 py-3.5 text-center text-xs text-slate-500">
        <p>
          AI Code Translator · Java & React Capstone Project
        </p>
      </footer>
    </div>
  );
};
