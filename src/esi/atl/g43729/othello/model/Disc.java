package esi.atl.g43729.othello.model;

import java.util.Objects;

/**
 * Discs are placed on the board to play the game. They are defined by one
 * color, the same as the player owning them. They can be flipped and will
 * change color to the opposite one.
 *
 * @author Aydouni Chadi - 43729
 */
public class Disc {

    private PlayerColor color;

    /**
     * Constructor of Disc. Creates a disc of the designated color.
     *
     * @param color a color.
     */
    public Disc(PlayerColor color) {
        this.color = color;
    }

    /**
     * Getter of color.
     *
     * @return the value of color.
     */
    public PlayerColor getColor() {
        return color;
    }

    /**
     * Flips the disc : its color is changed for the opposite one (BLACK
     * &lt;-&gt; WHITE)
     */
    public void flip() {
        if (color.equals(PlayerColor.BLACK)) {
            color = PlayerColor.WHITE;
        } else {
            color = PlayerColor.BLACK;
        }
    }

    /**
     * Generate a hash code value for the object.
     *
     * @return a hash code value for the disc.
     */
    @Override
    public int hashCode() {
        return Objects.hash(color);
    }

    /**
     * Indicates whether some other object is "equal to" this one.
     *
     * @param obj the reference object with which to compare
     * @return true if this object is the same as the obj argument; false
     * otherwise.
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Disc other = (Disc) obj;
        if (this.color != other.color) {
            return false;
        }
        return true;
    }

    /**
     * Returns the result of calling toString for a non-null argument and "null"
     * for a null argument.
     *
     * @return a String representing the disc.
     */
    @Override
    public String toString() {
        return color + " disc";
    }

}
