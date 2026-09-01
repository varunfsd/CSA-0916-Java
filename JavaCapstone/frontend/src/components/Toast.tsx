import React from 'react';
import { CheckCircle2, AlertCircle, X } from 'lucide-react';

interface ToastProps {
  message: string;
  type: 'success' | 'error';
  onClose: () => void;
}

export const Toast: React.FC<ToastProps> = ({ message, type, onClose }) => {
  return (
    <div
      className={`fixed bottom-5 right-5 z-50 px-4 py-2.5 rounded-lg shadow-lg border flex items-center space-x-2.5 text-xs transition-opacity ${
        type === 'success'
          ? 'bg-slate-900 border-emerald-700/80 text-emerald-300'
          : 'bg-slate-900 border-rose-700/80 text-rose-300'
      }`}
    >
      {type === 'success' ? (
        <CheckCircle2 className="w-4 h-4 text-emerald-400 shrink-0" />
      ) : (
        <AlertCircle className="w-4 h-4 text-rose-400 shrink-0" />
      )}
      <span className="font-medium text-slate-200">{message}</span>
      <button
        onClick={onClose}
        className="p-0.5 ml-2 text-slate-400 hover:text-slate-200 transition-colors"
        type="button"
        title="Dismiss notification"
      >
        <X className="w-3.5 h-3.5" />
      </button>
    </div>
  );
};

