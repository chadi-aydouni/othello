package esi.atl.g43729.othello.model.opponents;

import esi.atl.g43729.othello.model.Position;

/**
 * Combines a position with the amount of discs that could be taken.
 *
 * @author Aydouni Chadi - 43729
 */
public class PositionScore {

    private final Position position;
    private final int amountDiscs;

    /**
     * Constructor of PositionScore.
     *
     * @param position a position.
     * @param amountDiscs an amount of discs.
     */
    public PositionScore(Position position, int amountDiscs) {
        this.position = position;
        this.amountDiscs = amountDiscs;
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
     * Getter of amountDiscs.
     *
     * @return the value of amountDiscs.
     */
    public int getAmountDiscs() {
        return amountDiscs;
    }

}
