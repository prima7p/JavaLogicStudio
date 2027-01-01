package com.javalogic.services;

import com.javalogic.config.AppConfig;
import com.javalogic.models.PlayerProfile;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.Properties;

/**
 * Menyimpan dan memuat progres petualangan pemain secara lokal.
 */
public class GameProgressService {
    private final Path saveFile;

    public GameProgressService() {
        this(AppConfig.GAME_SAVE_FILE);
    }

    public GameProgressService(Path saveFile) {
        this.saveFile = saveFile;
    }

    public PlayerProfile load() {
        PlayerProfile profile = new PlayerProfile();
        if (Files.exists(saveFile)) {
            Properties props = new Properties();
            try (InputStream is = Files.newInputStream(saveFile)) {
                props.load(is);
                profile.setPlayerName(props.getProperty("playerName", "Adventurer"));
                profile.setXp(parseInt(props.getProperty("xp"), 0));
                profile.setTotalCodeRuns(parseInt(props.getProperty("totalCodeRuns"), 0));
                profile.setDailyCodeRuns(parseInt(props.getProperty("dailyCodeRuns"), 0));
                profile.setDailyMissionsCompleted(parseInt(props.getProperty("dailyMissionsCompleted"), 0));
                profile.setDailyXpEarned(parseInt(props.getProperty("dailyXpEarned"), 0));
                profile.setStreakDays(parseInt(props.getProperty("streakDays"), 1));
                profile.setLastActiveDate(props.getProperty("lastActiveDate", LocalDate.now().toString()));
                profile.setLastWorldId(props.getProperty("lastWorldId", "village"));
                profile.setLastMissionId(props.getProperty("lastMissionId", "v-hello"));

                loadSet(props.getProperty("completedMissions", ""), profile::loadCompleted);
                loadSet(props.getProperty("unlockedBadges", ""), profile::loadBadge);
                loadSet(props.getProperty("claimedQuests", ""), profile::loadClaimedQuest);
            } catch (IOException ignored) {
            }
        }
        profile.checkDailyReset(LocalDate.now().toString());
        return profile;
    }

    public void save(PlayerProfile profile) {
        try {
            Path parent = saveFile.getParent();
            if (parent != null && !Files.exists(parent)) {
                Files.createDirectories(parent);
            }
            Properties props = new Properties();
            props.setProperty("playerName", profile.getPlayerName());
            props.setProperty("xp", String.valueOf(profile.getXp()));
            props.setProperty("totalCodeRuns", String.valueOf(profile.getTotalCodeRuns()));
            props.setProperty("dailyCodeRuns", String.valueOf(profile.getDailyCodeRuns()));
            props.setProperty("dailyMissionsCompleted", String.valueOf(profile.getDailyMissionsCompleted()));
            props.setProperty("dailyXpEarned", String.valueOf(profile.getDailyXpEarned()));
            props.setProperty("streakDays", String.valueOf(profile.getStreakDays()));
            props.setProperty("lastActiveDate", profile.getLastActiveDate());
            props.setProperty("lastWorldId", profile.getLastWorldId());
            props.setProperty("lastMissionId", profile.getLastMissionId());
            props.setProperty("completedMissions", String.join(",", profile.getCompletedMissionIds()));
            props.setProperty("unlockedBadges", String.join(",", profile.getUnlockedBadgeIds()));
            props.setProperty("claimedQuests", String.join(",", profile.getClaimedQuestIds()));

            try (OutputStream os = Files.newOutputStream(saveFile)) {
                props.store(os, "JavaLogic Studio Adventure Save");
            }
        } catch (IOException ignored) {
        }
    }

    private void loadSet(String raw, java.util.function.Consumer<String> consumer) {
        if (raw == null || raw.isBlank()) return;
        for (String item : raw.split(",")) {
            if (!item.isBlank()) consumer.accept(item.trim());
        }
    }

    private int parseInt(String val, int fallback) {
        try {
            return val == null ? fallback : Integer.parseInt(val.trim());
        } catch (NumberFormatException e) {
            return fallback;
        }
    }
}
