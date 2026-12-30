package com.javalogic.config;

import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Konfigurasi global aplikasi JavaLogic Studio.
 */
public final class AppConfig {
    public static final String APP_NAME = "JavaLogic Studio";
    public static final String APP_VERSION = "1.0.0";
    public static final String APP_SUBTITLE = "Java 21 Learning & Logic Lab";

    public static final int DEFAULT_WIDTH = 1280;
    public static final int DEFAULT_HEIGHT = 800;
    public static final int MIN_WIDTH = 960;
    public static final int MIN_HEIGHT = 640;

    public static final Path DATA_DIR = Paths.get(
            System.getProperty("user.home"), ".javalogic-studio"
    );
    public static final Path PROGRESS_FILE = DATA_DIR.resolve("progress.properties");

    private AppConfig() {
        // Utility class
    }
}
