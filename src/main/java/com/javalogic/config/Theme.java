package com.javalogic.config;

import java.awt.Color;
import java.awt.Font;

/**
 * Original visual design system for JavaLogic Studio:
 * Cozy 16-bit fantasy pixel-art adventure palette.
 */
public final class Theme {
    // Core cozy fantasy dark-indigo surfaces
    public static final Color BACKGROUND = new Color(14, 20, 36);        // #0E1424
    public static final Color SIDEBAR_BG = new Color(18, 25, 45);        // #12192D
    public static final Color SURFACE = new Color(25, 35, 62);           // #19233E
    public static final Color SURFACE_ALT = new Color(33, 46, 80);       // #212E50
    public static final Color SURFACE_HOVER = new Color(41, 57, 98);     // #293962
    public static final Color BORDER = new Color(54, 72, 118);           // #364876
    public static final Color BORDER_LIGHT = new Color(82, 108, 170);    // #526CAA

    // Brand & RPG accents
    public static final Color PRIMARY = new Color(59, 130, 246);         // #3B82F6
    public static final Color PRIMARY_HOVER = new Color(96, 165, 250);   // #60A5FA
    public static final Color SECONDARY = new Color(18, 25, 45);         // #12192D
    public static final Color SECONDARY_LIGHT = new Color(41, 57, 98);   // #293962
    public static final Color ACCENT = new Color(56, 189, 248);          // #38BDF8
    public static final Color GOLD = new Color(245, 196, 81);            // #F5C451
    public static final Color GOLD_DARK = new Color(196, 142, 32);       // #C48E20
    public static final Color SUCCESS = new Color(52, 211, 153);         // #34D399
    public static final Color SUCCESS_DARK = new Color(16, 145, 100);    // #109164
    public static final Color WARNING = new Color(251, 191, 36);         // #FBBF24
    public static final Color DANGER = new Color(251, 113, 133);         // #FB7185
    public static final Color PURPLE = new Color(167, 139, 250);         // #A78BFA

    // Typography colors
    public static final Color TEXT = new Color(241, 245, 249);           // #F1F5F9
    public static final Color TEXT_MUTED = new Color(148, 163, 184);     // #94A3B8
    public static final Color TEXT_DIM = new Color(100, 116, 139);       // #64748B

    // Code editor syntax highlighting
    public static final Color CODE_BG = new Color(11, 16, 30);           // #0B101E
    public static final Color CODE_GUTTER = new Color(17, 24, 43);       // #11182B
    public static final Color CODE_FG = new Color(226, 232, 240);        // #E2E8F0
    public static final Color CODE_KEYWORD = new Color(125, 211, 252);   // #7DD3FC
    public static final Color CODE_TYPE = new Color(245, 196, 81);       // #F5C451
    public static final Color CODE_STRING = new Color(110, 231, 183);    // #6EE7B7
    public static final Color CODE_COMMENT = new Color(100, 116, 139);   // #64748B
    public static final Color CODE_NUMBER = new Color(253, 186, 116);    // #FDBA74

    // Fonts
    private static final String UI_FONT_NAME = resolveUiFont();
    private static final String MONO_FONT_NAME = resolveMonoFont();

    public static final Font FONT_HERO = new Font(UI_FONT_NAME, Font.BOLD, 28);
    public static final Font FONT_TITLE = new Font(UI_FONT_NAME, Font.BOLD, 22);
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

    private static String resolveUiFont() {
        String os = System.getProperty("os.name", "").toLowerCase();
        return os.contains("win") ? "Segoe UI" : Font.SANS_SERIF;
    }

    private static String resolveMonoFont() {
        String os = System.getProperty("os.name", "").toLowerCase();
        return os.contains("win") ? "Consolas" : Font.MONOSPACED;
    }
}
