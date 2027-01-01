import React, { useState } from 'react';
import { COURSES } from '../data/courses.js';
import { HeroFireflies } from './AmbientEffects.jsx';

export default function CourseView({ t, selectedCourse, onSelectCourse, onOpenLesson, onOpenProfile, progress }) {
  const [openChapterId, setOpenChapterId] = useState(selectedCourse.chapters[0]?.id || null);

  const courseLessons = selectedCourse.chapters.flatMap((ch) => ch.lessons);
  const doneCount = courseLessons.filter((l) => progress.completed.includes(l.id)).length;
  const totalXpCourse = courseLessons.reduce((sum, l) => sum + l.xp, 0);
  const earnedXpCourse = courseLessons
    .filter((l) => progress.completed.includes(l.id))
    .reduce((sum, l) => sum + l.xp, 0);

  const resumeLesson =
    courseLessons.find((l) => !progress.completed.includes(l.id)) || courseLessons[0];

  const level = 1 + Math.floor(progress.xp / 120);
  const rank =
    level >= 8 ? 'Full-Stack Grandmaster' : level >= 4 ? 'Code Explorer' : 'Village Apprentice';

  return (
    <div>
      {/* Multi-language quick switcher strip */}
      <div className="track-strip">
        {COURSES.map((c) => (
          <button
            key={c.id}
            className={`track-chip ${c.id === selectedCourse.id ? 'active' : ''}`}
            style={{ '--chip-accent': c.accent }}
            onClick={() => {
              onSelectCourse(c);
              setOpenChapterId(c.chapters[0]?.id || null);
            }}
          >
            <span className="track-dot" style={{ background: c.accent }} />
            {c.name}
          </button>
        ))}
      </div>

      {/* Living animated hero banner */}
      <section className="hero-banner">
        <div
          className="hero-bg-layer"
          style={{ backgroundImage: `url(${selectedCourse.banner})` }}
        />
        <div className="hero-overlay" />
        <HeroFireflies count={14} />
        <div className="hero-content">
          <span className="hero-badge">{(t.levels && t.levels[selectedCourse.level]) || selectedCourse.level} &nbsp;•&nbsp; {t.course}</span>
          <h1 className="hero-title">{selectedCourse.name}</h1>
          <p className="hero-desc">{selectedCourse.tagline}</p>
          <button
            className="btn-gold"
            onClick={() => onOpenLesson(selectedCourse, resumeLesson)}
          >
            {t.resumeLearning}
          </button>
        </div>
      </section>

      {/* Main 2-column layout */}
      <div className="course-grid">
        {/* Left: Numbered collapsible chapter timeline */}
        <div className="panel">
          {selectedCourse.chapters.map((ch, idx) => {
            const chDone = ch.lessons.every((l) => progress.completed.includes(l.id));
            const isOpen = openChapterId === ch.id;
            return (
              <div className="chapter" key={ch.id}>
                <button
                  className="chapter-header"
                  onClick={() => setOpenChapterId(isOpen ? null : ch.id)}
                >
                  <div className="chapter-left">
                    <span className={`chapter-num ${chDone ? 'done' : ''}`}>
                      {chDone ? '✓' : idx + 1}
                    </span>
                    <span>{ch.title}</span>
                  </div>
                  <span style={{ color: '#94a3b8', fontSize: 13 }}>
                    {ch.lessons.length} {t.lessons} {isOpen ? '▲' : '▼'}
                  </span>
                </button>
                {isOpen && (
                  <div className="lesson-list">
                    {ch.lessons.map((lesson) => {
                      const done = progress.completed.includes(lesson.id);
                      return (
                        <button
                          key={lesson.id}
                          className={`lesson-item ${done ? 'done' : ''}`}
                          onClick={() => onOpenLesson(selectedCourse, lesson)}
                        >
                          <div style={{ textAlign: 'left' }}>
                            <div style={{ fontWeight: 700, fontSize: 14 }}>
                              {done ? '✓ ' : ''}{lesson.title}
                            </div>
                            <div className="lesson-meta">{lesson.summary}</div>
                          </div>
                          <span className="lesson-xp">+{lesson.xp} XP</span>
                        </button>
                      );
                    })}
                  </div>
                )}
              </div>
            );
          })}
        </div>

        {/* Right: Profile & Course Progress cards */}
        <aside className="side-stack">
          <div className="panel">
            <div className="profile-row">
              <img src="/assets/player_avatar.jpg" alt="Avatar" className="profile-avatar" />
              <div>
                <div style={{ fontWeight: 800, fontSize: 16 }}>{progress.name || 'Explorer'}</div>
                <div style={{ color: '#facc15', fontSize: 13, fontWeight: 700 }}>
                  Level {level}
                </div>
                <div style={{ color: '#94a3b8', fontSize: 12 }}>{rank}</div>
              </div>
            </div>
            <div className="progress-label">
              <span>{t.levelProgress}</span>
              <span>{progress.xp % 120} / 120 XP</span>
            </div>
            <div className="progress-track">
              <div
                className="progress-fill"
                style={{ width: `${((progress.xp % 120) / 120) * 100}%`, background: '#facc15' }}
              />
            </div>
            <button
              className="btn-ghost"
              style={{ width: '100%', marginTop: 12 }}
              onClick={onOpenProfile}
            >
              {t.viewProfile}
            </button>
          </div>

          <div className="panel">
            <div style={{ fontWeight: 800, fontSize: 15 }}>{t.courseProgress}</div>

            <div className="progress-row">
              <div className="progress-label">
                <span>{t.exercises}</span>
                <span>{doneCount} / {courseLessons.length}</span>
              </div>
              <div className="progress-track">
                <div
                  className="progress-fill"
                  style={{
                    width: `${courseLessons.length ? (doneCount / courseLessons.length) * 100 : 0}%`,
                    background: '#34d399'
                  }}
                />
              </div>
            </div>

            <div className="progress-row">
              <div className="progress-label">
                <span>{t.xpEarned}</span>
                <span>{earnedXpCourse} / {totalXpCourse}</span>
              </div>
              <div className="progress-track">
                <div
                  className="progress-fill"
                  style={{
                    width: `${totalXpCourse ? (earnedXpCourse / totalXpCourse) * 100 : 0}%`,
                    background: '#38bdf8'
                  }}
                />
              </div>
            </div>
          </div>
        </aside>
      </div>

      {/* All Languages Catalog */}
      <h2 style={{ marginTop: 40, fontSize: 19 }}>{t.exploreAll}</h2>
      <div className="courses-catalog">
        {COURSES.map((c) => {
          const total = c.chapters.reduce((s, ch) => s + ch.lessons.length, 0);
          return (
            <div
              key={c.id}
              className="catalog-card"
              onClick={() => {
                onSelectCourse(c);
                setOpenChapterId(c.chapters[0]?.id || null);
                window.scrollTo({ top: 0, behavior: 'smooth' });
              }}
            >
              <div className="catalog-thumb" style={{ backgroundImage: `url(${c.banner})` }} />
              <div className="catalog-body">
                <div style={{ fontSize: 11, fontWeight: 700, color: c.accent }}>{(t.levels && t.levels[c.level]) || c.level}</div>
                <div style={{ fontSize: 17, fontWeight: 800, margin: '4px 0' }}>{c.name}</div>
                <div style={{ fontSize: 12, color: '#94a3b8' }}>{total} {t.interactiveLessons}</div>
              </div>
            </div>
          );
        })}
      </div>
    </div>
  );
}
