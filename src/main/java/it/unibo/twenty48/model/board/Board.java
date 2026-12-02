package it.unibo.twenty48.model.board;

import it.unibo.twenty48.model.tile.Tile;

import java.util.List;
import java.util.Optional;

public interface Board {
    int getSize();
    Optional<Tile> getTile(Position position);
    void setTile(Position position, Tile tile);
    void clearTile(Position position);
    boolean isEmpty(Position position);
    List<Position> getEmptyPositions();
    Board copy();
}
