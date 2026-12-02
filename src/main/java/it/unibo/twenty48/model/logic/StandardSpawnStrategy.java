package it.unibo.twenty48.model.logic;

import it.unibo.twenty48.common.config.GameConfig;
import it.unibo.twenty48.model.board.Board;
import it.unibo.twenty48.model.board.Position;
import it.unibo.twenty48.model.tile.TileFactory;

import java.util.List;
import java.util.Random;
import java.util.random.RandomGenerator;

public final class StandardSpawnStrategy implements SpawnStrategy {
    private final RandomGenerator random;
    private final TileFactory tileFactory;

    public StandardSpawnStrategy(final TileFactory tileFactory) {
        this(new Random(), tileFactory);
    }

    public StandardSpawnStrategy(final RandomGenerator random, final TileFactory tileFactory) {
        this.random = random;
        this.tileFactory = tileFactory;
    }

    @Override
    public boolean spawn(final Board board) {
        final List<Position> emptyPositions = board.getEmptyPositions();
        if (emptyPositions.isEmpty()) {
            return false;
        }
        final Position chosen = emptyPositions.get(random.nextInt(emptyPositions.size()));
        final int value = random.nextDouble() < GameConfig.TILE_SPAWN_TWO_PROBABILITY ? 2 : 4;
        board.setTile(chosen, tileFactory.create(value));
        return true;
    }
}
