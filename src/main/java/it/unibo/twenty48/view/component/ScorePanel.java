package it.unibo.twenty48.view.component;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public final class ScorePanel extends HBox {
    private final Label scoreValue = new Label("0");
    private final Label highScoreValue = new Label("0");

    public ScorePanel() {
        setSpacing(12);
        setAlignment(Pos.CENTER_RIGHT);
        getChildren().addAll(createCard("Score", scoreValue), createCard("Best", highScoreValue));
    }

    private VBox createCard(final String title, final Label value) {
        final Label titleLabel = new Label(title);
        titleLabel.setStyle("-fx-text-fill: #eee4da;");
        value.setFont(Font.font("Arial", FontWeight.EXTRA_BOLD, 20));
        value.setStyle("-fx-text-fill: white;");
        final VBox card = new VBox(4, titleLabel, value);
        card.setAlignment(Pos.CENTER);
        card.setPrefWidth(110);
        card.setStyle("-fx-background-color: #bbada0; -fx-background-radius: 12; -fx-padding: 12;");
        return card;
    }

    public void update(final int score, final int highScore) {
        scoreValue.setText(Integer.toString(score));
        highScoreValue.setText(Integer.toString(highScore));
    }
}
