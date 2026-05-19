/**
 * @license
 * SPDX-License-Identifier: Apache-2.0
 */

/**
 * @license
 * SPDX-License-Identifier: Apache-2.0
 */

import { Layout, Smartphone, Cloud, FileCode, CheckCircle2 } from 'lucide-react';
import { motion } from 'motion/react';

export default function App() {
  return (
    <div className="min-h-screen bg-slate-50 flex items-center justify-center p-6 font-sans">
      <motion.div 
        initial={{ opacity: 0, y: 20 }}
        animate={{ opacity: 1, y: 0 }}
        className="max-w-2xl w-full bg-white rounded-3xl shadow-xl overflow-hidden border border-slate-100"
      >
        <div className="bg-blue-600 p-8 text-white text-center">
          <motion.div 
            initial={{ scale: 0.8 }}
            animate={{ scale: 1 }}
            className="w-20 h-20 bg-white/20 rounded-2xl flex items-center justify-center mx-auto mb-4 backdrop-blur-sm"
          >
            <Smartphone className="w-12 h-12" />
          </motion.div>
          <h1 className="text-3xl font-bold tracking-tight">Namma-Kelsa</h1>
          <p className="text-blue-100 mt-2">Dignity-First Labor Marketplace</p>
        </div>

        <div className="p-8 space-y-8">
          <div className="grid grid-cols-2 gap-4">
            <div className="bg-blue-50 p-4 rounded-2xl border border-blue-100">
              <div className="flex items-center gap-2 text-blue-700 font-semibold mb-1">
                <FileCode className="w-4 h-4" />
                <span>Language</span>
              </div>
              <p className="text-slate-600 text-sm">Kotlin (Strictly)</p>
            </div>
            <div className="bg-indigo-50 p-4 rounded-2xl border border-indigo-100">
              <div className="flex items-center gap-2 text-indigo-700 font-semibold mb-1">
                <Cloud className="w-4 h-4" />
                <span>Database</span>
              </div>
              <p className="text-slate-600 text-sm">Firebase Firestore</p>
            </div>
          </div>

          <div className="space-y-4">
            <h2 className="text-lg font-bold text-slate-800">Project Stats</h2>
            <div className="space-y-3">
              {[
                "Android Studio Project Structure",
                "Kotlin Activity-Fragment Architecture",
                "Material Design 3 Components",
                "Firebase Real-time Integration",
                "Direct Call Intent Action",
                "ChipGroup Filter Logic"
              ].map((item, i) => (
                <div key={i} className="flex items-center gap-3 text-slate-600">
                  <CheckCircle2 className="w-5 h-5 text-green-500" />
                  <span>{item}</span>
                </div>
              ))}
            </div>
          </div>

          <div className="bg-slate-900 rounded-2xl p-6 text-white text-sm font-mono">
            <p className="text-slate-400 mb-2">// Ready for Android Studio</p>
            <p>1. Download project as ZIP</p>
            <p>2. Open in Android Studio</p>
            <p>3. Gradle sync & Run</p>
          </div>
        </div>
      </motion.div>
    </div>
  );
}

