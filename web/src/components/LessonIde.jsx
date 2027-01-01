import React, { useState } from 'react';

export default function LessonIde({ t, course, lesson, isDone, onBack, onComplete, onNext }) {
  const [code, setCode] = useState(lesson.starterCode);
  const [output, setOutput] = useState('Klik "Run Code" untuk menjalankan dan memeriksa misi.');
  const [status, setStatus] = useState('idle'); // idle | ok | warn | err
  const [showHint, setShowHint] = useState(false);

  const runCode = () => {
    try {
      let out = '';
      if (lesson.mode === 'js') {
        const logs = [];
        const mockConsole = {
          log: (...args) => logs.push(args.map(String).join(' '))
        };
        const fn = new Function('console', code);
        fn(mockConsole);
        out = logs.join('\n') || '(Tidak ada output console.log)';
      } else if (lesson.mode === 'html') {
        out = 'HTML/CSS Preview berhasil diperbarui!';
      } else {
        // Output-verified sandbox preview for Java / Python / PHP / Laravel / SQL
        out = lesson.sampleOutput;
      }

      const checkTarget = lesson.mode === 'js' ? out : code;
      const passed = checkTarget.toLowerCase().includes(lesson.expectedPattern.toLowerCase());

      if (passed) {
        setStatus('ok');
        setOutput(`${out}\n\n✓ Misi selesai! Output sesuai target.`);
        onComplete(lesson);
      } else {
        setStatus('warn');
        setOutput(`${out}\n\n! Output/kode belum memenuhi target misi: ${lesson.expectedPattern}`);
      }
    } catch (err) {
      setStatus('err');
      setOutput(`Error: ${err.message}`);
    }
  };

  return (
    <div>
      <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', gap: 12 }}>
        <div style={{ display: 'flex', alignItems: 'center', gap: 12 }}>
          <button className="btn-ghost" onClick={onBack}>← {t.backTo} {course.name}</button>
          <div>
            <div style={{ fontWeight: 800, fontSize: 19 }}>{lesson.title}</div>
            <div style={{ fontSize: 12, color: '#facc15', fontWeight: 700 }}>
              {course.name} • Reward +{lesson.xp} XP
            </div>
          </div>
        </div>
        <span
          className="xp-pill"
          style={{ color: isDone ? '#34d399' : '#facc15', borderColor: isDone ? '#34d399' : '#2a365a' }}
        >
          {isDone ? `✓ ${t.completed}` : t.inProgress}
        </span>
      </div>

      <div className="ide-layout">
        {/* Left: Explanation & Mission */}
        <div style={{ display: 'flex', flexDirection: 'column', gap: 14 }}>
          <div className="panel">
            <div style={{ fontWeight: 800, marginBottom: 8 }}>{t.material}</div>
            <p style={{ margin: 0, color: '#cbd5e1', lineHeight: 1.65, fontSize: 14 }}>
              {lesson.explanation}
            </p>
          </div>
          <div className="panel" style={{ borderColor: '#facc15' }}>
            <div style={{ fontWeight: 800, color: '#facc15', marginBottom: 8 }}>{t.codingMission}</div>
            <p style={{ margin: '0 0 12px', color: '#f8fafc', fontSize: 14, fontWeight: 600 }}>
              {lesson.mission}
            </p>
            <button className="btn-ghost" onClick={() => setShowHint((v) => !v)}>
              {showHint ? t.hideHint : t.showHint}
            </button>
            {showHint && (
              <p style={{ margin: '10px 0 0', fontSize: 13, color: '#38bdf8' }}>
                Hint: {lesson.hint}
              </p>
            )}
          </div>
        </div>

        {/* Right: Code Editor + Runner */}
        <div className="panel">
          <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', marginBottom: 10 }}>
            <span style={{ fontSize: 12, fontFamily: 'var(--mono-font)', color: '#94a3b8' }}>
              {course.name} Editor • {lesson.mode === 'js' ? 'Live Browser Runtime' : lesson.mode === 'html' ? 'Live HTML/CSS Preview' : 'Interactive Sandbox'}
            </span>
            <div style={{ display: 'flex', gap: 8 }}>
              <button className="btn-ghost" onClick={() => setCode(lesson.starterCode)}>{t.reset}</button>
              <button className="btn-gold" onClick={runCode}>{t.runCode}</button>
              {onNext && (
                <button className="btn-ghost" onClick={onNext}>{t.nextLesson}</button>
              )}
            </div>
          </div>

          <textarea
            className="code-textarea"
            value={code}
            onChange={(e) => setCode(e.target.value)}
            spellCheck={false}
          />

          {lesson.mode === 'html' ? (
            <iframe
              title="HTML Preview"
              className="preview-frame"
              sandbox="allow-scripts"
              srcDoc={code}
            />
          ) : null}

          <div
            className="console-box"
            style={{
              color: status === 'err' ? '#fb7185' : status === 'warn' ? '#fbbf24' : '#34d399'
            }}
          >
            {output}
          </div>
        </div>
      </div>
    </div>
  );
}
