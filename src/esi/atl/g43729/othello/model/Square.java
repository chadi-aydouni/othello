package esi.atl.g43729.othello.model;

import java.util.Objects;

/**
 * Represents a square on a board. It can host a disc and will be defined by it.
 *
 * @author Aydouni Chadi - 43729
 */
public class Square {

    private Disc disc;

    /**
     * Constructor of Square.
     */
    public Square() {
        disc = null;
    }

    /**
     * Getter of disc.
     *
     * @return the value of disc.
     */
    public Disc getDisc() {
        return disc;
    }

    /**
     * Puts a disc on the square.
     *
     * @param disc a disc.
     * @throws NullPointerException if the disc is null.
     * @throws IllegalStateException if the square is not empty.
     */
    public void put(Disc disc) {
        if (disc == null) {
            throw new NullPointerException("the input disc is incorrect: null");
        }

        if (this.disc != null) {
            throw new IllegalStateException("the square is not empty (" + this.disc + ").");
        }
        this.disc = disc;
    }

    /**
     * Indicates if the square is free (disc is null).
     *
     * @return true if the square is free, false otherwise.
     */
    public boolean isFree() {
        return disc == null;
    }

    /**
     * Flips the disc.
     *
     * @throws IllegalStateException when there is no disc to flip.
     */
    public void flip() {
        if (!isFree()) {
            disc.flip();
        } else {
            throw new IllegalStateException("there is no disc to flip.");
        }
    }

    /**
     * Indicates if the square's disc has the color specified.
     *
     * @param color a color.
     * @return true if the disc has the same color, false otherwise.
     */
    public boolean hasColor(PlayerColor color) {
        return !isFree() && disc.getColor() == color;
    }

    /**
     * Generate a hash code value for the object.
     *
     * @return a hash code value for the square.
     */
    @Override
    public int hashCode() {
        return Objects.hash(disc);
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
        final Square other = (Square) obj;
        if (!Objects.equals(this.disc, other.disc)) {
            return false;
        }
        return true;
    }

}
