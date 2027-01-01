package com.javalogic.config;

import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Konfigurasi global JavaLogic Studio — 2D Pixel-Art Adventure Edition.
 */
public final class AppConfig {
    public static final String APP_NAME = "JavaLogic Studio";
    public static final String APP_VERSION = "2.0.0";
    public static final String APP_SUBTITLE = "Pixel-Art Java Learning Adventure";

    public static final int DEFAULT_WIDTH = 1360;
    public static final int DEFAULT_HEIGHT = 840;
    public static final int MIN_WIDTH = 1040;
    public static final int MIN_HEIGHT = 680;

    public static final int RUNNER_TIMEOUT_SECONDS = 5;
    public static final int RUNNER_MAX_MEMORY_MB = 64;

    public static final Path DATA_DIR = Paths.get(
            System.getProperty("user.home"), ".javalogic-studio"
    );
    public static final Path PROGRESS_FILE = DATA_DIR.resolve("progress.properties");
    public static final Path GAME_SAVE_FILE = DATA_DIR.resolve("adventure-save.properties");

    private AppConfig() {
    }
}
