package it.unibo.twenty48.model.persistence;

import it.unibo.twenty48.model.mode.GameModeType;

import java.util.Map;

public record SaveData(Map<String, Integer> bestScores) {

    public int bestScoreFor(final int boardSize, final GameModeType modeType) {
        return bestScores.getOrDefault(key(boardSize, modeType), 0);
    }

    public Map<String, Integer> bestScores() {
        return Map.copyOf(bestScores);
    }

    public static String key(final int boardSize, final GameModeType modeType) {
        return boardSize + "." + modeType.name();
    }
}
