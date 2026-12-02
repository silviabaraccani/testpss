package it.unibo.twenty48.model;

import it.unibo.twenty48.model.board.Board;
import it.unibo.twenty48.model.board.BoardImpl;
import it.unibo.twenty48.model.board.Position;
import it.unibo.twenty48.model.game.MoveDirection;
import it.unibo.twenty48.model.logic.MoveEngine;
import it.unibo.twenty48.model.logic.MoveEngineImpl;
import it.unibo.twenty48.model.logic.StandardMergeStrategy;
import it.unibo.twenty48.model.tile.StandardTileFactory;
import it.unibo.twenty48.model.tile.TileFactory;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

final class MoveEngineTest {
    private final TileFactory tileFactory = new StandardTileFactory();
    private final MoveEngine engine = new MoveEngineImpl(new StandardMergeStrategy(tileFactory));

    @Test
    void mergeLeftSimpleCase() {
        final Board board = new BoardImpl(4);
        board.setTile(new Position(0, 0), tileFactory.create(2));
        board.setTile(new Position(0, 2), tileFactory.create(2));

        final var result = engine.applyMove(board, MoveDirection.LEFT);

        assertTrue(result.changed());
        assertEquals(4, board.getTile(new Position(0, 0)).orElseThrow().value());
        assertTrue(board.getTile(new Position(0, 1)).isEmpty());
    }

    @Test
    void tripleDoesNotDoubleMerge() {
        final Board board = new BoardImpl(4);
        board.setTile(new Position(0, 0), tileFactory.create(2));
        board.setTile(new Position(0, 1), tileFactory.create(2));
        board.setTile(new Position(0, 2), tileFactory.create(2));

        engine.applyMove(board, MoveDirection.LEFT);

        assertEquals(4, board.getTile(new Position(0, 0)).orElseThrow().value());
        assertEquals(2, board.getTile(new Position(0, 1)).orElseThrow().value());
    }

    @Test
    void rightMoveCompactsTowardRight() {
        final Board board = new BoardImpl(4);
        board.setTile(new Position(2, 0), tileFactory.create(4));
        board.setTile(new Position(2, 1), tileFactory.create(4));

        engine.applyMove(board, MoveDirection.RIGHT);

        assertEquals(8, board.getTile(new Position(2, 3)).orElseThrow().value());
    }
}
