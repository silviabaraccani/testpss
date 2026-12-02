package it.unibo.twenty48.model.logic;

import it.unibo.twenty48.model.board.Board;
import it.unibo.twenty48.model.board.Position;
import it.unibo.twenty48.model.game.MoveDirection;
import it.unibo.twenty48.model.game.MoveResult;
import it.unibo.twenty48.model.tile.Tile;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public final class MoveEngineImpl implements MoveEngine {
    private final MergeStrategy mergeStrategy;

    public MoveEngineImpl(final MergeStrategy mergeStrategy) {
        this.mergeStrategy = mergeStrategy;
    }

    @Override
    public MoveResult applyMove(final Board board, final MoveDirection direction) {
        final int size = board.getSize();
        boolean changed = false;
        int scoreGained = 0;

        for (int index = 0; index < size; index++) {
            final List<Tile> originalLine = extractFullLine(board, direction, index);
            final MergeLineResult result = mergeLine(originalLine, size);

            if (!sameLine(originalLine, result.line())) {
                changed = true;
            }

            scoreGained += result.scoreGained();
            writeLine(board, direction, index, result.line());
        }

        return changed ? new MoveResult(true, scoreGained, false) : MoveResult.NO_CHANGE;
    }

    /**
     * Estrae l'intera linea, preservando anche le celle vuote.
     */
    private List<Tile> extractFullLine(final Board board, final MoveDirection direction, final int index) {
        final List<Tile> line = new ArrayList<>();
        for (int offset = 0; offset < board.getSize(); offset++) {
            final Position position = toPosition(direction, index, offset, board.getSize());
            final Optional<Tile> tile = board.getTile(position);
            line.add(tile.orElse(null));
        }
        return line;
    }

    /**
     * Compatta verso la direzione della mossa, fonde le tile compatibili una sola volta,
     * poi riempie con null fino alla dimensione richiesta.
     */
    private MergeLineResult mergeLine(final List<Tile> originalLine, final int size) {
        final List<Tile> compacted = new ArrayList<>();
        for (final Tile tile : originalLine) {
            if (tile != null) {
                compacted.add(tile);
            }
        }

        final List<Tile> merged = new ArrayList<>();
        int scoreGained = 0;
        int i = 0;

        while (i < compacted.size()) {
            final Tile current = compacted.get(i);

            if (i + 1 < compacted.size() && mergeStrategy.canMerge(current, compacted.get(i + 1))) {
                final Tile mergedTile = mergeStrategy.merge(current, compacted.get(i + 1));
                merged.add(mergedTile);
                scoreGained += mergedTile.value();
                i += 2;
            } else {
                merged.add(current);
                i++;
            }
        }

        while (merged.size() < size) {
            merged.add(null);
        }

        return new MergeLineResult(merged, scoreGained);
    }

    private void writeLine(final Board board, final MoveDirection direction, final int index, final List<Tile> line) {
        for (int offset = 0; offset < board.getSize(); offset++) {
            final Position position = toPosition(direction, index, offset, board.getSize());
            final Tile tile = line.get(offset);

            if (tile == null) {
                board.clearTile(position);
            } else {
                board.setTile(position, tile);
            }
        }
    }

    private Position toPosition(final MoveDirection direction, final int index, final int offset, final int size) {
        return switch (direction) {
            case LEFT -> new Position(index, offset);
            case RIGHT -> new Position(index, size - 1 - offset);
            case UP -> new Position(offset, index);
            case DOWN -> new Position(size - 1 - offset, index);
        };
    }

    /**
     * Confronta due linee mantenendo anche i null, così rileva correttamente
     * gli spostamenti senza merge.
     */
    private boolean sameLine(final List<Tile> first, final List<Tile> second) {
        if (first.size() != second.size()) {
            return false;
        }

        for (int i = 0; i < first.size(); i++) {
            final Tile left = first.get(i);
            final Tile right = second.get(i);

            if (left == null && right == null) {
                continue;
            }
            if (left == null || right == null) {
                return false;
            }
            if (left.value() != right.value()) {
                return false;
            }
        }

        return true;
    }

    private record MergeLineResult(List<Tile> line, int scoreGained) {
    }
}