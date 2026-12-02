package it.unibo.twenty48.view.component;

import it.unibo.twenty48.model.board.Board;
import it.unibo.twenty48.model.board.Position;
import javafx.animation.FadeTransition;
import javafx.animation.ParallelTransition;
import javafx.animation.ScaleTransition;
import javafx.animation.TranslateTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.util.Duration;

public final class BoardView extends StackPane {
    private static final double CELL_SIZE = 120;
    private static final double GAP = 12;
    private int[][] previousValues;

    public BoardView() {
        setPadding(new Insets(16));
        setStyle("-fx-background-color: #bbada0; -fx-background-radius: 16;");
    }

    public void render(final Board board) {
        final GridPane grid = new GridPane();
        grid.setHgap(GAP);
        grid.setVgap(GAP);
        grid.setAlignment(Pos.CENTER);
        final int size = board.getSize();
        final int[][] currentValues = new int[size][size];
        final boolean[][] usedPrevious = previousValues == null ? null : new boolean[previousValues.length][previousValues.length];

        for (int row = 0; row < size; row++) {
            for (int column = 0; column < size; column++) {
                final StackPane cell = new StackPane();
                final Rectangle background = new Rectangle(CELL_SIZE, CELL_SIZE);
                background.setArcWidth(18);
                background.setArcHeight(18);
                background.setFill(Color.web("#cdc1b4"));
                cell.getChildren().add(background);

                final var maybeTile = board.getTile(new Position(row, column));
                if (maybeTile.isPresent()) {
                    final int value = maybeTile.get().value();
                    currentValues[row][column] = value;
                    final StackPane tileNode = createTileNode(value);
                    cell.getChildren().add(tileNode);
                    animateTile(tileNode, row, column, value, usedPrevious);
                }
                grid.add(cell, column, row);
            }
        }
        getChildren().setAll(grid);
        previousValues = currentValues;
    }

    private StackPane createTileNode(final int value) {
        final StackPane tileNode = new StackPane();
        final Rectangle background = new Rectangle(CELL_SIZE, CELL_SIZE);
        background.setArcWidth(18);
        background.setArcHeight(18);
        background.setFill(colorFor(value));
        final Text text = new Text(Integer.toString(value));
        text.setFont(Font.font("Arial", FontWeight.EXTRA_BOLD, value >= 1024 ? 28 : 34));
        text.setFill(value <= 4 ? Color.web("#776e65") : Color.WHITE);
        tileNode.getChildren().addAll(background, text);
        return tileNode;
    }

    private void animateTile(final StackPane node, final int row, final int column, final int value, final boolean[][] usedPrevious) {
        if (previousValues == null || previousValues.length == 0) {
            playPopAnimation(node);
            return;
        }
        int sourceRow = -1;
        int sourceCol = -1;
        outer:
        for (int r = 0; r < previousValues.length; r++) {
            for (int c = 0; c < previousValues[r].length; c++) {
                if (!usedPrevious[r][c] && previousValues[r][c] == value) {
                    sourceRow = r;
                    sourceCol = c;
                    usedPrevious[r][c] = true;
                    break outer;
                }
            }
        }
        if (sourceRow >= 0 && sourceCol >= 0) {
            final double dx = (sourceCol - column) * (CELL_SIZE + GAP);
            final double dy = (sourceRow - row) * (CELL_SIZE + GAP);
            final TranslateTransition translate = new TranslateTransition(Duration.millis(120), node);
            translate.setFromX(dx);
            translate.setFromY(dy);
            translate.setToX(0);
            translate.setToY(0);
            translate.play();
        } else {
            playPopAnimation(node);
        }
    }

    private void playPopAnimation(final StackPane node) {
        final ScaleTransition scale = new ScaleTransition(Duration.millis(110), node);
        scale.setFromX(0.84);
        scale.setFromY(0.84);
        scale.setToX(1);
        scale.setToY(1);

        final FadeTransition fade = new FadeTransition(Duration.millis(110), node);
        fade.setFromValue(0.55);
        fade.setToValue(1.0);

        new ParallelTransition(scale, fade).play();
    }

    private Color colorFor(final int value) {
        return switch (value) {
            case 2 -> Color.web("#eee4da");
            case 4 -> Color.web("#ede0c8");
            case 8 -> Color.web("#f2b179");
            case 16 -> Color.web("#f59563");
            case 32 -> Color.web("#f67c5f");
            case 64 -> Color.web("#f65e3b");
            case 128 -> Color.web("#edcf72");
            case 256 -> Color.web("#edcc61");
            case 512 -> Color.web("#edc850");
            case 1024 -> Color.web("#edc53f");
            case 2048 -> Color.web("#edc22e");
            default -> Color.web("#3c3a32");
        };
    }
}
