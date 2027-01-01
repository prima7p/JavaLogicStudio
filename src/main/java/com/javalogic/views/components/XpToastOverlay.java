package com.javalogic.views.components;

import com.javalogic.config.Theme;

import javax.swing.JComponent;
import javax.swing.Timer;
import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

/**
 * Overlay animasi toast melayang untuk reward XP, level-up, dan badge baru.
 */
public class XpToastOverlay extends JComponent {
    private String title = "";
    private String subtitle = "";
    private Color accent = Theme.GOLD;
    private float progress; // 0.0 -> 1.0
    private boolean active;
    private final Timer timer;

    public XpToastOverlay() {
        setOpaque(false);
        setVisible(false);
        timer = new Timer(25, e -> {
            progress += 0.018f;
            if (progress >= 1.0f) {
                active = false;
                setVisible(false);
                ((Timer) e.getSource()).stop();
            }
            repaint();
        });
    }

    public void showReward(String title, String subtitle, Color accent) {
        this.title = title;
        this.subtitle = subtitle;
        this.accent = accent;
        this.progress = 0f;
        this.active = true;
        setVisible(true);
        timer.restart();
    }

    @Override
    protected void paintComponent(Graphics g) {
        if (!active) return;
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        float alpha = progress < 0.15f ? progress / 0.15f
                : progress > 0.78f ? (1f - progress) / 0.22f
                : 1f;
        alpha = Math.max(0f, Math.min(1f, alpha));
        int lift = (int) (progress * 36);

        g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, alpha));
        int boxW = 360;
        int boxH = 74;
        int x = (getWidth() - boxW) / 2;
        int y = Math.max(24, getHeight() - 140 - lift);

        g2.setColor(new Color(14, 20, 36, 238));
        g2.fillRoundRect(x, y, boxW, boxH, 16, 16);
        g2.setColor(accent);
        g2.drawRoundRect(x, y, boxW, boxH, 16, 16);
        g2.drawRoundRect(x + 2, y + 2, boxW - 4, boxH - 4, 14, 14);

        g2.setFont(Theme.FONT_SUBTITLE);
        FontMetrics fm = g2.getFontMetrics();
        g2.setColor(accent);
        g2.drawString(title, x + (boxW - fm.stringWidth(title)) / 2, y + 32);

        g2.setFont(Theme.FONT_BODY);
        fm = g2.getFontMetrics();
        g2.setColor(Theme.TEXT);
        g2.drawString(subtitle, x + (boxW - fm.stringWidth(subtitle)) / 2, y + 54);

        g2.dispose();
    }
}
