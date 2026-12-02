package it.unibo.twenty48.model.mode;

import it.unibo.twenty48.model.logic.SpawnStrategy;

public final class ZenMode implements GameMode {
    private final SpawnStrategy spawnStrategy;

    public ZenMode(final SpawnStrategy spawnStrategy) {
        this.spawnStrategy = spawnStrategy;
    }

    @Override
    public String getDisplayName() {
        return "Zen";
    }

    @Override
    public GameModeType getType() {
        return GameModeType.ZEN;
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
        return false;
    }

    @Override
    public boolean shouldShuffleWhenNoMoves() {
        return true;
    }

    @Override
    public int getSpawnsPerMove() {
        return 1;
    }
}
