package com.javalogic.utils;

import com.javalogic.config.Theme;

import javax.swing.text.BadLocationException;
import javax.swing.text.SimpleAttributeSet;
import javax.swing.text.StyleConstants;
import javax.swing.text.StyledDocument;
import java.awt.Color;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Pewarna sintaks Java sederhana untuk menampilkan potongan kode
 * agar rapi dan mudah dibaca di dalam komponen JTextPane.
 */
public final class JavaSyntaxHighlighter {

    private static final Set<String> KEYWORDS = Set.of(
            "abstract", "boolean", "break", "case", "catch", "char", "class",
            "continue", "default", "do", "double", "else", "enum", "extends",
            "false", "final", "finally", "float", "for", "if", "implements",
            "import", "instanceof", "int", "interface", "long", "new", "null",
            "package", "private", "protected", "public", "record", "return",
            "static", "super", "switch", "this", "throw", "throws", "true",
            "try", "void", "while", "yield"
    );

    private static final Set<String> TYPES = Set.of(
            "String", "System", "Math", "Scanner", "List", "ArrayList",
            "Set", "HashSet", "Arrays", "Objects", "Student", "Book",
            "Integer", "Double", "Boolean", "IllegalArgumentException",
            "ArithmeticException", "Override"
    );

    private static final Pattern TOKEN_PATTERN = Pattern.compile(
            "(//[^\\n]*)|" +                     // line comment
            "(\"\"\"[\\s\\S]*?\"\"\"|\"(?:\\\\.|[^\"\\\\])*\")|" + // string / text block
            "('(?:\\\\.|[^'\\\\])')|" +          // char literal
            "\\b(\\d+(?:\\.\\d+)?[LlFfDd]?)\\b|" + // number
            "(@?[A-Za-z_][A-Za-z0-9_]*)"         // identifier / keyword / annotation
    );

    private JavaSyntaxHighlighter() {
    }

    public static void apply(StyledDocument doc, String code) {
        try {
            doc.remove(0, doc.getLength());
            doc.insertString(0, code, style(Theme.CODE_FG, false));

            Matcher matcher = TOKEN_PATTERN.matcher(code);
            while (matcher.find()) {
                int start = matcher.start();
                int len = matcher.end() - start;

                if (matcher.group(1) != null) {
                    doc.setCharacterAttributes(start, len, style(Theme.CODE_COMMENT, false), true);
                } else if (matcher.group(2) != null || matcher.group(3) != null) {
                    doc.setCharacterAttributes(start, len, style(Theme.CODE_STRING, false), true);
                } else if (matcher.group(4) != null) {
                    doc.setCharacterAttributes(start, len, style(Theme.CODE_NUMBER, false), true);
                } else if (matcher.group(5) != null) {
                    String word = matcher.group(5);
                    if (KEYWORDS.contains(word)) {
                        doc.setCharacterAttributes(start, len, style(Theme.CODE_KEYWORD, true), true);
                    } else if (word.startsWith("@") || TYPES.contains(word)) {
                        doc.setCharacterAttributes(start, len, style(Theme.CODE_TYPE, false), true);
                    }
                }
            }
        } catch (BadLocationException ignored) {
            // Aman diabaikan
        }
    }

    private static SimpleAttributeSet style(Color color, boolean bold) {
        SimpleAttributeSet attrs = new SimpleAttributeSet();
        StyleConstants.setForeground(attrs, color);
        StyleConstants.setBold(attrs, bold);
        return attrs;
    }
}
