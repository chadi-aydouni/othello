package esi.atl.g43729.othello.model;

import esi.atl.g43729.othello.model.dp.Observable;
import esi.atl.g43729.othello.model.dp.Observer;
import java.util.ArrayList;
import java.util.List;
import javafx.concurrent.Task;
import javafx.concurrent.WorkerStateEvent;
import esi.atl.g43729.othello.model.opponents.ComputerStrategy;
import esi.atl.g43729.othello.model.opponents.PositionScore;

/**
 * Puts together every element of the game.
 *
 * @author Aydouni Chadi - 43729
 */
public class Game implements GameModel, Observable {

    private final List<Observer> observers;
    private Board board;
    private Player current;
    private Player opponent;
    private ComputerStrategy computerStrategy;
    private List<Move> gameMoves;

    /**
     * Constructor of Game. BLACK always begins.
     */
    public Game() {
        this.observers = new ArrayList<>();
    }

    /**
     * Gives the current player.
     *
     * @return the value of current.
     */
    @Override
    public Player getCurrent() {
        return current;
    }

    /**
     * Gives the opponent player.
     *
     * @return the value of opponent.
     */
    @Override
    public Player getOpponent() {
        return opponent;
    }

    /**
     * Getter of gameMoves.
     *
     * @return the value of gameMoves.
     */
    @Override
    public List<Move> getGameMoves() {
        return gameMoves;
    }

    /**
     * Indicates if the game is being played against a computer.
     *
     * @return true if against a computer, false otherwise.
     */
    @Override
    public boolean isVsComputer() {
        return computerStrategy != null;
    }

    /**
     * Getter of board.
     *
     * @return the value of board.
     */
    @Override
    public Board getBoard() {
        return board;
    }

    /**
     * Getter of the squares defining board.
     *
     * @return the value of the squares defining board.
     */
    @Override
    public Square[][] getBoardSquares() {
        return board.getSquares();
    }

    /**
     * Gives the number of rows of the board.
     *
     * @return the number of rows of the board.
     */
    @Override
    public int getBoardRowSize() {
        return getBoardSquares().length;
    }

    /**
     * Gives the number of columns of the board.
     *
     * @return the number of columns of the board.
     */
    @Override
    public int getBoardColumnSize() {
        return getBoardSquares()[0].length;
    }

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
    @Override
    public void initialize(ComputerStrategy computerStrategy) {
        this.gameMoves = new ArrayList<>();
        this.current = new Player(PlayerColor.BLACK);
        this.opponent = new Player(PlayerColor.WHITE);
        this.computerStrategy = computerStrategy;
        this.board = new Board();

        board.put(new Disc(PlayerColor.BLACK), new Position(3, 4));
        board.put(new Disc(PlayerColor.BLACK), new Position(4, 3));
        board.put(new Disc(PlayerColor.WHITE), new Position(3, 3));
        board.put(new Disc(PlayerColor.WHITE), new Position(4, 4));
        this.gameMoves.add(new Move(current, "Nouvelle partie", 0));
    }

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
    @Override
    public void initialize() {
        this.gameMoves = new ArrayList<>();
        this.current = new Player(PlayerColor.BLACK);
        this.opponent = new Player(PlayerColor.WHITE);
        this.board = new Board();

        board.put(new Disc(PlayerColor.BLACK), new Position(3, 4));
        board.put(new Disc(PlayerColor.BLACK), new Position(4, 3));
        board.put(new Disc(PlayerColor.WHITE), new Position(3, 3));
        board.put(new Disc(PlayerColor.WHITE), new Position(4, 4));
        this.gameMoves.add(new Move(current, "Nouvelle partie", 0));
    }

    /**
     * Checks if a match can start.
     *
     * @throws IllegalStateException if no board is set.
     * @throws IllegalStateException if the game is over.
     */
    @Override
    public void start() {
        if (board == null) {
            throw new IllegalStateException("the board is not set.");
        }

        if (isOver()) {
            throw new IllegalStateException("the game is over.");
        }
    }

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
    @Override
    public boolean isOver() {
        return board.isFull() || (!hasMoves(current) && !hasMoves(opponent));
    }

    /**
     * Counts the discs on board with the designated color.
     *
     * @param color a color.
     * @return the number of discs with the designated color.
     */
    @Override
    public int countDiscs(PlayerColor color) {
        int cpt = 0;
        for (int i = 0; i < getBoardSquares().length; i++) {
            for (int j = 0; j < getBoardSquares()[i].length; j++) {
                if (board.hasColor(new Position(i, j), color)) {
                    cpt++;
                }
            }
        }
        return cpt;
    }

    /**
     * Checks if a player still has a possible movement.
     *
     * @param player a player.
     * @return true if a movement is still possible, false otherwise.
     */
    boolean hasMoves(Player player) {
        for (int i = 0; i < getBoardSquares().length; i++) {
            for (int j = 0; j < getBoardSquares()[i].length; j++) {
                Position DiscPosition = new Position(i, j);
                if (!checkPosition(DiscPosition, player).isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Checks if a disc can be placed on the designated position by the
     * specified player.
     *
     * @param position a position.
     * @param player a player.
     * @return a list of the positions of the discs that will be flipped.
     */
    @Override
    public List<Position> checkPosition(Position position, Player player) {
        List<Position> flippableDiscsPositions = new ArrayList<>();
        List<Position> temporaryDiscsPositions = new ArrayList<>();

        if (board.isInside(position) && board.isFree(position)) {
            for (Direction direction : Direction.values()) {
                Position nextPos = position.next(direction);
                // On check si la position se trouve bien toujours sur le plateau.
                if (board.isInside(nextPos)) {
                    Square square = board.getSquare(nextPos);

                    /* On vérifie ensuite si le cas qui nous intéresse est bien
                      présent, c'est à dire un pion de la couleur adverse. On avance
                      tant que les pions remplissent les conditions. */
                    while (board.isInside(nextPos) && !board.isFree(nextPos) && !square.hasColor(player.getColor())) {
                        temporaryDiscsPositions.add(nextPos);
                        nextPos = nextPos.next(direction);
                        if (board.isInside(nextPos)) {
                            square = board.getSquare(nextPos);
                        }
                    }

                    /* Quand on arrive ici, cela signfie qu'on n'est plus sur une 
                      case adverse : on est soit en dehors du plateau, soit sur une
                      case vide, soit dans le cas qui nous arrange : sur une de nos
                      cases. */
                    if (board.isInside(nextPos) && square.hasColor(player.getColor())) {
                        flippableDiscsPositions.addAll(temporaryDiscsPositions);
                    }
                }
                temporaryDiscsPositions.clear();
            }
        }
        return flippableDiscsPositions;
    }

    /**
     * Checks it the said position is next to an existing disc.
     *
     * @param position a position.
     * @return true if the said position is next to an existing disc, false
     * otherwise.
     */
    @Override
    public boolean isNextToExistingDisc(Position position) {
        for (Direction direction : Direction.values()) {
            Position nextPosition = position.next(direction);
            if (board.isInside(nextPosition) && !board.isFree(nextPosition)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Plays a round of Othello by placing a disc on the designated position.
     *
     * @param position a position.
     * @throws IllegalArgumentException if the input position is not on the
     * board.
     * @throws IllegalStateException if the square is not empty.
     * @throws IllegalStateException if the movement is illegal.
     */
    @Override
    public void play(Position position) {

        if (!board.isInside(position)) {
            throw new IllegalArgumentException("the input position is not on the board.");
        }

        if (!board.isFree(position)) {
            throw new IllegalStateException("the square is not empty (" + board.getDisc(position) + ").");
        }

        List<Position> flippablePositions = checkPosition(position, current);
        if (!flippablePositions.isEmpty()) {
            board.put(new Disc(current.getColor()), position);
            for (Position pos : flippablePositions) {
                board.flip(pos);
            }
            this.gameMoves.add(new Move(current, "Pose un disque", position, flippablePositions.size()));
            swapPlayers();
            notifyObservers();
            if (isVsComputer() && current.getColor() == PlayerColor.WHITE) {
                computerTurn();
            }

        } else {
            throw new IllegalStateException("the movement is illegal.");
        }
    }

    /**
     * Swaps the players if the game is not over and the opponent has moves.
     */
    public void swapPlayers() {
        if (!isOver() && hasMoves(opponent)) {
            Player swap = current;
            current = opponent;
            opponent = swap;
        }
    }

    /**
     * Skips the current player turn.
     */
    @Override
    public void skipTurn() {
        this.gameMoves.add(new Move(current, "Passe son tour", 0));
        swapPlayers();
        notifyObservers();
        if (isVsComputer() && current.getColor() == PlayerColor.WHITE) {
            computerTurn();
        }
    }

    /**
     * Plays the turn of the computer.
     */
    public void computerTurn() {
        // [Permet de ne pas laisser l'ordinateur jouer immédiatement]
        Task<Void> sleeper = new Task<Void>() {
            @Override
            protected Void call() throws Exception {
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                }
                return null;
            }
        };
        sleeper.setOnSucceeded((WorkerStateEvent event) -> {
            List<PositionScore> playablePositions = new ArrayList<>();
            for (int i = 0; i < getBoardSquares().length; i++) {
                for (int j = 0; j < getBoardSquares()[i].length; j++) {
                    Position DiscPosition = new Position(i, j);
                    List<Position> flippablePositions = checkPosition(DiscPosition, current);
                    if (!flippablePositions.isEmpty()) {
                        playablePositions.add(new PositionScore(DiscPosition, flippablePositions.size()));
                    }
                }
            }

            if (!playablePositions.isEmpty()) {
                Position playPosition = computerStrategy.givePosition(playablePositions);
                play(playPosition);
            }
        });
        new Thread(sleeper).start();
    }

    /**
     * Gets the winner(s) of the game.
     *
     * @return the winner(s) of the game.
     * @throws IllegalStateException if the game is not over.
     */
    @Override
    public List<Player> getWinners() {
        if (!isOver()) {
            throw new IllegalStateException("the game is not over.");
        }

        int currentDiscsAmount = countDiscs(current.getColor());
        int opponentDiscsAmount = countDiscs(opponent.getColor());

        List<Player> winnersList = new ArrayList<>();
        if (currentDiscsAmount > opponentDiscsAmount) {
            winnersList.add(current);
        } else if (opponentDiscsAmount > currentDiscsAmount) {
            winnersList.add(opponent);
        } else {
            winnersList.add(current);
            winnersList.add(opponent);
        }
        return winnersList;

    }

    /**
     * Adds an observer that observes the subject.
     *
     * @param obs an observer.
     */
    @Override
    public void registerObserver(Observer obs
    ) {
        if (!observers.contains(obs)) {
            observers.add(obs);
        }
    }

    /**
     * Removes an observer that observes the subject.
     *
     * @param obs an observer.
     */
    @Override
    public void removeObserver(Observer obs
    ) {
        if (observers.contains(obs)) {
            observers.remove(obs);
        }
    }

    /**
     * Notifies all observers of a change.
     */
    @Override
    public void notifyObservers() {
        for (Observer obs : observers) {
            obs.update();
        }
    }

}
