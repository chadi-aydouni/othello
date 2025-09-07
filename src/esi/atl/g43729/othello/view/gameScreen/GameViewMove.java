package esi.atl.g43729.othello.view.gameScreen;

import esi.atl.g43729.othello.model.Move;

/**
 * JavaFX : representation of a game move.
 *
 * @author Aydouni Chadi - 43729
 */
public class GameViewMove {

    private final int id;
    private final String playerName;
    private final String action;
    private final String position;
    private final int amountDiscs;

    /**
     * Constructor of GameViewMove.
     *
     * @param id a move id.
     * @param playerName the player name.
     * @param move a move.
     *
     */
    public GameViewMove(int id, String playerName, Move move) {
        this.id = id;
        this.playerName = playerName;
        this.action = move.getAction();
        if (move.getPosition() == null) {
            this.position = "-";
        } else {
            this.position = "(" + move.getPosition().getRow() + "," + move.getPosition().getColumn() + ")";
        }
        this.amountDiscs = move.getAmountDiscs();
    }

    /**
     * Getter of id.
     *
     * @return the value of id.
     */
    public int getId() {
        return id;
    }

    /**
     * Getter of playerName.
     *
     * @return the value of playerName.
     */
    public String getPlayerName() {
        return playerName;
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
     * @return the value of position.
     */
    public String getPosition() {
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
