package it.unibo.twenty48.model.mode;

import it.unibo.twenty48.model.logic.SpawnStrategy;

public final class HardMode implements GameMode {
    private final SpawnStrategy spawnStrategy;

    public HardMode(final SpawnStrategy spawnStrategy) {
        this.spawnStrategy = spawnStrategy;
    }

    @Override
    public String getDisplayName() {
        return "Hard";
    }

    @Override
    public GameModeType getType() {
        return GameModeType.HARD;
    }

    @Override
    public SpawnStrategy getSpawnStrategy() {
        return spawnStrategy;
    }

    @Override
    public boolean hasTimer() {
        return false;
    }

    @Override
    public int getInitialTimeSeconds() {
        return 0;
    }

    @Override
    public boolean allowsGameOver() {
        return true;
    }

    @Override
    public boolean shouldShuffleWhenNoMoves() {
        return false;
    }

    @Override
    public int getSpawnsPerMove() {
        return 2;
    }
}
