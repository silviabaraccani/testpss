package it.unibo.twenty48.view.component;

import it.unibo.twenty48.controller.GameController;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;

public final class GameOverOverlay extends VBox {
    public GameOverOverlay(final String title, final String subtitle, final boolean showContinue, final GameController controller) {
        final Text titleText = new Text(title);
        titleText.setFill(Color.WHITE);
        titleText.setFont(Font.font("Arial", FontWeight.EXTRA_BOLD, 42));
        final Text subtitleText = new Text(subtitle);
        subtitleText.setFill(Color.WHITE);
        final Button restart = new Button("Restart");
        restart.setOnAction(event -> controller.restartGame());
        final Button menu = new Button("Menu");
        menu.setOnAction(event -> controller.backToMenu());
        style(restart);
        style(menu);
        setAlignment(Pos.CENTER);
        setSpacing(14);
        setMaxSize(420, 260);
        setStyle("-fx-background-color: rgba(119,110,101,0.92); -fx-background-radius: 18; -fx-padding: 28;");
        getChildren().addAll(titleText, subtitleText);
        if (showContinue) {
            final Button continueButton = new Button("Continue");
            style(continueButton);
            continueButton.setOnAction(event -> controller.continueEndless());
            getChildren().add(continueButton);
        }
        getChildren().addAll(restart, menu);
    }

    private void style(final Button button) {
        button.setStyle("-fx-background-color: #f2b179; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 10;");
        button.setPrefWidth(160);
        button.setPrefHeight(42);
    }
}
