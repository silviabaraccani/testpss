package it.unibo.twenty48.model.tile;

public final class StandardTileFactory implements TileFactory {
    @Override
    public Tile create(final int value) {
        return new Tile(value);
    }
}
