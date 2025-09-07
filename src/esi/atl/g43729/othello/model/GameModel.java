package esi.atl.g43729.othello.model;

import esi.atl.g43729.othello.model.dp.Observer;
import esi.atl.g43729.othello.model.opponents.ComputerStrategy;
import java.util.List;

/**
 * Model of the game.
 *
 * @author Aydouni Chadi - 43729
 */
public interface GameModel {

    /**
     * Gives the current player.
     *
     * @return the value of current.
     */
    Player getCurrent();

    /**
     * Gives the opponent player.
     *
     * @return the value of opponent.
     */
    Player getOpponent();

    /**
     * Getter of gameMoves.
     *
     * @return the value of gameMoves.
     */
    List<Move> getGameMoves();

    /**
     * Getter of isVSComputer.
     *
     * @return true if against computer, false otherwise.
     */
    boolean isVsComputer();

    /**
     * Getter of board.
     *
     * @return the value of board.
     */
    Board getBoard();

    /**
     * Getter of board.
     *
     * @return the value of the squares defining board.
     */
    Square[][] getBoardSquares();

    /**
     * Gives the number of rows of the board.
     *
     * @return the number of rows of the board.
     */
    int getBoardRowSize();

    /**
     * Gives the number of columns of the board.
     *
     * @return the number of columns of the board.
     */
    int getBoardColumnSize();

    /**
     * Initializes the game with a default board and a computer strategy. The
     * computer will play during white's turn.
     *
     * <ul>
     * <li>BLACK disc // ROW 3 COLUMN 4<li>
     * <li>BLACK disc // ROW 4 COLUMN 3<li>
     * <li>WHITE disc // ROW 3 COLUMN 3<li>
     * <li>WHITE disc // ROW 4 COLUMN 4<li>
     * </ul>
     *
     * @param computerStrategy a computer strategy.
     */
    void initialize(ComputerStrategy computerStrategy);

    /**
     * Initializes the game with a default board and no computer strategy.
     * <ul>
     * <li>BLACK disc // ROW 3 COLUMN 4<li>
     * <li>BLACK disc // ROW 4 COLUMN 3<li>
     * <li>WHITE disc // ROW 3 COLUMN 3<li>
     * <li>WHITE disc // ROW 4 COLUMN 4<li>
     * </ul>
     *
     */
    void initialize();

    /**
     * Checks if a match can start.
     *
     * @throws IllegalStateException if no board is set.
     * @throws IllegalStateException if the game is over.
     */
    void start();

    /**
     * Checks if the game has ended :
     *
     * <ul>
     * <li>No empty squares are left.</li>
     * <li>Both player cannot play. </li>
     * </ul>
     *
     * @return true if the game has ended, false otherwise.
     */
    boolean isOver();

    /**
     * Counts the discs on board with the designated color.
     *
     * @param color a color.
     * @return the number of discs with the designated color.
     */
    int countDiscs(PlayerColor color);

    /**
     * Checks if a disc can be placed on the designated position by the
     * specified player.
     *
     * @param position a position.
     * @param player a player.
     * @return a list of the positions of the discs that will be flipped.
     */
    List<Position> checkPosition(Position position, Player player);

    /**
     * Checks it the said position is next to an existing disc.
     *
     * @param position a position.
     * @return true if the said position is next to an existing disc, false
     * otherwise.
     */
    boolean isNextToExistingDisc(Position position);

    /**
     * Plays a round of Othello by placing a disc on the designated position.
     *
     * @param position a position.
     * @throws IllegalArgumentException if the input position is not on the
     * board.
     * @throws IllegalStateException if the square is not empty.
     * @throws IllegalStateException if the movement is illegal.
     */
    void play(Position position);

    /**
     * Skips the current player turn.
     */
    void skipTurn();

    /**
     * Gets the winner(s) of the game.
     *
     * @return the winner(s) of the game.
     * @throws IllegalStateException if the game is not over.
     */
    List<Player> getWinners();

    /**
     * Adds an observer that observes the subject.
     *
     * @param obs an observer.
     */
    void registerObserver(Observer obs);

    /**
     * Removes an observer that observes the subject.
     *
     * @param obs an observer.
     */
    void removeObserver(Observer obs);

    /**
     * Notifies all observers of a change.
     */
    void notifyObservers();
}
