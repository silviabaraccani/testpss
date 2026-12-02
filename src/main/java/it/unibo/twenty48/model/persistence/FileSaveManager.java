package it.unibo.twenty48.model.persistence;

import it.unibo.twenty48.model.mode.GameModeType;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Properties;

public final class FileSaveManager implements SaveManager {
    private static final String KEY_PREFIX = "bestScore.";
    private static final Path SAVE_PATH = Path.of(System.getProperty("user.home"), ".twenty48-save.properties");

    @Override
    public SaveData load() {
        final Properties properties = new Properties();
        if (Files.exists(SAVE_PATH)) {
            try (InputStream inputStream = Files.newInputStream(SAVE_PATH)) {
                properties.load(inputStream);
            } catch (IOException ex) {
                return new SaveData(Map.of());
            }
        }
        final Map<String, Integer> scores = new LinkedHashMap<>();
        for (final int boardSize : new int[] {4, 5}) {
            for (final GameModeType modeType : GameModeType.values()) {
                final String key = SaveData.key(boardSize, modeType);
                scores.put(key, parseInt(properties.getProperty(KEY_PREFIX + key)));
            }
        }
        return new SaveData(scores);
    }

    @Override
    public void saveBestScore(final int boardSize, final GameModeType modeType, final int score) {
        final SaveData current = load();
        final Properties properties = new Properties();

        for (final int size : new int[] {4, 5}) {
            for (final GameModeType type : GameModeType.values()) {
                final String key = SaveData.key(size, type);
                final int existing = current.bestScoreFor(size, type);
                final int updated = (size == boardSize && type == modeType)
                    ? Math.max(existing, score)
                    : existing;
                properties.setProperty(KEY_PREFIX + key, Integer.toString(updated));
            }
        }

        try (OutputStream outputStream = Files.newOutputStream(SAVE_PATH)) {
            properties.store(outputStream, "Twenty48 save data");
        } catch (IOException ex) {
            throw new IllegalStateException("Unable to save best score", ex);
        }
    }

    private static int parseInt(final String value) {
        if (value == null) {
            return 0;
        }
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException ex) {
            return 0;
        }
    }
}
