package it.unibo.twenty48.model.game;

public record MoveResult(boolean changed, int scoreGained, boolean spawned) {
    public static final MoveResult NO_CHANGE = new MoveResult(false, 0, false);
}
