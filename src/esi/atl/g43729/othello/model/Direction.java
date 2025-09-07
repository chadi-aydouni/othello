package esi.atl.g43729.othello.model;

/**
 * To be put, a disc must be laid adjacent to an opponent's disc so that the
 * opponent's disc or a row of opponent's disc is flanked by the new disc and
 * another disc of the player's colour.
 *
 * This can be done in 8 directions.
 *
 * @author Aydouni Chadi - 43729
 */
public enum Direction {
    UP(-1, 0), DOWN(1, 0), LEFT(0, -1), RIGHT(0, 1), UPLEFT(-1, -1), UPRIGHT(-1, 1), DOWNLEFT(1, -1), DOWNRIGHT(1, 1);

    private final int row;
    private final int column;

    /**
     * Constructor of Direction.
     *
     * @param row the row moving value of a direction.
     * @param column the column moving value of a direction.
     */
    private Direction(int row, int column) {
        this.row = row;
        this.column = column;
    }

    /**
     * Gets the row moving value of a direction.
     *
     * @return the value of row.
     */
    public int getRow() {
        return row;
    }

    /**
     * Gets the column moving value of a direction.
     *
     * @return the value of column.
     */
    public int getColumn() {
        return column;
    }
}
