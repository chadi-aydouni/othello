package esi.atl.g43729.othello.model;

import java.util.Objects;

/**
 * Represents a played move with informations about the player, the action, the
 * position and the taken discs.
 *
 * @author g43729
 */
public class Move {

    private final Player player;
    private final String action;
    private final Position position;
    private final int amountDiscs;

    /**
     * Constructor of Move.
     *
     * @param player the player who did the move.
     * @param action the action.
     * @param position position of the disc..
     * @param amountDiscs amount of taken discs.
     */
    public Move(Player player, String action, Position position, int amountDiscs) {
        this.player = player;
        this.action = action;
        this.position = position;
        this.amountDiscs = amountDiscs;
    }

    /**
     * Constructor of Move without a position.
     *
     * @param player the player who did the move.
     * @param action the action.
     * @param amountDiscs amount of taken discs.
     */
    public Move(Player player, String action, int amountDiscs) {
        this.player = player;
        this.action = action;
        this.position = null;
        this.amountDiscs = amountDiscs;
    }

    /**
     * Getter of player.
     *
     * @return the value of player.
     */
    public Player getPlayer() {
        return player;
    }

    /**
     * Getter of action.
     *
     * @return the value of action.
     */
    public String getAction() {
        return action;
    }

    /**
     * Getter of position.
     *
     * @return the value fo position.
     */
    public Position getPosition() {
        return position;
    }

    /**
     * getter of amountDiscs.
     *
     * @return the value fo amountDiscs.
     */
    public int getAmountDiscs() {
        return amountDiscs;
    }

    /**
     * Generate a hash code value for the object.
     *
     * @return a hash code value for the move.
     */
    @Override
    public int hashCode() {
        return Objects.hash(player, action, position, amountDiscs);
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
        final Move other = (Move) obj;
        if (this.amountDiscs != other.amountDiscs) {
            return false;
        }
        if (!Objects.equals(this.action, other.action)) {
            return false;
        }
        if (!Objects.equals(this.player, other.player)) {
            return false;
        }
        if (!Objects.equals(this.position, other.position)) {
            return false;
        }
        return true;
    }

}
