import React, { useState } from 'react';

const TEMPLATES = [
  {
    id: 'html-card',
    label: 'HTML + CSS Profile Card',
    mode: 'html',
    code: `<style>
  body { margin: 0; display: grid; place-items: center; min-height: 220px; background: #0f172a; font-family: system-ui, sans-serif; }
  .card { width: 320px; padding: 22px; border-radius: 16px; background: linear-gradient(145deg, #1e293b, #111827); border: 1px solid #38bdf8; color: #f8fafc; box-shadow: 0 16px 32px rgba(0,0,0,0.4); }
  .tag { display: inline-block; font-size: 11px; font-weight: 700; color: #0f172a; background: #facc15; padding: 4px 10px; border-radius: 999px; }
  button { margin-top: 12px; width: 100%; padding: 10px; border-radius: 10px; border: none; background: #3b82f6; color: white; font-weight: 700; cursor: pointer; }
</style>
<div class="card">
  <span class="tag">FULL-STACK LEARNER</span>
  <h2 style="margin:12px 0 6px;">JavaLogic Explorer</h2>
  <p style="margin:0;color:#94a3b8;font-size:13px;">Building cool apps with Java, Web, Python, PHP & Laravel.</p>
  <button onclick="this.textContent='Followed ✓'">Follow Explorer</button>
</div>`
  },
  {
    id: 'js-algo',
    label: 'JavaScript Logic Lab',
    mode: 'js',
    code: `// Coba algoritma sorting & filter langsung di browser!
const scores = [64, 92, 78, 45, 99, 81];
const sorted = [...scores].sort((a, b) => a - b);
const passed = scores.filter(s => s >= 75);
const avg = scores.reduce((a, b) => a + b, 0) / scores.length;

console.log("Original:", scores.join(", "));
console.log("Sorted  :", sorted.join(", "));
console.log("Passed  :", passed.join(", "));
console.log("Average :", avg.toFixed(2));`
  },
  {
    id: 'html-counter',
    label: 'Interactive Counter App',
    mode: 'html',
    code: `<style>
  body { margin: 0; display: grid; place-items: center; min-height: 220px; background: #0b1020; font-family: system-ui, sans-serif; color: white; }
  .box { text-align: center; padding: 24px 36px; border-radius: 16px; background: #161d34; border: 1px solid #334155; }
  .num { font-size: 48px; font-weight: 800; color: #facc15; margin: 6px 0 14px; }
  button { padding: 8px 18px; margin: 0 5px; border-radius: 8px; border: none; font-weight: 700; cursor: pointer; }
</style>
<div class="box">
  <div>Click Counter</div>
  <div class="num" id="n">0</div>
  <button style="background:#ef4444;color:#fff" onclick="c(-1)">-</button>
  <button style="background:#334155;color:#fff" onclick="r()">Reset</button>
  <button style="background:#22c55e;color:#fff" onclick="c(1)">+</button>
</div>
<script>
  let v = 0;
  function c(d){ v += d; document.getElementById('n').textContent = v; }
  function r(){ v = 0; document.getElementById('n').textContent = 0; }
</script>`
  }
];

export default function BuildPlayground({ t, onEarnXp }) {
  const [tplId, setTplId] = useState(TEMPLATES[0].id);
  const currentTpl = TEMPLATES.find((t) => t.id === tplId) || TEMPLATES[0];
  const [code, setCode] = useState(currentTpl.code);
  const [output, setOutput] = useState('Pilih template atau ubah kode lalu tekan Run Code.');
  const [previewDoc, setPreviewDoc] = useState(currentTpl.mode === 'html' ? currentTpl.code : '');

  const selectTemplate = (tpl) => {
    setTplId(tpl.id);
    setCode(tpl.code);
    if (tpl.mode === 'html') {
      setPreviewDoc(tpl.code);
      setOutput('Live HTML/CSS preview siap!');
    } else {
      setPreviewDoc('');
      setOutput('Tekan "Run Code" untuk mengeksekusi JavaScript.');
    }
  };

  const runCode = () => {
    if (currentTpl.mode === 'html') {
      setPreviewDoc(code);
      setOutput('✓ Preview berhasil diperbarui.');
      onEarnXp(10, 'Build Preview Updated!');
      return;
    }
    try {
      const logs = [];
      const mockConsole = {
        log: (...args) => logs.push(args.map(String).join(' '))
      };
      new Function('console', code)(mockConsole);
      setOutput(logs.join('\n') || '(Tidak ada output console.log)');
      onEarnXp(10, 'Playground Executed!');
    } catch (err) {
      setOutput(`Error: ${err.message}`);
    }
  };

  return (
    <div>
      <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', flexWrap: 'wrap', gap: 12 }}>
        <div>
          <h1 style={{ margin: 0, fontSize: 24 }}>{t.buildTitle}</h1>
          <p style={{ margin: '4px 0 0', color: '#94a3b8', fontSize: 14 }}>
            {t.buildSub}
          </p>
        </div>
        <button className="btn-gold" onClick={runCode}>{t.runCode}</button>
      </div>

      <div className="track-strip" style={{ marginTop: 16 }}>
        {TEMPLATES.map((t) => (
          <button
            key={t.id}
            className={`track-chip ${t.id === tplId ? 'active' : ''}`}
            style={{ '--chip-accent': '#facc15' }}
            onClick={() => selectTemplate(t)}
          >
            {t.label}
          </button>
        ))}
      </div>

      <div className="ide-layout" style={{ gridTemplateColumns: '1fr 1fr' }}>
        <div className="panel">
          <div style={{ fontSize: 12, color: '#94a3b8', marginBottom: 8, fontFamily: 'var(--mono-font)' }}>
            Editor • {currentTpl.mode === 'html' ? 'HTML / CSS / JS' : 'JavaScript Console'}
          </div>
          <textarea
            className="code-textarea"
            style={{ minHeight: 330 }}
            value={code}
            onChange={(e) => setCode(e.target.value)}
            spellCheck={false}
          />
        </div>

        <div className="panel">
          <div style={{ fontSize: 12, color: '#94a3b8', marginBottom: 8, fontFamily: 'var(--mono-font)' }}>
            Output / Live Preview
          </div>
          {currentTpl.mode === 'html' ? (
            <iframe
              title="Playground Preview"
              className="preview-frame"
              style={{ height: 280, marginTop: 0 }}
              sandbox="allow-scripts"
              srcDoc={previewDoc}
            />
          ) : null}
          <div
            className="console-box"
            style={{ minHeight: currentTpl.mode === 'html' ? 52 : 330, marginTop: currentTpl.mode === 'html' ? 10 : 0 }}
          >
            {output}
          </div>
        </div>
      </div>
    </div>
  );
}
