package com.javalogic.config;

import java.awt.Color;
import java.awt.Font;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Palet warna dan tipografi modern untuk JavaLogic Studio.
 * Memuat nilai dari /styles/theme.properties dengan fallback default.
 */
public final class Theme {
    private static final Properties PROPS = loadProperties();

    public static final Color PRIMARY = color("color.primary", "#2563EB");
    public static final Color PRIMARY_HOVER = color("color.primary.hover", "#1D4ED8");
    public static final Color SECONDARY = color("color.secondary", "#1E293B");
    public static final Color SECONDARY_LIGHT = color("color.secondary.light", "#334155");
    public static final Color BACKGROUND = color("color.background", "#F8FAFC");
    public static final Color SURFACE = color("color.surface", "#FFFFFF");
    public static final Color BORDER = color("color.border", "#E2E8F0");
    public static final Color ACCENT = color("color.accent", "#38BDF8");
    public static final Color TEXT = color("color.text", "#0F172A");
    public static final Color TEXT_MUTED = color("color.text.muted", "#64748B");
    public static final Color SUCCESS = color("color.success", "#16A34A");
    public static final Color WARNING = color("color.warning", "#D97706");
    public static final Color DANGER = color("color.danger", "#DC2626");

    // Warna editor / syntax highlighting
    public static final Color CODE_BG = new Color(15, 23, 42);        // #0F172A
    public static final Color CODE_FG = new Color(226, 232, 240);     // #E2E8F0
    public static final Color CODE_KEYWORD = new Color(96, 165, 250); // #60A5FA
    public static final Color CODE_TYPE = new Color(56, 189, 248);    // #38BDF8
    public static final Color CODE_STRING = new Color(74, 222, 128);  // #4ADE80
    public static final Color CODE_COMMENT = new Color(148, 163, 184);// #94A3B8
    public static final Color CODE_NUMBER = new Color(251, 191, 36);  // #FBBF24

    // Font family
    private static final String UI_FONT_NAME = resolveUiFont();
    private static final String MONO_FONT_NAME = resolveMonoFont();

    public static final Font FONT_TITLE = new Font(UI_FONT_NAME, Font.BOLD, 24);
    public static final Font FONT_SUBTITLE = new Font(UI_FONT_NAME, Font.BOLD, 16);
    public static final Font FONT_SECTION = new Font(UI_FONT_NAME, Font.BOLD, 14);
    public static final Font FONT_BODY = new Font(UI_FONT_NAME, Font.PLAIN, 13);
    public static final Font FONT_BODY_BOLD = new Font(UI_FONT_NAME, Font.BOLD, 13);
    public static final Font FONT_SMALL = new Font(UI_FONT_NAME, Font.PLAIN, 12);
    public static final Font FONT_BADGE = new Font(UI_FONT_NAME, Font.BOLD, 11);
    public static final Font FONT_CODE = new Font(MONO_FONT_NAME, Font.PLAIN, 13);
    public static final Font FONT_CODE_SMALL = new Font(MONO_FONT_NAME, Font.PLAIN, 12);

    private Theme() {
    }

    private static Properties loadProperties() {
        Properties props = new Properties();
        try (InputStream is = Theme.class.getResourceAsStream("/styles/theme.properties")) {
            if (is != null) {
                props.load(is);
            }
        } catch (IOException ignored) {
            // Gunakan warna fallback default
        }
        return props;
    }

    private static Color color(String key, String fallbackHex) {
        String hex = PROPS.getProperty(key, fallbackHex).trim();
        return Color.decode(hex);
    }

    private static String resolveUiFont() {
        String os = System.getProperty("os.name", "").toLowerCase();
        return os.contains("win") ? "Segoe UI" : Font.SANS_SERIF;
    }

    private static String resolveMonoFont() {
        String os = System.getProperty("os.name", "").toLowerCase();
        return os.contains("win") ? "Consolas" : Font.MONOSPACED;
    }
}
