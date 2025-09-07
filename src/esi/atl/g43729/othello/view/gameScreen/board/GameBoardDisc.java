package esi.atl.g43729.othello.view.gameScreen.board;

import javafx.animation.FillTransition;
import javafx.geometry.HPos;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.util.Duration;

/**
 * JavaFX : disc used on GameBoard.
 *
 * @author Aydouni Chadi - 43729
 */
public class GameBoardDisc extends Circle {

    private Color color;
    private final FillTransition blackToWhite;
    private final FillTransition whiteToBlack;

    /**
     * Constructor of GameBoardCircle.
     *
     * @param color a color.
     */
    public GameBoardDisc(Color color) {
        super(20, color);
        this.color = color;
        GridPane.setHalignment(this, HPos.CENTER);
        blackToWhite = new FillTransition(Duration.millis(500), Color.BLACK, Color.WHITE);
        whiteToBlack = new FillTransition(Duration.millis(500), Color.WHITE, Color.BLACK);
    }

    /**
     * Getter of color.
     *
     * @return the value of color.
     */
    public Color getColor() {
        return color;
    }

    /**
     * Flips the disc.
     */
    public void flip() {
        if (color == Color.BLACK) {
            blackToWhite.setShape(this);
            blackToWhite.play();
            color = Color.WHITE;
        } else {
            whiteToBlack.setShape(this);
            whiteToBlack.play();
            color = Color.BLACK;
        }
    }

}
