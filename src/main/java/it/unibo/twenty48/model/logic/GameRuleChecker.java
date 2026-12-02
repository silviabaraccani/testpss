package it.unibo.twenty48.model.logic;

import it.unibo.twenty48.model.board.Board;
import it.unibo.twenty48.model.board.Position;

public final class GameRuleChecker {
    private final int targetValue;

    public GameRuleChecker(final int targetValue) {
        this.targetValue = targetValue;
    }

    public boolean hasWon(final Board board) {
        for (int row = 0; row < board.getSize(); row++) {
            for (int column = 0; column < board.getSize(); column++) {
                final var maybeTile = board.getTile(new Position(row, column));
                if (maybeTile.isPresent() && maybeTile.get().value() >= targetValue) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean hasAvailableMoves(final Board board) {
        if (!board.getEmptyPositions().isEmpty()) {
            return true;
        }
        for (int row = 0; row < board.getSize(); row++) {
            for (int column = 0; column < board.getSize(); column++) {
                final int value = board.getTile(new Position(row, column)).orElseThrow().value();
                if (row + 1 < board.getSize()) {
                    final int down = board.getTile(new Position(row + 1, column)).orElseThrow().value();
                    if (value == down) {
                        return true;
                    }
                }
                if (column + 1 < board.getSize()) {
                    final int right = board.getTile(new Position(row, column + 1)).orElseThrow().value();
                    if (value == right) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
