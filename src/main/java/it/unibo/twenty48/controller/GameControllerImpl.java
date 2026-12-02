package it.unibo.twenty48.controller;

import it.unibo.twenty48.model.game.GameSession;
import it.unibo.twenty48.model.game.GameState;
import it.unibo.twenty48.model.mode.GameModeType;
import it.unibo.twenty48.model.persistence.FileSaveManager;
import it.unibo.twenty48.model.persistence.SaveData;
import it.unibo.twenty48.model.persistence.SaveManager;
import it.unibo.twenty48.view.scene.GameView;
import it.unibo.twenty48.view.scene.MenuView;
import it.unibo.twenty48.view.scene.StatisticsView;
import javafx.stage.Stage;

public final class GameControllerImpl implements GameController {
    private final SaveManager saveManager = new FileSaveManager();

    private Stage stage;
    private MenuView menuView;
    private GameView gameView;
    private StatisticsView statisticsView;
    private GameSession session;

    @Override
    public void attachViews(
        final Stage stage,
        final MenuView menuView,
        final GameView gameView,
        final StatisticsView statisticsView
    ) {
        this.stage = stage;
        this.menuView = menuView;
        this.gameView = gameView;
        this.statisticsView = statisticsView;
    }

    @Override
    public void showMenu() {
        final SaveData data = saveManager.load();
        menuView.updatePreviewBestScore(data);
        stage.getScene().setRoot(menuView.getRoot());
        menuView.requestFocus();
    }

    @Override
    public void showStatistics() {
        statisticsView.refresh(saveManager.load());
        stage.getScene().setRoot(statisticsView.getRoot());
        statisticsView.requestFocus();
    }

    @Override
    public void startNewGame(final int boardSize, final GameModeType modeType) {
        final SaveData data = saveManager.load();
        this.session = GameSession.createDefault(boardSize, data.bestScoreFor(boardSize, modeType), modeType);

        gameView.bindSession(session);
        stage.getScene().setRoot(gameView.getRoot());
        gameView.installShortcuts();
        gameView.refresh();
        gameView.requestFocus();
    }

    @Override
    public void restartGame() {
        if (session != null) {
            startNewGame(session.getBoard().getSize(), session.getGameMode().getType());
        }
    }

    @Override
    public void moveLeft() {
        performMove(session::moveLeft);
    }

    @Override
    public void moveRight() {
        performMove(session::moveRight);
    }

    @Override
    public void moveUp() {
        performMove(session::moveUp);
    }

    @Override
    public void moveDown() {
        performMove(session::moveDown);
    }

    @Override
    public void undo() {
        if (session != null) {
            session.undo();
            gameView.refresh();
            gameView.requestFocus();
        }
    }

    @Override
    public void continueEndless() {
        if (session != null) {
            session.continueAfterWin();
            gameView.refresh();
            gameView.requestFocus();
        }
    }

    @Override
    public void backToMenu() {
        persistRecord();
        showMenu();
    }

    @Override
    public void tick(final double deltaSeconds) {
        if (session == null) {
            return;
        }
        final GameState previousState = session.getState();
        session.tick(deltaSeconds);
        if (session.getState() != previousState) {
            persistRecord();
            gameView.refresh();
        } else {
            gameView.refreshTimerOnly();
        }
    }

    @Override
    public GameSession getSession() {
        return session;
    }

    private void performMove(final Runnable move) {
        if (session == null) {
            return;
        }
        move.run();
        persistRecord();
        gameView.refresh();
        gameView.requestFocus();
    }

    private void persistRecord() {
        if (session != null) {
            saveManager.saveBestScore(
                session.getBoard().getSize(),
                session.getGameMode().getType(),
                session.getHighScore()
            );
        }
    }
}
