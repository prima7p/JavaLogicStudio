package com.javalogic.services;

import java.util.Arrays;

/**
 * Layanan validasi input pengguna untuk mencegah error runtime
 * dan memastikan data sesuai aturan bisnis.
 */
public final class ValidationService {
    private ValidationService() {
    }

    public static String requireNonBlank(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " tidak boleh kosong.");
        }
        return value.trim();
    }

    public static int parseInt(String raw, String fieldName) {
        String cleaned = requireNonBlank(raw, fieldName);
        try {
            return Integer.parseInt(cleaned);
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException(fieldName + " harus berupa bilangan bulat yang valid.");
        }
    }

    public static double parseDouble(String raw, String fieldName) {
        String cleaned = requireNonBlank(raw, fieldName).replace(",", ".");
        try {
            double val = Double.parseDouble(cleaned);
            if (Double.isNaN(val) || Double.isInfinite(val)) {
                throw new IllegalArgumentException(fieldName + " bukan angka yang valid.");
            }
            return val;
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException(fieldName + " harus berupa angka yang valid.");
        }
    }

    public static double parseDoubleInRange(String raw, String fieldName, double min, double max) {
        double val = parseDouble(raw, fieldName);
        if (val < min || val > max) {
            throw new IllegalArgumentException(
                    String.format("%s harus berada di antara %.0f dan %.0f.", fieldName, min, max));
        }
        return val;
    }

    public static double parsePositiveDouble(String raw, String fieldName) {
        double val = parseDouble(raw, fieldName);
        if (val <= 0) {
            throw new IllegalArgumentException(fieldName + " harus lebih besar dari 0.");
        }
        return val;
    }

    public static int parsePositiveInt(String raw, String fieldName) {
        int val = parseInt(raw, fieldName);
        if (val <= 0) {
            throw new IllegalArgumentException(fieldName + " harus lebih besar dari 0.");
        }
        return val;
    }

    public static int[] parseIntArray(String raw) {
        String cleaned = requireNonBlank(raw, "Daftar angka");
        String[] parts = cleaned.split("[,\\s]+");
        int[] numbers = Arrays.stream(parts)
                .filter(s -> !s.isBlank())
                .mapToInt(s -> parseInt(s, "Elemen '" + s + "'"))
                .toArray();
        if (numbers.length == 0) {
            throw new IllegalArgumentException("Masukkan minimal satu angka (contoh: 42, 17, 8, 99, 23).");
        }
        return numbers;
    }
}
