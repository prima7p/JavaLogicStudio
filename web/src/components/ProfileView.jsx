import React, { useState } from 'react';
import { COURSES, getAllLessonsFlat } from '../data/courses.js';

export default function ProfileView({ t, progress, onUpdateName, onSelectCourse }) {
  const [nameInput, setNameInput] = useState(progress.name || 'Explorer');

  const allLessons = getAllLessonsFlat();
  const doneCount = progress.completed.length;
  const totalCount = allLessons.length;
  const level = 1 + Math.floor(progress.xp / 120);
  const rank =
    level >= 8 ? 'Full-Stack Grandmaster' : level >= 4 ? 'Code Explorer' : 'Village Apprentice';

  const badges = [
    { id: 'first', code: '01', title: 'First Lesson', desc: 'Selesaikan 1 misi', unlocked: doneCount >= 1, color: '#34d399' },
    { id: 'xp100', code: 'XP', title: 'XP Collector', desc: 'Raih 100+ XP', unlocked: progress.xp >= 100, color: '#facc15' },
    { id: 'five', code: '05', title: 'Fast Learner', desc: 'Selesaikan 5 misi', unlocked: doneCount >= 5, color: '#38bdf8' },
    { id: 'lvl3', code: 'L3', title: 'Rising Coder', desc: 'Capai Level 3', unlocked: level >= 3, color: '#a78bfa' },
    { id: 'ten', code: '10', title: 'Polyglot Dev', desc: 'Selesaikan 10 misi', unlocked: doneCount >= 10, color: '#fb7185' },
    { id: 'all', code: 'GM', title: 'Studio Master', desc: 'Selesaikan semua misi', unlocked: doneCount >= totalCount, color: '#fbbf24' }
  ];

  const handleSaveName = (e) => {
    e.preventDefault();
    const trimmed = nameInput.trim();
    if (trimmed) onUpdateName(trimmed);
  };

  return (
    <div>
      <div className="panel" style={{ display: 'flex', gap: 22, alignItems: 'center', flexWrap: 'wrap' }}>
        <img
          src="/assets/player_avatar.jpg"
          alt="Avatar"
          style={{ width: 92, height: 92, borderRadius: 18, objectFit: 'cover', border: '3px solid #facc15' }}
        />
        <div style={{ flex: 1, minWidth: 220 }}>
          <div style={{ fontSize: 12, fontWeight: 700, color: '#facc15' }}>{rank}</div>
          <h1 style={{ margin: '4px 0', fontSize: 26 }}>{progress.name || 'Explorer'}</h1>
          <div style={{ color: '#94a3b8', fontSize: 14 }}>
            Level {level} • {progress.xp} Total XP • {doneCount}/{totalCount} Missions Completed
          </div>
          <div className="progress-track" style={{ maxWidth: 360, marginTop: 10 }}>
            <div
              className="progress-fill"
              style={{ width: `${((progress.xp % 120) / 120) * 100}%`, background: '#facc15' }}
            />
          </div>
        </div>
        <form onSubmit={handleSaveName} style={{ display: 'flex', gap: 8 }}>
          <input
            value={nameInput}
            onChange={(e) => setNameInput(e.target.value)}
            placeholder="Nama pemain..."
            style={{
              background: '#0c1020',
              color: '#fff',
              border: '1px solid #2a365a',
              borderRadius: 10,
              padding: '9px 12px'
            }}
          />
          <button type="submit" className="btn-ghost">{t.saveName}</button>
        </form>
      </div>

      <h2 style={{ margin: '28px 0 12px', fontSize: 18 }}>{t.badgesTitle}</h2>
      <div className="courses-catalog" style={{ marginTop: 0, gridTemplateColumns: 'repeat(auto-fill, minmax(175px, 1fr))' }}>
        {badges.map((b) => (
          <div
            key={b.id}
            className="panel"
            style={{
              textAlign: 'center',
              borderColor: b.unlocked ? b.color : '#2a365a',
              opacity: b.unlocked ? 1 : 0.55
            }}
          >
            <div
              style={{
                width: 48,
                height: 48,
                margin: '0 auto 10px',
                borderRadius: 12,
                display: 'grid',
                placeItems: 'center',
                fontFamily: 'var(--pixel-font)',
                fontSize: 12,
                color: b.unlocked ? '#0b1020' : '#94a3b8',
                background: b.unlocked ? b.color : '#1d2642'
              }}
            >
              {b.code}
            </div>
            <div style={{ fontWeight: 800, fontSize: 14 }}>{b.title}</div>
            <div style={{ fontSize: 12, color: '#94a3b8', marginTop: 4 }}>{b.desc}</div>
          </div>
        ))}
      </div>

      <h2 style={{ margin: '28px 0 12px', fontSize: 18 }}>{t.progressByTrack}</h2>
      <div className="panel">
        {COURSES.map((c) => {
          const lessons = c.chapters.flatMap((ch) => ch.lessons);
          const done = lessons.filter((l) => progress.completed.includes(l.id)).length;
          const pct = lessons.length ? Math.round((done / lessons.length) * 100) : 0;
          return (
            <div
              key={c.id}
              onClick={() => onSelectCourse(c)}
              style={{ cursor: 'pointer', padding: '10px 4px', borderBottom: '1px solid rgba(42,54,90,0.5)' }}
            >
              <div className="progress-label">
                <span style={{ color: '#f1f5f9', fontWeight: 700 }}>{c.name}</span>
                <span>{done} / {lessons.length} ({pct}%)</span>
              </div>
              <div className="progress-track">
                <div className="progress-fill" style={{ width: `${pct}%`, background: c.accent }} />
              </div>
            </div>
          );
        })}
      </div>
    </div>
  );
}
