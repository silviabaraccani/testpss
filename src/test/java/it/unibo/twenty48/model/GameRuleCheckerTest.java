package it.unibo.twenty48.model;

import it.unibo.twenty48.model.board.Board;
import it.unibo.twenty48.model.board.BoardImpl;
import it.unibo.twenty48.model.board.Position;
import it.unibo.twenty48.model.logic.GameRuleChecker;
import it.unibo.twenty48.model.tile.StandardTileFactory;
import it.unibo.twenty48.model.tile.TileFactory;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

final class GameRuleCheckerTest {
    private final TileFactory tileFactory = new StandardTileFactory();

    @Test
    void detectsWin() {
        final Board board = new BoardImpl(4);
        board.setTile(new Position(1, 1), tileFactory.create(2048));
        assertTrue(new GameRuleChecker(2048).hasWon(board));
    }

    @Test
    void detectsAvailableMovesWhenAdjacentEqualTilesExist() {
        final Board board = new BoardImpl(4);
        fillBoardNoSpaces(board);
        board.setTile(new Position(3, 2), tileFactory.create(8));
        board.setTile(new Position(3, 3), tileFactory.create(8));
        assertTrue(new GameRuleChecker(2048).hasAvailableMoves(board));
    }

    @Test
    void detectsNoAvailableMoves() {
        final Board board = new BoardImpl(4);
        int value = 2;
        for (int row = 0; row < 4; row++) {
            for (int column = 0; column < 4; column++) {
                board.setTile(new Position(row, column), tileFactory.create(value));
                value = value == 2 ? 4 : 2;
            }
            value = value == 2 ? 4 : 2;
        }
        assertFalse(new GameRuleChecker(2048).hasAvailableMoves(board));
    }

    private void fillBoardNoSpaces(final Board board) {
        final int[][] values = {
            {2, 4, 2, 4},
            {4, 2, 4, 2},
            {2, 4, 2, 4},
            {4, 2, 4, 2}
        };
        for (int row = 0; row < board.getSize(); row++) {
            for (int col = 0; col < board.getSize(); col++) {
                board.setTile(new Position(row, col), tileFactory.create(values[row][col]));
            }
        }
    }
}
