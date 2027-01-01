package com.javalogic.views.components;

import com.javalogic.config.Theme;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

/**
 * Progress bar XP bergaya RPG dengan gradasi berkilau.
 */
public class ProgressBarPanel extends JPanel {
    private int percentage;
    private Color fillColor = Theme.GOLD;

    public ProgressBarPanel() {
        setOpaque(false);
        setPreferredSize(new Dimension(120, 12));
        setMinimumSize(new Dimension(60, 12));
    }

    public void setPercentage(int percentage) {
        this.percentage = Math.max(0, Math.min(100, percentage));
        repaint();
    }

    public void setFillColor(Color fillColor) {
        this.fillColor = fillColor;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        int w = getWidth();
        int h = getHeight();

        g2.setColor(new Color(10, 15, 28));
        g2.fillRoundRect(0, 0, w, h, h, h);

        int fillW = (int) Math.round((w * percentage) / 100.0);
        if (fillW > 2) {
            Color bright = fillColor.brighter();
            g2.setPaint(new GradientPaint(0, 0, bright, fillW, h, fillColor));
            g2.fillRoundRect(1, 1, fillW - 2, h - 2, h, h);

            g2.setColor(new Color(255, 255, 255, 65));
            g2.fillRoundRect(3, 2, Math.max(2, fillW - 6), Math.max(2, (h - 4) / 2), h, h);
        }

        g2.setColor(Theme.BORDER);
        g2.drawRoundRect(0, 0, w - 1, h - 1, h, h);
        g2.dispose();
    }
}
