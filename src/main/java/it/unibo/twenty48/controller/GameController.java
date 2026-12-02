package it.unibo.twenty48.controller;

import it.unibo.twenty48.model.game.GameSession;
import it.unibo.twenty48.model.mode.GameModeType;
import it.unibo.twenty48.view.scene.GameView;
import it.unibo.twenty48.view.scene.MenuView;
import it.unibo.twenty48.view.scene.StatisticsView;
import javafx.stage.Stage;

public interface GameController {
    void attachViews(Stage stage, MenuView menuView, GameView gameView, StatisticsView statisticsView);
    void showMenu();
    void showStatistics();
    void startNewGame(int boardSize, GameModeType modeType);
    void restartGame();
    void moveLeft();
    void moveRight();
    void moveUp();
    void moveDown();
    void undo();
    void continueEndless();
    void backToMenu();
    void tick(double deltaSeconds);
    GameSession getSession();
}
