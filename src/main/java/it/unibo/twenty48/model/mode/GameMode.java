package it.unibo.twenty48.model.mode;

import it.unibo.twenty48.model.logic.SpawnStrategy;

public interface GameMode {
    String getDisplayName();
    GameModeType getType();
    SpawnStrategy getSpawnStrategy();
    boolean hasTimer();
    int getInitialTimeSeconds();
    boolean allowsGameOver();
    boolean shouldShuffleWhenNoMoves();
    int getSpawnsPerMove();
}
