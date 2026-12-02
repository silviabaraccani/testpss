package it.unibo.twenty48.view.component;

import it.unibo.twenty48.controller.GameController;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;

public final class ControlPanel extends HBox {
    private final Button undoButton = new Button("Undo");

    public ControlPanel(final GameController controller) {
        setSpacing(8);
        setAlignment(Pos.CENTER);
        final Button restart = new Button("Restart");
        final Button menu = new Button("Menu");
        final Button up = new Button("↑");
        final Button down = new Button("↓");
        final Button left = new Button("←");
        final Button right = new Button("→");

        restart.setOnAction(event -> controller.restartGame());
        menu.setOnAction(event -> controller.backToMenu());
        undoButton.setOnAction(event -> controller.undo());
        up.setOnAction(event -> controller.moveUp());
        down.setOnAction(event -> controller.moveDown());
        left.setOnAction(event -> controller.moveLeft());
        right.setOnAction(event -> controller.moveRight());

        style(restart);
        style(menu);
        style(undoButton);
        style(up);
        style(down);
        style(left);
        style(right);

        getChildren().addAll(menu, restart, undoButton, left, up, down, right);
    }

    private void style(final Button button) {
        button.setStyle("-fx-background-color: #8f7a66; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 10;");
        button.setPrefWidth(78);
        button.setPrefHeight(40);
    }

    public void setUndoEnabled(final boolean enabled) {
        undoButton.setDisable(!enabled);
    }
}
