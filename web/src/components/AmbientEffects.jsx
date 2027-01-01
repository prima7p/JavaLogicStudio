import React, { useMemo } from 'react';

/**
 * Partikel kunang-kunang & sparkle melayang bergaya 16-bit pixel-art
 * agar banner hero terasa hidup seperti GIF animasi.
 */
export function HeroFireflies({ count = 14 }) {
  const dots = useMemo(
    () =>
      Array.from({ length: count }, (_, i) => ({
        id: i,
        left: `${6 + ((i * 73) % 88)}%`,
        top: `${12 + ((i * 41) % 74)}%`,
        size: i % 3 === 0 ? 6 : 4,
        delay: `${(i * 0.45).toFixed(2)}s`,
        duration: `${(3.2 + (i % 4) * 0.9).toFixed(2)}s`
      })),
    [count]
  );

  return (
    <div className="fireflies" aria-hidden="true">
      {dots.map((d) => (
        <span
          key={d.id}
          className="firefly"
          style={{
            left: d.left,
            top: d.top,
            width: d.size,
            height: d.size,
            animationDelay: d.delay,
            animationDuration: d.duration
          }}
        />
      ))}
    </div>
  );
}

/**
 * Companion pixel-art melayang di pojok kanan bawah yang dapat diklik
 * untuk memunculkan tips belajar singkat.
 */
export function FloatingCompanion({ onClick }) {
  return (
    <button
      className="companion-btn"
      onClick={onClick}
      title="Klik untuk tips koding!"
      aria-label="Coding companion"
    >
      <img src="/assets/player_avatar.jpg" alt="Companion" className="companion-img" />
      <span className="companion-tag">TIP</span>
    </button>
  );
}
