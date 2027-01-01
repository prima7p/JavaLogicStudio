import React, { useEffect, useState } from 'react';
import { COURSES } from './data/courses.js';
import { TRANSLATIONS } from './data/i18n.js';
import CourseView from './components/CourseView.jsx';
import LessonIde from './components/LessonIde.jsx';
import QuizIde from './components/QuizIde.jsx';
import BuildPlayground from './components/BuildPlayground.jsx';
import ProfileView from './components/ProfileView.jsx';
import { FloatingCompanion } from './components/AmbientEffects.jsx';

const SAVE_KEY = 'javalogic_web_progress_v1';
const THEME_KEY = 'javalogic_web_theme_v1';
const LANG_KEY = 'javalogic_web_lang_v1';

function loadTheme() {
  try { return localStorage.getItem(THEME_KEY) || 'dark'; } catch { return 'dark'; }
}

function loadLang() {
  try {
    const saved = localStorage.getItem(LANG_KEY);
    return TRANSLATIONS[saved] ? saved : 'id';
  } catch {
    return 'id';
  }
}

function loadProgress() {
  try {
    const raw = localStorage.getItem(SAVE_KEY);
    if (raw) {
      const parsed = JSON.parse(raw);
      return { name: 'Explorer', xp: 0, completed: [], ...parsed };
    }
  } catch {
    // ignore
  }
  return { name: 'Explorer', xp: 0, completed: [] };
}

export default function App() {
  const [page, setPage] = useState('learn');
  const [selectedCourse, setSelectedCourse] = useState(COURSES[0]);
  const [activeLesson, setActiveLesson] = useState(null);
  const [progress, setProgress] = useState(loadProgress);
  const [theme, setTheme] = useState(loadTheme);
  const [lang, setLang] = useState(loadLang);
  const [toast, setToast] = useState(null);

  const t = TRANSLATIONS[lang] || TRANSLATIONS.id;

  useEffect(() => {
    document.documentElement.setAttribute('data-theme', theme);
    try { localStorage.setItem(THEME_KEY, theme); } catch { /* ignore */ }
  }, [theme]);

  useEffect(() => {
    try { localStorage.setItem(LANG_KEY, lang); } catch { /* ignore */ }
  }, [lang]);

  useEffect(() => {
    try { localStorage.setItem(SAVE_KEY, JSON.stringify(progress)); } catch { /* ignore */ }
  }, [progress]);

  const showToast = (msg) => {
    setToast(msg);
    setTimeout(() => setToast(null), 2800);
  };

  const handleCompleteLesson = (lesson) => {
    setProgress((prev) => {
      if (prev.completed.includes(lesson.id)) return prev;
      showToast(`Mission Complete! +${lesson.xp} XP`);
      return { ...prev, xp: prev.xp + lesson.xp, completed: [...prev.completed, lesson.id] };
    });
  };

  const handleEarnXp = (amount, label) => {
    setProgress((prev) => ({ ...prev, xp: prev.xp + amount }));
    showToast(`${label} (+${amount} XP)`);
  };

  const handleUpdateName = (name) => {
    setProgress((prev) => ({ ...prev, name }));
    showToast(`✓ ${name}`);
  };

  const level = 1 + Math.floor(progress.xp / 120);

  return (
    <div>
      <header className="navbar">
        <div className="brand" onClick={() => setPage('learn')} style={{ cursor: 'pointer' }}>
          <span className="brand-badge">JL</span>
          <span>JavaLogic Studio</span>
        </div>

        <nav className="nav-links">
          <button
            className={`nav-btn ${page === 'learn' || page === 'lesson' ? 'active' : ''}`}
            onClick={() => setPage('learn')}
          >
            {t.navLearn}
          </button>
          <button
            className={`nav-btn ${page === 'quiz' ? 'active' : ''}`}
            onClick={() => setPage('quiz')}
          >
            {t.navQuiz}
          </button>
          <button
            className={`nav-btn ${page === 'build' ? 'active' : ''}`}
            onClick={() => setPage('build')}
          >
            {t.navBuild}
          </button>
          <button
            className={`nav-btn ${page === 'profile' ? 'active' : ''}`}
            onClick={() => setPage('profile')}
          >
            {t.navProfile}
          </button>
        </nav>

        <div className="nav-user">
          <select
            value={lang}
            onChange={(e) => setLang(e.target.value)}
            className="btn-ghost"
            style={{ padding: '6px 10px', fontSize: 12, background: 'var(--card)' }}
            title="Pilih bahasa / Language"
          >
            <option value="id">ID - Indonesia</option>
            <option value="en">EN - English</option>
            <option value="jp">JP - 日本語</option>
          </select>

          <button
            className="btn-ghost"
            style={{ padding: '6px 12px', fontSize: 12 }}
            onClick={() => setTheme((prev) => (prev === 'dark' ? 'light' : 'dark'))}
            title="Ganti tema gelap / terang"
          >
            {theme === 'dark' ? t.themeDark : t.themeLight}
          </button>

          <span className="xp-pill" onClick={() => setPage('profile')} style={{ cursor: 'pointer' }}>
            Lv {level} • {progress.xp} XP
          </span>
          <img
            src="/assets/player_avatar.jpg"
            alt="Player"
            className="nav-avatar"
            onClick={() => setPage('profile')}
            style={{ cursor: 'pointer' }}
          />
        </div>
      </header>

      <main className="container">
        {page === 'learn' && (
          <CourseView
            t={t}
            selectedCourse={selectedCourse}
            onSelectCourse={setSelectedCourse}
            onOpenLesson={(course, lesson) => {
              setSelectedCourse(course);
              setActiveLesson(lesson);
              setPage('lesson');
            }}
            onOpenProfile={() => setPage('profile')}
            progress={progress}
          />
        )}

        {page === 'lesson' && activeLesson && (() => {
          const allLessons = selectedCourse.chapters.flatMap((ch) => ch.lessons);
          const curIdx = allLessons.findIndex((l) => l.id === activeLesson.id);
          const nextLesson = curIdx >= 0 && curIdx + 1 < allLessons.length ? allLessons[curIdx + 1] : null;
          return (
            <LessonIde
              t={t}
              key={activeLesson.id}
              course={selectedCourse}
              lesson={activeLesson}
              isDone={progress.completed.includes(activeLesson.id)}
              onBack={() => setPage('learn')}
              onComplete={handleCompleteLesson}
              onNext={nextLesson ? () => setActiveLesson(nextLesson) : null}
            />
          );
        })()}

        {page === 'quiz' && <QuizIde t={t} onEarnXp={handleEarnXp} />}

        {page === 'build' && <BuildPlayground t={t} onEarnXp={handleEarnXp} />}

        {page === 'profile' && (
          <ProfileView
            t={t}
            progress={progress}
            onUpdateName={handleUpdateName}
            onSelectCourse={(course) => {
              setSelectedCourse(course);
              setPage('learn');
            }}
          />
        )}
      </main>

      <FloatingCompanion
        onClick={() => {
          const tip = t.tips[Math.floor(Math.random() * t.tips.length)];
          showToast(tip);
        }}
      />

      {toast && <div className="toast">{toast}</div>}
    </div>
  );
}
