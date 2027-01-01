package com.javalogic.views.components;

import com.javalogic.config.Theme;

import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.LayoutManager;
import java.awt.RenderingHints;

/**
 * Kartu bergaya RPG cozy fantasy dengan bevel halus dan border tegas.
 */
public class CardPanel extends JPanel {
    private Color cardColor;
    private Color borderColor;
    private final int radius;

    public CardPanel(LayoutManager layout) {
        this(layout, Theme.SURFACE, Theme.BORDER, 14, 16);
    }

    public CardPanel(LayoutManager layout, Color cardColor, Color borderColor, int radius, int padding) {
        super(layout);
        this.cardColor = cardColor;
        this.borderColor = borderColor;
        this.radius = radius;
        setOpaque(false);
        setBorder(new EmptyBorder(padding, padding, padding, padding));
    }

    public void setBorderColor(Color borderColor) {
        this.borderColor = borderColor;
        repaint();
    }

    public void setCardColor(Color cardColor) {
        this.cardColor = cardColor;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        int w = getWidth() - 1;
        int h = getHeight() - 1;

        // Subtle pixel-RPG shadow lip
        g2.setColor(new Color(6, 10, 20, 120));
        g2.fillRoundRect(0, 3, w, h - 2, radius, radius);

        g2.setColor(cardColor);
        g2.fillRoundRect(0, 0, w, h - 2, radius, radius);

        // Top inner highlight
        g2.setColor(new Color(255, 255, 255, 16));
        g2.drawRoundRect(1, 1, w - 2, h - 4, radius - 1, radius - 1);

        g2.setStroke(new BasicStroke(1.5f));
        g2.setColor(borderColor);
        g2.drawRoundRect(0, 0, w, h - 2, radius, radius);
        g2.dispose();
        super.paintComponent(g);
    }
}
