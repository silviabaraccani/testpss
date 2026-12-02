package it.unibo.twenty48.view.scene;

import it.unibo.twenty48.controller.GameController;
import it.unibo.twenty48.model.mode.GameModeType;
import it.unibo.twenty48.model.persistence.SaveData;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;

public final class StatisticsView {
    private final VBox root;
    private final GridPane table = new GridPane();

    public StatisticsView(final GameController controller, final double width, final double height) {
        final Text title = new Text("Statistics");
        title.setFont(Font.font("Arial", FontWeight.EXTRA_BOLD, 44));

        final Button backButton = new Button("Back to Menu");
        backButton.setOnAction(event -> controller.showMenu());
        backButton.setStyle("-fx-background-color: #8f7a66; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 10;");
        backButton.setPrefWidth(220);
        backButton.setPrefHeight(44);

        table.setHgap(18);
        table.setVgap(12);
        table.setAlignment(Pos.CENTER);

        root = new VBox(20, title, table, backButton);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(24));
        root.setPrefSize(width, height);
        root.setStyle("-fx-background-color: linear-gradient(#faf8ef, #eee4da);");
        root.setFocusTraversable(true);
    }

    public void refresh(final SaveData saveData) {
        table.getChildren().clear();

        addHeader(0, 0, "Grid");
        addHeader(1, 0, "Classic");
        addHeader(2, 0, "Hard");
        addHeader(3, 0, "Time Attack");

        addRow(saveData, 1, 4);
        addRow(saveData, 2, 5);
    }

    public Parent getRoot() {
        return root;
    }

    public void requestFocus() {
        root.requestFocus();
    }

    private void addRow(final SaveData saveData, final int row, final int boardSize) {
        addCell(0, row, boardSize + "x" + boardSize);
        addCell(1, row, Integer.toString(saveData.bestScoreFor(boardSize, GameModeType.CLASSIC)));
        addCell(2, row, Integer.toString(saveData.bestScoreFor(boardSize, GameModeType.HARD)));
        addCell(3, row, Integer.toString(saveData.bestScoreFor(boardSize, GameModeType.TIME_ATTACK)));
    }

    private void addHeader(final int col, final int row, final String value) {
        final Text text = new Text(value);
        text.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        table.add(text, col, row);
    }

    private void addCell(final int col, final int row, final String value) {
        final Text text = new Text(value);
        text.setFont(Font.font("Arial", 16));
        table.add(text, col, row);
    }
}
