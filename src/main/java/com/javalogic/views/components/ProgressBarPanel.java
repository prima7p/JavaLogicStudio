package com.javalogic.views.components;

import com.javalogic.config.Theme;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

/**
 * Bar progres horizontal membulat dengan warna tema aplikasi.
 */
public class ProgressBarPanel extends JPanel {
    private int percentage;
    private Color fillColor = Theme.PRIMARY;

    public ProgressBarPanel() {
        setOpaque(false);
        setPreferredSize(new Dimension(100, 10));
        setMinimumSize(new Dimension(60, 10));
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
        int h = getHeight();
        int w = getWidth();
        int arc = h;

        g2.setColor(Theme.BORDER);
        g2.fillRoundRect(0, 0, w, h, arc, arc);

        int fillW = (int) Math.round((w * percentage) / 100.0);
        if (fillW > 0) {
            g2.setColor(fillColor);
            g2.fillRoundRect(0, 0, fillW, h, arc, arc);
        }
        g2.dispose();
    }
}
