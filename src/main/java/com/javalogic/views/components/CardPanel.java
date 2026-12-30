package com.javalogic.views.components;

import com.javalogic.config.Theme;

import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.LayoutManager;
import java.awt.RenderingHints;

/**
 * Panel kartu modern dengan sudut membulat dan border halus.
 */
public class CardPanel extends JPanel {
    private final Color cardColor;
    private final Color borderColor;
    private final int radius;

    public CardPanel(LayoutManager layout) {
        this(layout, Theme.SURFACE, Theme.BORDER, 14, 18);
    }

    public CardPanel(LayoutManager layout, Color cardColor, Color borderColor, int radius, int padding) {
        super(layout);
        this.cardColor = cardColor;
        this.borderColor = borderColor;
        this.radius = radius;
        setOpaque(false);
        setBorder(new EmptyBorder(padding, padding, padding, padding));
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(cardColor);
        g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radius, radius);
        g2.setColor(borderColor);
        g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radius, radius);
        g2.dispose();
        super.paintComponent(g);
    }
}
