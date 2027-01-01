package com.javalogic.views;

import com.javalogic.config.Theme;
import com.javalogic.controllers.GameController;
import com.javalogic.models.World;
import com.javalogic.utils.AssetLoader;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.Timer;
import javax.swing.border.EmptyBorder;
import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.FontMetrics;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.Stroke;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;
import java.util.List;
import java.util.function.Consumer;

/**
 * Peta dunia interaktif 2D dengan jalur petualangan antar 5 dunia
 * dan animasi marker pahlawan.
 */
public class WorldMapView extends JPanel {
    private final GameController gameController;
    private final Consumer<World> onOpenWorld;
    private int hoveredIndex = -1;
    private float animTick;

    public WorldMapView(GameController gameController, Consumer<World> onOpenWorld) {
        this.gameController = gameController;
        this.onOpenWorld = onOpenWorld;
        setBackground(Theme.BACKGROUND);
        setLayout(new BorderLayout());
        setBorder(new EmptyBorder(20, 26, 22, 26));

        JPanel head = new JPanel(new BorderLayout(0, 4));
        head.setOpaque(false);
        head.setBorder(new EmptyBorder(0, 0, 12, 0));
        JLabel title = new JLabel("World Map — 5 Kingdoms of Java");
        title.setFont(Theme.FONT_TITLE);
        title.setForeground(Theme.TEXT);
        JLabel sub = new JLabel("Klik dunia yang terbuka untuk menjelajahi level dan misi kodingnya.");
        sub.setFont(Theme.FONT_BODY);
        sub.setForeground(Theme.TEXT_MUTED);
        head.add(title, BorderLayout.NORTH);
        head.add(sub, BorderLayout.CENTER);
        add(head, BorderLayout.NORTH);

        MapCanvas canvas = new MapCanvas();
        add(canvas, BorderLayout.CENTER);

        Timer t = new Timer(45, e -> {
            animTick += 0.08f;
            canvas.repaint();
        });
        t.start();

        gameController.addStateListener(canvas::repaint);
    }

    private class MapCanvas extends JPanel {
        private static final int NODE_W = 190;
        private static final int NODE_H = 128;

        MapCanvas() {
            setOpaque(false);
            addMouseMotionListener(new MouseMotionAdapter() {
                @Override
                public void mouseMoved(MouseEvent e) {
                    int idx = hitTest(e.getX(), e.getY());
                    if (idx != hoveredIndex) {
                        hoveredIndex = idx;
                        setCursor(idx >= 0 ? Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
                                : Cursor.getDefaultCursor());
                        repaint();
                    }
                }
            });
            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    int idx = hitTest(e.getX(), e.getY());
                    if (idx >= 0) {
                        World w = gameController.getWorldRepository().getAllWorlds().get(idx);
                        if (gameController.isWorldUnlocked(w)) {
                            onOpenWorld.accept(w);
                        } else {
                            JOptionPane.showMessageDialog(MapCanvas.this,
                                    "Selesaikan minimal " + w.getRequiredPrevMissions()
                                            + " misi di dunia sebelumnya atau kumpulkan "
                                            + w.getRequiredXp() + " XP untuk membuka " + w.getName() + "!",
                                    "World Locked", JOptionPane.INFORMATION_MESSAGE);
                        }
                    }
                }
            });
        }

        private int hitTest(int mx, int my) {
            List<World> worlds = gameController.getWorldRepository().getAllWorlds();
            for (int i = 0; i < worlds.size(); i++) {
                World w = worlds.get(i);
                int cx = (int) (w.getMapX() * getWidth());
                int cy = (int) (w.getMapY() * getHeight());
                int x = cx - NODE_W / 2;
                int y = cy - NODE_H / 2;
                if (mx >= x && mx <= x + NODE_W && my >= y && my <= y + NODE_H) {
                    return i;
                }
            }
            return -1;
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int w = getWidth();
            int h = getHeight();

            // Rich starry fantasy ocean-map background
            g2.setPaint(new GradientPaint(0, 0, new Color(17, 29, 54), 0, h, new Color(10, 16, 30)));
            g2.fillRoundRect(0, 0, w - 1, h - 1, 18, 18);

            // Subtle decorative grid dots & twinkling stars
            for (int i = 0; i < 42; i++) {
                int sx = (i * 193) % Math.max(1, w);
                int sy = (i * 137) % Math.max(1, h);
                int a = 60 + (int) (Math.sin(animTick + i * 0.7) * 55);
                g2.setColor(new Color(148, 197, 255, Math.max(20, Math.min(180, a))));
                g2.fillOval(sx, sy, (i % 3 == 0) ? 3 : 2, (i % 3 == 0) ? 3 : 2);
            }

            List<World> worlds = gameController.getWorldRepository().getAllWorlds();

            // Draw dashed glowing adventure paths between worlds
            Stroke old = g2.getStroke();
            float[] dash = {10f, 8f};
            float dashPhase = (animTick * 12f) % 18f;
            g2.setStroke(new BasicStroke(3.2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND, 10f, dash, dashPhase));
            for (int i = 0; i < worlds.size() - 1; i++) {
                World a = worlds.get(i);
                World b = worlds.get(i + 1);
                int x1 = (int) (a.getMapX() * w);
                int y1 = (int) (a.getMapY() * h);
                int x2 = (int) (b.getMapX() * w);
                int y2 = (int) (b.getMapY() * h);
                boolean unlocked = gameController.isWorldUnlocked(b);
                g2.setColor(unlocked ? Theme.GOLD : new Color(71, 85, 105));
                g2.drawLine(x1, y1, x2, y2);
            }
            g2.setStroke(old);

            // Draw world island nodes
            String activeWorldId = gameController.getProfile().getLastWorldId();
            for (int i = 0; i < worlds.size(); i++) {
                World world = worlds.get(i);
                boolean unlocked = gameController.isWorldUnlocked(world);
                boolean hovered = (i == hoveredIndex);
                int bob = world.getId().equals(activeWorldId) ? (int) (Math.sin(animTick * 1.4) * 5) : 0;

                int cx = (int) (world.getMapX() * w);
                int cy = (int) (world.getMapY() * h) + bob;
                int x = cx - NODE_W / 2;
                int y = cy - NODE_H / 2;

                // Soft glow behind hovered or active world
                if (hovered || world.getId().equals(activeWorldId)) {
                    Color glow = world.getThemeColor();
                    g2.setColor(new Color(glow.getRed(), glow.getGreen(), glow.getBlue(), hovered ? 90 : 50));
                    g2.fillRoundRect(x - 6, y - 6, NODE_W + 12, NODE_H + 12, 20, 20);
                }

                // Image thumbnail
                BufferedImage img = AssetLoader.loadImage(world.getAssetPath());
                g2.setClip(new RoundRectangle2D.Float(x, y, NODE_W, NODE_H, 16, 16));
                AssetLoader.drawCover(g2, img, x, y, NODE_W, NODE_H);
                g2.setPaint(new GradientPaint(x, y + 40, new Color(10, 14, 24, 30),
                        x, y + NODE_H, new Color(10, 14, 24, unlocked ? 215 : 235)));
                g2.fillRect(x, y, NODE_W, NODE_H);
                if (!unlocked) {
                    g2.setColor(new Color(8, 12, 22, 130));
                    g2.fillRect(x, y, NODE_W, NODE_H);
                }
                g2.setClip(null);

                // Frame
                g2.setStroke(new BasicStroke(hovered ? 3f : 2f));
                g2.setColor(unlocked ? world.getThemeColor() : Theme.BORDER);
                g2.drawRoundRect(x, y, NODE_W, NODE_H, 16, 16);

                // Text labels
                int done = gameController.countCompletedInWorld(world);
                int total = world.getLessons().size();
                g2.setFont(Theme.FONT_BODY_BOLD);
                g2.setColor(unlocked ? Color.WHITE : Theme.TEXT_MUTED);
                g2.drawString(world.getName(), x + 12, y + NODE_H - 26);

                g2.setFont(Theme.FONT_BADGE);
                g2.setColor(unlocked ? world.getThemeColor() : Theme.TEXT_DIM);
                String meta = unlocked ? done + "/" + total + " missions cleared"
                        : "Locked • " + world.getRequiredXp() + " XP";
                g2.drawString(meta, x + 12, y + NODE_H - 10);

                // Active hero badge above current world
                if (world.getId().equals(activeWorldId)) {
                    String tag = "YOU ARE HERE";
                    g2.setFont(Theme.FONT_BADGE);
                    FontMetrics fm = g2.getFontMetrics();
                    int tw = fm.stringWidth(tag) + 16;
                    g2.setColor(Theme.GOLD);
                    g2.fillRoundRect(cx - tw / 2, y - 24, tw, 19, 10, 10);
                    g2.setColor(new Color(18, 20, 28));
                    g2.drawString(tag, cx - tw / 2 + 8, y - 10);
                }
            }

            g2.setStroke(new BasicStroke(1.5f));
            g2.setColor(Theme.BORDER);
            g2.drawRoundRect(0, 0, w - 1, h - 1, 18, 18);
            g2.dispose();
        }
    }
}
