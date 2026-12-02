package it.unibo.twenty48.model.logic;

import it.unibo.twenty48.model.tile.Tile;

public interface MergeStrategy {
    boolean canMerge(Tile first, Tile second);
    Tile merge(Tile first, Tile second);
}
