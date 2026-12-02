package it.unibo.twenty48.model.board;

public record BoardSnapshot(Board board, int score, it.unibo.twenty48.model.game.GameState state, boolean endlessMode) {
}
