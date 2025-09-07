package esi.atl.g43729.othello.model;

import esi.atl.g43729.othello.model.opponents.RandomStrategy;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author Aydouni Chadi - 43729
 */
public class GameTest {

    public GameTest() {
    }

    private final Square[][] defaultBoard = {
        {new Square(), new Square(), new Square(), new Square(), new Square(), new Square(), new Square(), new Square()},
        {new Square(), new Square(), new Square(), new Square(), new Square(), new Square(), new Square(), new Square()},
        {new Square(), new Square(), new Square(), new Square(), new Square(), new Square(), new Square(), new Square()},
        {new Square(), new Square(), new Square(), new Square(), new Square(), new Square(), new Square(), new Square()},
        {new Square(), new Square(), new Square(), new Square(), new Square(), new Square(), new Square(), new Square()},
        {new Square(), new Square(), new Square(), new Square(), new Square(), new Square(), new Square(), new Square()},
        {new Square(), new Square(), new Square(), new Square(), new Square(), new Square(), new Square(), new Square()},
        {new Square(), new Square(), new Square(), new Square(), new Square(), new Square(), new Square(), new Square()}};

    // =========== getCurrent() =========== 
    @Test
    public void testGetCurrentWhenCreated() {
        Game instance = new Game();
        instance.initialize();
        Player expResult = new Player(PlayerColor.BLACK);
        Player result = instance.getCurrent();
        assertEquals(expResult, result);
    }

    @Test
    public void testGetCurrentWhenSwapped() {
        Game instance = new Game();
        instance.initialize();
        Player expResult = new Player(PlayerColor.WHITE);
        instance.play(new Position(2, 3));
        Player result = instance.getCurrent();
        assertEquals(expResult, result);
    }

    // =========== getOpponent() =========== 
    @Test
    public void testGetOpponentWhenCreated() {
        Game instance = new Game();
        instance.initialize();
        Player expResult = new Player(PlayerColor.WHITE);
        Player result = instance.getOpponent();
        assertEquals(expResult, result);
    }

    @Test
    public void testGetOpponentWhenSwapped() {
        Game instance = new Game();
        instance.initialize();
        Player expResult = new Player(PlayerColor.BLACK);
        instance.play(new Position(2, 3));
        Player result = instance.getOpponent();
        assertEquals(expResult, result);
    }

    // =========== getGameMoves() ===========
    @Test
    public void testGetGameMoves() {
        Game instance = new Game();
        instance.initialize();
        Move move = new Move(instance.getCurrent(), "Nouvelle partie", 0);
        List<Move> result = instance.getGameMoves();
        assertEquals(move, result.get(0));
    }

    // =========== isVsComputer() ===========
    @Test
    public void testIsVsComputerWhenTrue() {
        Game instance = new Game();
        instance.initialize(new RandomStrategy());
        boolean result = instance.isVsComputer();
        assertTrue(result);
    }

    @Test
    public void testIsVsComputerWhenFalse() {
        Game instance = new Game();
        instance.initialize();
        boolean result = instance.isVsComputer();
        assertFalse(result);
    }

    // =========== getBoardRowSize() =========== 
    @Test
    public void testGetBoardRowSize() {
        Game instance = new Game();
        instance.initialize();
        int expResult = 8;
        int result = instance.getBoardRowSize();
        assertEquals(expResult, result);
    }

    // =========== getBoardColumnSize() =========== 
    @Test
    public void testGetBoardColumnSize() {
        Game instance = new Game();
        instance.initialize();
        int expResult = 8;
        int result = instance.getBoardColumnSize();
        assertEquals(expResult, result);
    }

    // =========== initialize() =========== 
    @Test
    public void testInitialize() {
        Game instance = new Game();
        instance.initialize();
        Square[][] expResult = defaultBoard;
        expResult[3][4].put(new Disc(PlayerColor.BLACK));
        expResult[4][3].put(new Disc(PlayerColor.BLACK));
        expResult[3][3].put(new Disc(PlayerColor.WHITE));
        expResult[4][4].put(new Disc(PlayerColor.WHITE));
        Square[][] result = instance.getBoardSquares();
        assertArrayEquals(expResult, result);
    }

    // =========== isOver() =========== 
    @Test
    public void testIsOverWhenFalse() {
        Game instance = new Game();
        instance.initialize();
        boolean result = instance.isOver();
        assertFalse(result);
    }

    @Test
    public void testIsOverWhenTrue() {
        Game instance = new Game();
        instance.initialize();
        // Noir gagne la partie en éliminant tous les pions blancs
        // 3D - 5C - 6D - 3E - 4B - 3C - 2D - 4C - 4F
        instance.play(new Position(2, 3));
        instance.play(new Position(4, 2));
        instance.play(new Position(5, 3));
        instance.play(new Position(2, 4));
        instance.play(new Position(3, 1));
        instance.play(new Position(2, 2));
        instance.play(new Position(1, 3));
        instance.play(new Position(3, 2));
        instance.play(new Position(3, 5));

        boolean result = instance.isOver();
        assertTrue(result);
    }

    // =========== countDiscs() =========== 
    @Test
    public void testCountDiscs() {
        PlayerColor black = PlayerColor.BLACK;
        PlayerColor white = PlayerColor.WHITE;
        Game instance = new Game();
        instance.initialize();

        // Début de partie
        assertEquals(2, instance.countDiscs(black));
        assertEquals(2, instance.countDiscs(white));

        // Noir joue
        instance.play(new Position(2, 3));
        assertEquals(4, instance.countDiscs(black));
        assertEquals(1, instance.countDiscs(white));
    }

    // =========== hasMoves() =========== 
    @Test
    public void testHasMovesWhenTrue() {
        Player player = new Player(PlayerColor.BLACK);
        Game instance = new Game();
        instance.initialize();
        boolean result = instance.hasMoves(player);
        assertTrue(result);
    }

    @Test
    public void testHasMovesWhenFalse() {
        Player player = new Player(PlayerColor.WHITE);
        Game instance = new Game();
        instance.initialize();

        instance.play(new Position(2, 3));
        instance.play(new Position(4, 2));
        instance.play(new Position(5, 3));
        instance.play(new Position(2, 4));
        instance.play(new Position(3, 1));
        instance.play(new Position(2, 2));
        instance.play(new Position(1, 3));
        instance.play(new Position(3, 2));
        instance.play(new Position(3, 5));

        boolean result = instance.hasMoves(player);
        assertFalse(result);
    }

    // =========== checkPosition() =========== 
    @Test
    public void testCheckPositionWhenIllegalMove() {
        Game instance = new Game();
        instance.initialize();
        Position position = new Position(0, 0);
        Player player = new Player(PlayerColor.BLACK);
        List<Position> expResult = new ArrayList<Position>();
        List<Position> result = instance.checkPosition(position, player);
        assertEquals(expResult, result);
    }

    @Test
    public void testCheckPositionWhenBlackEatsAWhite() {
        Game instance = new Game();
        instance.initialize();

        Position position = new Position(2, 3);
        Player player = new Player(PlayerColor.BLACK);

        List<Position> expResult = new ArrayList<Position>();
        expResult.add((new Position(3, 3)));

        List<Position> result = instance.checkPosition(position, player);
        assertEquals(expResult, result);
    }

    @Test
    public void testCheckPositionWhenWhiteEatsMultipleBlacks() {
        Game instance = new Game();
        instance.initialize();

        instance.play(new Position(2, 3));
        instance.play(new Position(4, 2));
        instance.play(new Position(5, 3));

        Position position = new Position(2, 4);
        Player player = new Player(PlayerColor.WHITE);

        List<Position> expResult = new ArrayList<Position>();
        expResult.add((new Position(3, 4)));
        expResult.add((new Position(3, 3)));

        List<Position> result = instance.checkPosition(position, player);
        assertEquals(expResult, result);
    }

    // =========== isNextToExistingDisc() =========== 
    @Test
    public void testIsNextToExistingDiscWhenTrue() {
        Position position = new Position(2, 3);
        Game instance = new Game();
        instance.initialize();
        boolean result = instance.isNextToExistingDisc(position);
        assertTrue(result);
    }

    @Test
    public void testIsNextToExistingDiscWhenFalse() {
        Position position = new Position(0, 0);
        Game instance = new Game();
        instance.initialize();
        boolean result = instance.isNextToExistingDisc(position);
        assertFalse(result);
    }

    // =========== play() =========== 
    @Test(expected = IllegalArgumentException.class)
    public void testPlayWhenPositionNotOnBoard() {
        Position position = new Position(-1, 5);
        Game instance = new Game();
        instance.initialize();
        instance.play(position);
    }

    @Test(expected = IllegalStateException.class)
    public void testPlayWhenPositionNotFree() {
        Position position = new Position(3, 3);
        Game instance = new Game();
        instance.initialize();
        instance.play(position);
    }

    @Test(expected = IllegalStateException.class)
    public void testPlayWhenIllegalMovement() {
        Position position = new Position(0, 0);;
        Game instance = new Game();
        instance.initialize();
        instance.play(position);
    }

    @Test
    public void testPlayWhenLegalMovement() {
        Position position = new Position(2, 3);
        Game instance = new Game();
        instance.initialize();
        instance.play(position);
    }

    // =========== swapPlayers() =========== 
    @Test
    public void testSwapPlayersBlackToWhite() {
        Game instance = new Game();
        instance.initialize();
        instance.swapPlayers();
        Player whitePlayer = new Player(PlayerColor.WHITE);
        Player currentPlayer = instance.getCurrent();
        assertEquals(whitePlayer, currentPlayer);
    }

    // =========== skipTurn() =========== 
    @Test
    public void testSkipTurn() {
        Game instance = new Game();
        instance.initialize();
        instance.skipTurn();
        Player whitePlayer = new Player(PlayerColor.WHITE);
        Player currentPlayer = instance.getCurrent();
        assertEquals(whitePlayer, currentPlayer);
    }

    // =========== getWinners() =========== 
    @Test
    public void testGetWinnersWhenBlackWins() {
        Game instance = new Game();
        instance.initialize();

        instance.play(new Position(2, 3));
        instance.play(new Position(4, 2));
        instance.play(new Position(5, 3));
        instance.play(new Position(2, 4));
        instance.play(new Position(3, 1));
        instance.play(new Position(2, 2));
        instance.play(new Position(1, 3));
        instance.play(new Position(3, 2));
        instance.play(new Position(3, 5));

        List<Player> expResult = new ArrayList<Player>();
        expResult.add(new Player(PlayerColor.BLACK));
        List<Player> result = instance.getWinners();
        assertEquals(expResult, result);
    }

}
