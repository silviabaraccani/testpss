package it.unibo.twenty48.model.logic;

import it.unibo.twenty48.model.tile.Tile;
import it.unibo.twenty48.model.tile.TileFactory;

public final class StandardMergeStrategy implements MergeStrategy {
    private final TileFactory tileFactory;

    public StandardMergeStrategy(final TileFactory tileFactory) {
        this.tileFactory = tileFactory;
    }

    @Override
    public boolean canMerge(final Tile first, final Tile second) {
        return first.value() == second.value();
    }

    @Override
    public Tile merge(final Tile first, final Tile second) {
        if (!canMerge(first, second)) {
            throw new IllegalArgumentException("Tiles cannot be merged");
        }
        return tileFactory.create(first.value() * 2);
    }
}
