package it.unibo.twenty48.model.logic;

import it.unibo.twenty48.model.board.Board;
import it.unibo.twenty48.model.game.MoveDirection;
import it.unibo.twenty48.model.game.MoveResult;

public interface MoveEngine {
    MoveResult applyMove(Board board, MoveDirection direction);
}
