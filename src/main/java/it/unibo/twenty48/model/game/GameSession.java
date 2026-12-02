package it.unibo.twenty48.model.game;

import it.unibo.twenty48.common.config.GameConfig;
import it.unibo.twenty48.model.board.Board;
import it.unibo.twenty48.model.board.BoardImpl;
import it.unibo.twenty48.model.board.BoardSnapshot;
import it.unibo.twenty48.model.board.Position;
import it.unibo.twenty48.model.logic.GameRuleChecker;
import it.unibo.twenty48.model.logic.MergeStrategy;
import it.unibo.twenty48.model.logic.MoveEngine;
import it.unibo.twenty48.model.logic.MoveEngineImpl;
import it.unibo.twenty48.model.logic.StandardMergeStrategy;
import it.unibo.twenty48.model.mode.GameMode;
import it.unibo.twenty48.model.mode.GameModeFactory;
import it.unibo.twenty48.model.mode.GameModeType;
import it.unibo.twenty48.model.tile.StandardTileFactory;
import it.unibo.twenty48.model.tile.Tile;
import it.unibo.twenty48.model.tile.TileFactory;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;
import java.util.Optional;
import java.util.Random;

public final class GameSession {
    private final MoveEngine moveEngine;
    private final GameRuleChecker ruleChecker;
    private final Deque<BoardSnapshot> history = new ArrayDeque<>();
    private final Random random = new Random();
    private final GameMode gameMode;
    private Board board;
    private int score;
    private int highScore;
    private GameState state;
    private boolean endlessMode;
    private double remainingTimeSeconds;

    private GameSession(
        final Board board,
        final MoveEngine moveEngine,
        final GameRuleChecker ruleChecker,
        final int highScore,
        final GameMode gameMode
    ) {
        this.board = board;
        this.moveEngine = moveEngine;
        this.ruleChecker = ruleChecker;
        this.highScore = highScore;
        this.state = GameState.PLAYING;
        this.endlessMode = false;
        this.gameMode = gameMode;
        this.remainingTimeSeconds = gameMode.hasTimer() ? gameMode.getInitialTimeSeconds() : 0;
    }

    public static GameSession createDefault(final int boardSize, final int highScore) {
        return createDefault(boardSize, highScore, GameModeType.CLASSIC);
    }

    public static GameSession createDefault(final int boardSize, final int highScore, final GameModeType modeType) {
        final TileFactory tileFactory = new StandardTileFactory();
        final MergeStrategy mergeStrategy = new StandardMergeStrategy(tileFactory);
        final MoveEngine moveEngine = new MoveEngineImpl(mergeStrategy);
        final GameRuleChecker checker = new GameRuleChecker(GameConfig.DEFAULT_TARGET);
        final Board board = new BoardImpl(boardSize);
        final GameMode mode = GameModeFactory.create(modeType, tileFactory);
        final GameSession session = new GameSession(board, moveEngine, checker, highScore, mode);
        session.gameMode.getSpawnStrategy().spawn(board);
        session.gameMode.getSpawnStrategy().spawn(board);
        return session;
    }

    public void moveLeft() { applyMove(MoveDirection.LEFT); }
    public void moveRight() { applyMove(MoveDirection.RIGHT); }
    public void moveUp() { applyMove(MoveDirection.UP); }
    public void moveDown() { applyMove(MoveDirection.DOWN); }

    public void tick(final double deltaSeconds) {
        if (state != GameState.PLAYING || !gameMode.hasTimer()) {
            return;
        }
        remainingTimeSeconds = Math.max(0, remainingTimeSeconds - deltaSeconds);
        if (remainingTimeSeconds <= 0) {
            state = GameState.GAME_OVER;
        }
    }

    public void undo() {
        if (!history.isEmpty()) {
            final BoardSnapshot snapshot = history.pop();
            this.board = snapshot.board();
            this.score = snapshot.score();
            this.state = snapshot.state();
            this.endlessMode = snapshot.endlessMode();
        }
    }

    public boolean canUndo() { return !history.isEmpty(); }

    public void continueAfterWin() {
        if (state == GameState.WON) {
            endlessMode = true;
            state = GameState.PLAYING;
        }
    }

    public Board getBoard() { return board; }
    public int getScore() { return score; }
    public int getHighScore() { return Math.max(highScore, score); }
    public GameState getState() { return state; }
    public boolean isEndlessMode() { return endlessMode; }
    public GameMode getGameMode() { return gameMode; }
    public double getRemainingTimeSeconds() { return remainingTimeSeconds; }

    private void applyMove(final MoveDirection direction) {
        if (state == GameState.GAME_OVER || (state == GameState.WON && !endlessMode)) {
            return;
        }
        history.push(new BoardSnapshot(board.copy(), score, state, endlessMode));
        final MoveResult moveResult = moveEngine.applyMove(board, direction);
        if (!moveResult.changed()) {
            history.pop();
            return;
        }
        score += moveResult.scoreGained();
        highScore = Math.max(highScore, score);
        for (int i = 0; i < gameMode.getSpawnsPerMove(); i++) {
            if (!gameMode.getSpawnStrategy().spawn(board)) {
                break;
            }
        }
        updateStateAfterMove();
    }

    private void updateStateAfterMove() {
        if (!endlessMode && ruleChecker.hasWon(board)) {
            state = GameState.WON;
            return;
        }
        if (!ruleChecker.hasAvailableMoves(board)) {
            if (gameMode.shouldShuffleWhenNoMoves()) {
                shuffleBoard();
                state = GameState.PLAYING;
            } else if (gameMode.allowsGameOver()) {
                state = GameState.GAME_OVER;
            }
        }
    }

    private void shuffleBoard() {
        final List<Tile> tiles = new ArrayList<>();
        for (int row = 0; row < board.getSize(); row++) {
            for (int col = 0; col < board.getSize(); col++) {
                final Position position = new Position(row, col);
                final Optional<Tile> tile = board.getTile(position);
                tile.ifPresent(tiles::add);
                board.clearTile(position);
            }
        }
        Collections.shuffle(tiles, random);
        int index = 0;
        for (int row = 0; row < board.getSize(); row++) {
            for (int col = 0; col < board.getSize(); col++) {
                if (index < tiles.size()) {
                    board.setTile(new Position(row, col), tiles.get(index++));
                }
            }
        }
    }
}
