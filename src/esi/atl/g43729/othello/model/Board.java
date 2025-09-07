package esi.atl.g43729.othello.model;

/**
 * A board is defined by an array of squares.
 *
 * @author Aydouni Chadi - 43729
 */
public class Board {

    private final Square[][] squares;
    private static final int DEFAULT_ROWS = 8;
    private static final int DEFAULT_COLUMNS = 8;

    /**
     * Constructor of Board. Generates an array filled with empty squares.
     */
    public Board() {
        squares = new Square[DEFAULT_ROWS][DEFAULT_COLUMNS];
        for (Square[] square : squares) {
            for (int j = 0; j < square.length; j++) {
                square[j] = new Square();
            }
        }
    }

    /**
     * Getter of squares.
     *
     * @return the value of squares.
     */
    public Square[][] getSquares() {
        return squares.clone();
    }

    /**
     * Indicates whether or not a position is inside the board.
     *
     * @param position a position.
     * @return true if position is inside the board, false otherwise.
     */
    public boolean isInside(Position position) {
        int row = position.getRow();
        int column = position.getColumn();

        if (row < 0 || row >= DEFAULT_ROWS) {
            return false;
        }

        if (column < 0 || column >= DEFAULT_COLUMNS) {
            return false;
        }

        return true;
    }

    /**
     * Gives the square at the input position.
     *
     * @param position a position.
     * @return the square at the input position.
     * @throws IllegalArgumentException if the input position is not on the
     * board.
     */
    public Square getSquare(Position position) {
        if (!isInside(position)) {
            throw new IllegalArgumentException("the input position is not on the board.");
        }
        return squares[position.getRow()][position.getColumn()];
    }

    /**
     * Places a disc on a position on board.
     *
     * @param disc a disc.
     * @param position a position.
     * @throws IllegalArgumentException if the input position is not on the
     * board.
     * @throws NullPointerException if the disc is null.
     */
    public void put(Disc disc, Position position) {
        getSquare(position).put(disc);
    }

    /**
     * Checks if a square at a position is free (disc is null).
     *
     * @param position a position.
     * @return true if the square is free, false otherwise.
     * @throws IllegalArgumentException if the input position is not on the
     * board.
     */
    public boolean isFree(Position position) {
        return getSquare(position).isFree();
    }

    /**
     * Indicates if a disc (on a case at a position) has the color specified.
     *
     * @param position a position.
     * @param color a color.
     * @return true if the disc has the same color, false otherwise.
     * @throws IllegalArgumentException if the input position is not on the
     * board.
     */
    public boolean hasColor(Position position, PlayerColor color) {
        return getSquare(position).hasColor(color);
    }

    /**
     * Gives the disc at the input position.
     *
     * @param position a position.
     * @return the disc at the input position.
     * @throws IllegalArgumentException if the input position is not on the
     * board.
     */
    public Disc getDisc(Position position) {
        return getSquare(position).getDisc();
    }

    /**
     * Flips the disc at the designated position.
     *
     * @param position a position.
     * @throws IllegalStateException if there is no disc to flip.
     */
    public void flip(Position position) {
        getSquare(position).flip();
    }

    /**
     * Indicates if the board is full.
     *
     * @return true if it's full, false otherwise.
     */
    public boolean isFull() {
        for (Square[] square : squares) {
            for (Square square1 : square) {
                if (square1.isFree()) {
                    return false;
                }
            }
        }
        return true;
    }
}
