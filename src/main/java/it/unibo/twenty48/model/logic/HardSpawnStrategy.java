package it.unibo.twenty48.model.logic;

import it.unibo.twenty48.model.board.Board;
import it.unibo.twenty48.model.board.Position;
import it.unibo.twenty48.model.tile.TileFactory;

import java.util.List;
import java.util.Random;
import java.util.random.RandomGenerator;

public final class HardSpawnStrategy implements SpawnStrategy {
    private static final double FOUR_PROBABILITY = 0.75;

    private final RandomGenerator random;
    private final TileFactory tileFactory;

    public HardSpawnStrategy(final TileFactory tileFactory) {
        this(new Random(), tileFactory);
    }

    public HardSpawnStrategy(final RandomGenerator random, final TileFactory tileFactory) {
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
        final int value = random.nextDouble() < FOUR_PROBABILITY ? 4 : 2;
        board.setTile(chosen, tileFactory.create(value));
        return true;
    }
}
