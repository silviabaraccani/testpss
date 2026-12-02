package it.unibo.twenty48.view.scene;

import it.unibo.twenty48.controller.GameController;
import it.unibo.twenty48.model.mode.GameModeType;
import it.unibo.twenty48.model.persistence.SaveData;
import javafx.collections.FXCollections;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;

import java.util.List;

public final class MenuView {
    private final VBox root;
    private final ComboBox<Integer> boardSizeSelector = new ComboBox<>(FXCollections.observableArrayList(4, 5));
    private final ComboBox<GameModeType> modeSelector =
        new ComboBox<>(FXCollections.observableArrayList(List.of(
            GameModeType.CLASSIC,
            GameModeType.HARD,
            GameModeType.TIME_ATTACK
        )));
    private final Text previewBestScore = new Text("Best score: 0");
    private SaveData currentSaveData;

    public MenuView(final GameController controller, final double width, final double height) {
        final Text title = new Text("Twenty48");
        title.setFont(Font.font("Arial", FontWeight.EXTRA_BOLD, 60));
        final Text subtitle = new Text("Puzzle game in JavaFX");
        final Text boardLabel = new Text("Board size");
        final Text modeLabel = new Text("Mode");

        boardSizeSelector.setValue(4);
        boardSizeSelector.setPrefWidth(220);
        modeSelector.setValue(GameModeType.CLASSIC);
        modeSelector.setPrefWidth(220);

        final Button startButton = createButton("Start Game");
        final Button statisticsButton = createButton("Statistics");
        final Button exitButton = createButton("Exit");
        final Text howToPlay = new Text("Use arrow keys or WASD to slide the tiles.");

        startButton.setOnAction(event ->
            controller.startNewGame(boardSizeSelector.getValue(), modeSelector.getValue())
        );
        statisticsButton.setOnAction(event -> controller.showStatistics());
        exitButton.setOnAction(event -> System.exit(0));

        boardSizeSelector.setOnAction(event -> updatePreviewLabel());
        modeSelector.setOnAction(event -> updatePreviewLabel());

        root = new VBox(
            14,
            title,
            subtitle,
            boardLabel,
            boardSizeSelector,
            modeLabel,
            modeSelector,
            previewBestScore,
            startButton,
            statisticsButton,
            exitButton,
            howToPlay
        );
        root.setAlignment(Pos.CENTER);
        root.setPrefSize(width, height);
        root.setStyle("-fx-background-color: linear-gradient(#faf8ef, #eee4da); -fx-padding: 24;");
        root.setFocusTraversable(true);
    }

    public Parent getRoot() {
        return root;
    }

    public void requestFocus() {
        root.requestFocus();
    }

    public void updatePreviewBestScore(final SaveData saveData) {
        this.currentSaveData = saveData;
        updatePreviewLabel();
    }

    private void updatePreviewLabel() {
        if (currentSaveData == null) {
            previewBestScore.setText("Best score: 0");
            return;
        }
        final int size = boardSizeSelector.getValue();
        final GameModeType mode = modeSelector.getValue();
        final int best = currentSaveData.bestScoreFor(size, mode);
        previewBestScore.setText(
            "Best " + size + "x" + size + " " + readableMode(mode) + ": " + best
        );
    }

    private String readableMode(final GameModeType type) {
        return switch (type) {
            case CLASSIC -> "Classic";
            case HARD -> "Hard";
            case TIME_ATTACK -> "Time Attack";
            case ZEN -> "Zen";
        };
    }

    private Button createButton(final String text) {
        final Button button = new Button(text);
        button.setPrefWidth(220);
        button.setPrefHeight(44);
        button.setStyle("-fx-background-color: #8f7a66; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 10;");
        return button;
    }
}
