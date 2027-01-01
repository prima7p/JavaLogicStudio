import React, { useEffect, useState } from 'react';
import { QUIZZES } from '../data/quizzes.js';

export default function QuizIde({ t, onEarnXp }) {
  const [filter, setFilter] = useState('All');
  const [index, setIndex] = useState(0);
  const [answers, setAnswers] = useState({});
  const [submitted, setSubmitted] = useState(false);
  const [secondsLeft, setSecondsLeft] = useState(300);

  const list = filter === 'All' ? QUIZZES : QUIZZES.filter((q) => q.track === filter);
  const current = list[index] || list[0];

  useEffect(() => {
    if (submitted || secondsLeft <= 0) return;
    const t = setInterval(() => setSecondsLeft((s) => Math.max(0, s - 1)), 1000);
    return () => clearInterval(t);
  }, [submitted, secondsLeft]);

  const resetExam = (nextFilter = filter) => {
    setFilter(nextFilter);
    setIndex(0);
    setAnswers({});
    setSubmitted(false);
    setSecondsLeft(300);
  };

  const submitExam = () => {
    if (submitted) return;
    setSubmitted(true);
    const correctCount = list.filter((q, i) => answers[i] === q.correct).length;
    const pct = Math.round((correctCount / list.length) * 100);
    onEarnXp(Math.max(15, Math.round(pct / 2)), `Exam Submitted! Score: ${pct}%`);
  };

  const mm = String(Math.floor(secondsLeft / 60)).padStart(2, '0');
  const ss = String(secondsLeft % 60).padStart(2, '0');
  const correctTotal = list.filter((q, i) => answers[i] === q.correct).length;

  return (
    <div>
      <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', flexWrap: 'wrap', gap: 12 }}>
        <div>
          <h1 style={{ margin: 0, fontSize: 24 }}>{t.quizTitle}</h1>
          <p style={{ margin: '4px 0 0', color: '#94a3b8', fontSize: 14 }}>
            {t.quizSub}
          </p>
        </div>
        <div style={{ display: 'flex', gap: 8, alignItems: 'center' }}>
          <span className="xp-pill" style={{ color: secondsLeft <= 60 ? '#fb7185' : '#facc15' }}>
            {mm}:{ss}
          </span>
          <select
            value={filter}
            onChange={(e) => resetExam(e.target.value)}
            className="btn-ghost"
            style={{ background: '#161d34' }}
          >
            <option value="All">All Tracks</option>
            <option value="Java">Java</option>
            <option value="Web">Web (HTML/CSS/JS)</option>
            <option value="Python">Python</option>
            <option value="PHP & Laravel">PHP & Laravel</option>
          </select>
          <button className="btn-ghost" onClick={() => resetExam(filter)}>{t.reset}</button>
        </div>
      </div>

      <div className="quiz-grid">
        <div className="panel">
          <div style={{ fontWeight: 800, color: '#facc15' }}>{t.questionNav}</div>
          <div className="quiz-nums">
            {list.map((q, i) => {
              const cls = ['quiz-num-btn'];
              if (submitted) {
                cls.push(answers[i] === q.correct ? 'correct' : 'wrong');
              } else if (answers[i] !== undefined) {
                cls.push('answered');
              }
              if (i === index) cls.push('active');
              return (
                <button key={q.id} className={cls.join(' ')} onClick={() => setIndex(i)}>
                  {i + 1}
                </button>
              );
            })}
          </div>
          <div style={{ marginTop: 14, fontSize: 13, color: '#94a3b8' }}>
            {t.answered}: {Object.keys(answers).length} / {list.length}
          </div>
        </div>

        <div className="panel">
          <div style={{ display: 'flex', justifyContent: 'space-between', marginBottom: 10 }}>
            <span style={{ color: '#94a3b8', fontSize: 13, fontWeight: 700 }}>
              {t.questionOf} {index + 1} {t.of} {list.length}
            </span>
            <span style={{ color: '#facc15', fontSize: 12, fontWeight: 700 }}>
              {current.track} • {current.difficulty}
            </span>
          </div>

          <h3 style={{ margin: '0 0 8px', fontSize: 18 }}>{current.question}</h3>
          {current.code && <pre className="code-snippet">{current.code}</pre>}

          <div style={{ marginTop: 12 }}>
            {current.options.map((opt, oi) => {
              const cls = ['option-btn'];
              if (submitted) {
                if (oi === current.correct) cls.push('correct');
                else if (answers[index] === oi) cls.push('wrong');
              } else if (answers[index] === oi) {
                cls.push('selected');
              }
              return (
                <button
                  key={opt}
                  className={cls.join(' ')}
                  disabled={submitted}
                  onClick={() => setAnswers({ ...answers, [index]: oi })}
                >
                  {String.fromCharCode(65 + oi)}. &nbsp; {opt}
                </button>
              );
            })}
          </div>

          {submitted && (
            <div style={{ marginTop: 12, padding: 14, borderRadius: 12, background: '#11192e', border: '1px solid #38bdf8' }}>
              <div style={{ fontWeight: 800, color: '#34d399', marginBottom: 4 }}>
                Skor Akhir: {Math.round((correctTotal / list.length) * 100)}% ({correctTotal}/{list.length} Benar)
              </div>
              <div style={{ color: '#e2e8f0', fontSize: 13 }}>
                {t.explanation}: {current.explanation}
              </div>
            </div>
          )}

          <div style={{ display: 'flex', justifyContent: 'flex-end', gap: 10, marginTop: 16 }}>
            <button className="btn-ghost" disabled={index === 0} onClick={() => setIndex((i) => i - 1)}>
              {t.prev}
            </button>
            <button
              className="btn-ghost"
              disabled={index >= list.length - 1}
              onClick={() => setIndex((i) => i + 1)}
            >
              {t.next}
            </button>
            <button className="btn-gold" disabled={submitted} onClick={submitExam}>
              {t.submitExam}
            </button>
          </div>
        </div>
      </div>
    </div>
  );
}
