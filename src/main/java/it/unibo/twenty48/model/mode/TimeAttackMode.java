package it.unibo.twenty48.model.mode;

import it.unibo.twenty48.model.logic.SpawnStrategy;

public final class TimeAttackMode implements GameMode {
    private static final int DEFAULT_SECONDS = 120;
    private final SpawnStrategy spawnStrategy;

    public TimeAttackMode(final SpawnStrategy spawnStrategy) {
        this.spawnStrategy = spawnStrategy;
    }

    @Override
    public String getDisplayName() {
        return "Time Attack";
    }

    @Override
    public GameModeType getType() {
        return GameModeType.TIME_ATTACK;
    }

    @Override
    public SpawnStrategy getSpawnStrategy() {
        return spawnStrategy;
    }

    @Override
    public boolean hasTimer() {
        return true;
    }

    @Override
    public int getInitialTimeSeconds() {
        return DEFAULT_SECONDS;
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
        return 1;
    }
}
