package com.javalogic.utils;

import javax.imageio.ImageIO;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Memuat dan men-cache aset pixel-art dari folder resources/assets/
 * dengan fallback gambar prosedural agar aplikasi tetap aman dijalankan.
 */
public final class AssetLoader {
    private static final Map<String, BufferedImage> CACHE = new ConcurrentHashMap<>();

    private AssetLoader() {
    }

    public static BufferedImage loadImage(String resourcePath) {
        return CACHE.computeIfAbsent(resourcePath, AssetLoader::readImage);
    }

    private static BufferedImage readImage(String path) {
        // Coba jalur utama (.jpg / .png)
        String[] candidates = {path, path.replace(".jpg", ".png"), path.replace(".png", ".jpg")};
        for (String candidate : candidates) {
            try (InputStream is = AssetLoader.class.getResourceAsStream(candidate)) {
                if (is != null) {
                    BufferedImage img = ImageIO.read(is);
                    if (img != null) return img;
                }
            } catch (IOException ignored) {
            }
        }
        return createFallbackArt(path);
    }

    private static BufferedImage createFallbackArt(String path) {
        int w = 320, h = 180;
        BufferedImage img = new BufferedImage(w, h, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = img.createGraphics();
        Color top = path.contains("forest") ? new Color(18, 52, 58)
                : path.contains("academy") ? new Color(36, 48, 92)
                : path.contains("city") ? new Color(24, 30, 56)
                : path.contains("kingdom") ? new Color(56, 88, 152)
                : new Color(54, 118, 168);
        Color bottom = top.darker().darker();
        g.setColor(top);
        g.fillRect(0, 0, w, h / 2);
        g.setColor(bottom);
        g.fillRect(0, h / 2, w, h / 2);
        g.dispose();
        return img;
    }

    /**
     * Menggambar gambar secara cover (aspect-fill) ke dalam area target.
     */
    public static void drawCover(Graphics2D g2, BufferedImage img, int x, int y, int width, int height) {
        if (img == null || width <= 0 || height <= 0) return;
        double imgRatio = (double) img.getWidth() / img.getHeight();
        double boxRatio = (double) width / height;
        int sx = 0, sy = 0, sw = img.getWidth(), sh = img.getHeight();

        if (imgRatio > boxRatio) {
            sw = (int) (img.getHeight() * boxRatio);
            sx = (img.getWidth() - sw) / 2;
        } else {
            sh = (int) (img.getWidth() / boxRatio);
            sy = (img.getHeight() - sh) / 2;
        }
        g2.drawImage(img, x, y, x + width, y + height, sx, sy, sx + sw, sy + sh, null);
    }
}
