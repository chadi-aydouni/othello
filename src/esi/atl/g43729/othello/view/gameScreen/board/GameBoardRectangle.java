package esi.atl.g43729.othello.view.gameScreen.board;

import esi.atl.g43729.othello.model.Position;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

/**
 * JavaFX : rectangle used in GameBoard.
 *
 * @author Aydouni Chadi - 43729
 */
public class GameBoardRectangle extends Rectangle {

    private GameBoardDisc disc;
    private final Position position;
    private final Color rectangleColor = Color.rgb(109, 158, 181);
    private final Color legalColor = Color.rgb(55, 145, 82);
    private final Color illegalColor = Color.rgb(145, 55, 55);

    /**
     * Constructor of GameBoardRectangle.
     *
     * @param position a position.
     */
    public GameBoardRectangle(Position position) {
        super(50, 50);
        this.setFill(rectangleColor);
        this.position = position;
    }

    /**
     * Getter of position.
     *
     * @return the value of position.
     */
    public Position getPosition() {
        return position;
    }

    /**
     * Getter of disc.
     *
     * @return the value of disc.
     */
    public GameBoardDisc getDisc() {
        return disc;
    }

    /**
     * Getter of disc color.
     *
     * @return the value of disc color.
     */
    public Color getDiscColor() {
        return disc.getColor();
    }

    /**
     * Indicates if the rectangle is free.
     *
     * @return true if it's free, false otherwise.
     */
    public boolean isFree() {
        return disc == null;
    }

    /**
     * Setter of disc.
     *
     * @param disc a disc.
     */
    public void setDisc(GameBoardDisc disc) {
        this.disc = disc;
    }

    /**
     * Changes the rectangle skin when the move is illegal.
     */
    public void setIllegalSkin() {
        this.setFill(illegalColor);
    }

    /**
     * Changes the rectangle skin when the move is legal.
     */
    public void setLegalSkin() {
        this.setFill(legalColor);
    }

    /**
     * Resets the rectangle skin.
     */
    public void setDefaultSkin() {
        this.setFill(rectangleColor);
    }

    /**
     * Flips the disc.
     *
     * @throws IllegalStateException if there is no disc to flip.
     */
    public void flip() {
        if (disc == null) {
            throw new IllegalStateException("there is no disc to flip.");
        }
        disc.flip();
    }

}
