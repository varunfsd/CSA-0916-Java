import React from 'react';
import { HealthStatus } from '../types';
import { Info } from 'lucide-react';

interface HealthBannerProps {
  health: HealthStatus | null;
}

export const HealthBanner: React.FC<HealthBannerProps> = ({ health }) => {
  if (!health) return null;

  const isConfigured = health.details?.aiService?.configured;

  if (isConfigured) return null; // Clean experience when live LLM is active

  return (
    <div className="bg-amber-950/40 border border-amber-800/60 rounded-lg px-3.5 py-2.5 text-xs text-amber-200 flex flex-col sm:flex-row items-start sm:items-center justify-between gap-2">
      <div className="flex items-center space-x-2">
        <Info className="w-4 h-4 text-amber-400 shrink-0" />
        <span>
          <span className="font-semibold text-amber-300">Note:</span> Running in local simulation mode. Built-in converter is active.
        </span>
      </div>
      <span className="text-[11px] text-amber-400/80 bg-amber-950/60 px-2 py-0.5 rounded border border-amber-800/50 font-mono shrink-0">
        OPENAI_API_KEY optional
      </span>
    </div>
  );
};

