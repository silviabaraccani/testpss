package it.unibo.twenty48.model.tile;

public record Tile(int value) {
    public Tile {
        if (value <= 0) {
            throw new IllegalArgumentException("Tile value must be positive");
        }
    }
}
