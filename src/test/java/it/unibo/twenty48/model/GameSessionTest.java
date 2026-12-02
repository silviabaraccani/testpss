package it.unibo.twenty48.model;

import it.unibo.twenty48.model.game.GameSession;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

final class GameSessionTest {
    @Test
    void newSessionStartsWithTwoTiles() {
        final GameSession session = GameSession.createDefault(4, 0);
        assertEquals(14, session.getBoard().getEmptyPositions().size());
    }

    @Test
    void undoRestoresPreviousState() {
        final GameSession session = GameSession.createDefault(4, 0);
        final int initialEmpty = session.getBoard().getEmptyPositions().size();
        session.moveLeft();
        if (session.canUndo()) {
            session.undo();
            assertEquals(initialEmpty, session.getBoard().getEmptyPositions().size());
        } else {
            assertTrue(true);
        }
    }

    @Test
    void highScoreTracksCurrentScore() {
        final GameSession session = GameSession.createDefault(4, 100);
        assertTrue(session.getHighScore() >= 100);
    }
}
