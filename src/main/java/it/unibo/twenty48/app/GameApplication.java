package it.unibo.twenty48.app;

import it.unibo.twenty48.controller.GameController;
import it.unibo.twenty48.controller.GameControllerImpl;
import it.unibo.twenty48.view.scene.GameView;
import it.unibo.twenty48.view.scene.MenuView;
import it.unibo.twenty48.view.scene.StatisticsView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public final class GameApplication extends Application {
    private static final double WIDTH = 720;
    private static final double HEIGHT = 860;

    @Override
    public void start(final Stage stage) {
        final GameController controller = new GameControllerImpl();
        final MenuView menuView = new MenuView(controller, WIDTH, HEIGHT);
        final GameView gameView = new GameView(controller, WIDTH, HEIGHT);
        final StatisticsView statisticsView = new StatisticsView(controller, WIDTH, HEIGHT);

        controller.attachViews(stage, menuView, gameView, statisticsView);

        stage.setTitle("Twenty48");
        stage.setResizable(false);
        stage.setScene(new Scene(new StackPane(), WIDTH, HEIGHT));
        controller.showMenu();
        stage.show();
    }
}
