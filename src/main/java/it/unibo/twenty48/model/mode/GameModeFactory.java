package it.unibo.twenty48.model.mode;

import it.unibo.twenty48.model.logic.HardSpawnStrategy;
import it.unibo.twenty48.model.logic.StandardSpawnStrategy;
import it.unibo.twenty48.model.tile.TileFactory;

public final class GameModeFactory {
    private GameModeFactory() { }

    public static GameMode create(final GameModeType type, final TileFactory tileFactory) {
        return switch (type) {
            case CLASSIC -> new ClassicMode(new StandardSpawnStrategy(tileFactory));
            case HARD -> new HardMode(new HardSpawnStrategy(tileFactory));
            case TIME_ATTACK -> new TimeAttackMode(new StandardSpawnStrategy(tileFactory));
            case ZEN -> new ZenMode(new StandardSpawnStrategy(tileFactory));
        };
    }
}
