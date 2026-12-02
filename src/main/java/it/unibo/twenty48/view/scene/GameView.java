package it.unibo.twenty48.view.scene;

import it.unibo.twenty48.controller.GameController;
import it.unibo.twenty48.model.game.GameSession;
import it.unibo.twenty48.model.game.GameState;
import it.unibo.twenty48.view.component.BoardView;
import it.unibo.twenty48.view.component.GameOverOverlay;
import it.unibo.twenty48.view.component.ScorePanel;
import javafx.animation.AnimationTimer;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;

public final class GameView {
    private final GameController controller;
    private final StackPane root;
    private final BorderPane content;
    private final BoardView boardView = new BoardView();
    private final ScorePanel scorePanel = new ScorePanel();
    private final Text infoText = new Text();
    private final Text timerText = new Text();

    private GameSession session;
    private AnimationTimer timer;
    private long lastFrameNanos;
    private GameState overlayState;

    public GameView(final GameController controller, final double width, final double height) {
        this.controller = controller;
        final Text title = new Text("2048");
        title.setFont(Font.font("Arial", FontWeight.EXTRA_BOLD, 46));
        infoText.setWrappingWidth(560);

        final VBox topBox = new VBox(10, title, scorePanel, infoText, timerText);
        topBox.setPadding(new Insets(24));
        topBox.setAlignment(Pos.CENTER);

        content = new BorderPane();
        content.setTop(topBox);
        BorderPane.setAlignment(boardView, Pos.CENTER);
        content.setCenter(boardView);
        content.setStyle("-fx-background-color: #faf8ef;");

        root = new StackPane(content);
        root.setPrefSize(width, height);
        root.setAlignment(Pos.CENTER);
    }

    public Parent getRoot() {
        return root;
    }

    public void bindSession(final GameSession session) {
        this.session = session;
        this.overlayState = null;
        startTimerLoop();
    }

    public void requestFocus() {
        root.requestFocus();
    }

    public void installShortcuts() {
        final Scene scene = root.getScene();
        if (scene == null) {
            return;
        }
        scene.setOnKeyPressed(event -> {
            final KeyCode code = event.getCode();
            if (code == KeyCode.LEFT || code == KeyCode.A) {
                controller.moveLeft();
            } else if (code == KeyCode.RIGHT || code == KeyCode.D) {
                controller.moveRight();
            } else if (code == KeyCode.UP || code == KeyCode.W) {
                controller.moveUp();
            } else if (code == KeyCode.DOWN || code == KeyCode.S) {
                controller.moveDown();
            } else if (code == KeyCode.U) {
                controller.undo();
            } else if (code == KeyCode.R) {
                controller.restartGame();
            } else if (code == KeyCode.ESCAPE) {
                controller.backToMenu();
            }
        });
    }

    public void refresh() {
        if (session == null) {
            return;
        }
        boardView.render(session.getBoard());
        scorePanel.update(session.getScore(), session.getHighScore());
        infoText.setText(
            "Board: " + session.getBoard().getSize() + "x" + session.getBoard().getSize()
                + "    Mode: " + session.getGameMode().getDisplayName()
                + "    Controls: arrows/WASD, U undo, R restart, ESC menu"
        );
        refreshTimerOnly();
        updateOverlay();
    }

    public void refreshTimerOnly() {
        if (session == null) {
            return;
        }
        timerText.setText(session.getGameMode().hasTimer()
            ? "Time left: " + formatSeconds((int) Math.ceil(session.getRemainingTimeSeconds()))
            : "");
        updateOverlay();
    }

    private void updateOverlay() {
        final GameState state = session.getState();
        if (state == GameState.PLAYING) {
            root.getChildren().setAll(content);
            overlayState = GameState.PLAYING;
            return;
        }
        if (overlayState == state && root.getChildren().size() > 1) {
            return;
        }
        root.getChildren().setAll(content);
        if (state == GameState.WON) {
            root.getChildren().add(new GameOverOverlay(
                "You Win!",
                "You reached 2048. Continue or start a new match.",
                true,
                controller
            ));
        } else if (state == GameState.GAME_OVER) {
            final String message = session.getGameMode().hasTimer() && session.getRemainingTimeSeconds() <= 0
                ? "Time is over. Final score: " + session.getScore()
                : "No moves left. Final score: " + session.getScore();
            root.getChildren().add(new GameOverOverlay("Game Over", message, false, controller));
        }
        overlayState = state;
    }

    private void startTimerLoop() {
        if (timer == null) {
            timer = new AnimationTimer() {
                @Override
                public void handle(final long now) {
                    if (session == null) {
                        return;
                    }
                    if (lastFrameNanos == 0) {
                        lastFrameNanos = now;
                        return;
                    }
                    final double deltaSeconds = (now - lastFrameNanos) / 1_000_000_000.0;
                    lastFrameNanos = now;
                    if (session.getState() == GameState.PLAYING && session.getGameMode().hasTimer()) {
                        controller.tick(deltaSeconds);
                    }
                }
            };
        }
        lastFrameNanos = 0;
        timer.start();
    }

    private String formatSeconds(final int totalSeconds) {
        final int minutes = Math.max(0, totalSeconds) / 60;
        final int seconds = Math.max(0, totalSeconds) % 60;
        return String.format("%02d:%02d", minutes, seconds);
    }
}
