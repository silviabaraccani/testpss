package it.unibo.twenty48.model.board;

import it.unibo.twenty48.model.tile.Tile;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public final class BoardImpl implements Board {
    private final Tile[][] grid;

    public BoardImpl(final int size) {
        if (size < 2) {
            throw new IllegalArgumentException("Board size must be at least 2");
        }
        this.grid = new Tile[size][size];
    }

    private BoardImpl(final Tile[][] source) {
        this.grid = new Tile[source.length][source.length];
        for (int row = 0; row < source.length; row++) {
            System.arraycopy(source[row], 0, this.grid[row], 0, source.length);
        }
    }

    @Override
    public int getSize() {
        return grid.length;
    }

    @Override
    public Optional<Tile> getTile(final Position position) {
        return Optional.ofNullable(grid[position.row()][position.column()]);
    }

    @Override
    public void setTile(final Position position, final Tile tile) {
        grid[position.row()][position.column()] = tile;
    }

    @Override
    public void clearTile(final Position position) {
        grid[position.row()][position.column()] = null;
    }

    @Override
    public boolean isEmpty(final Position position) {
        return getTile(position).isEmpty();
    }

    @Override
    public List<Position> getEmptyPositions() {
        final List<Position> result = new ArrayList<>();
        for (int row = 0; row < getSize(); row++) {
            for (int column = 0; column < getSize(); column++) {
                if (grid[row][column] == null) {
                    result.add(new Position(row, column));
                }
            }
        }
        return result;
    }

    @Override
    public Board copy() {
        return new BoardImpl(grid);
    }
}
