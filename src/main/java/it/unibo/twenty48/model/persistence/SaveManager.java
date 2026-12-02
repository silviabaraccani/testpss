package it.unibo.twenty48.model.persistence;

import it.unibo.twenty48.model.mode.GameModeType;

public interface SaveManager {
    SaveData load();
    void saveBestScore(int boardSize, GameModeType modeType, int score);
}
