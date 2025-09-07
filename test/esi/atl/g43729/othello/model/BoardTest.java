package esi.atl.g43729.othello.model;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author Aydouni Chadi - 43729
 */
public class BoardTest {

    public BoardTest() {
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

    // =========== getSquares() =========== 
    @Test
    public void testGetSquaresWhenDefaultBoard() {
        Board instance = new Board();
        Square[][] expResult = defaultBoard;
        Square[][] result = instance.getSquares();
        assertArrayEquals(expResult, result);
    }

    @Test
    public void testGetSquaresWhenDiscAdded() {
        Board instance = new Board();
        instance.put(new Disc(PlayerColor.BLACK), new Position(1, 1));
        Square[][] expResult = defaultBoard;
        defaultBoard[1][1].put(new Disc(PlayerColor.BLACK));
        Square[][] result = instance.getSquares();
        assertArrayEquals(expResult, result);
    }

    // =========== isInside() =========== 
    @Test
    public void testIsInsideWhenCornerUpLeft() {
        Position position = new Position(0, 0);
        Board instance = new Board();
        boolean result = instance.isInside(position);
        assertTrue(result);
    }

    @Test
    public void testIsInsideWhenCornerUpRight() {
        Position position = new Position(0, 7);
        Board instance = new Board();
        boolean result = instance.isInside(position);
        assertTrue(result);
    }

    @Test
    public void testIsInsideWhenCornerDownleft() {
        Position position = new Position(7, 0);
        Board instance = new Board();
        boolean result = instance.isInside(position);
        assertTrue(result);
    }

    @Test
    public void testIsInsideWhenCornerDownRight() {
        Position position = new Position(7, 7);
        Board instance = new Board();
        boolean result = instance.isInside(position);
        assertTrue(result);
    }

    @Test
    public void testIsInsideWhenBoundaryUp() {
        Position position = new Position(0, 1);
        Board instance = new Board();
        boolean result = instance.isInside(position);
        assertTrue(result);
    }

    @Test
    public void testIsInsideWhenBoundaryDown() {
        Position position = new Position(7, 2);
        Board instance = new Board();
        boolean result = instance.isInside(position);
        assertTrue(result);
    }

    @Test
    public void testIsInsideWhenBoundaryLeft() {
        Position position = new Position(1, 0);
        Board instance = new Board();
        boolean result = instance.isInside(position);
        assertTrue(result);
    }

    @Test
    public void testIsInsideWhenBoundaryRight() {
        Position position = new Position(3, 7);
        Board instance = new Board();
        boolean result = instance.isInside(position);
        assertTrue(result);
    }

    @Test
    public void testIsInsideWhenOutsideBoundaryUp() {
        Position position = new Position(-1, 1);
        Board instance = new Board();
        boolean result = instance.isInside(position);
        assertFalse(result);
    }

    @Test
    public void testIsInsideWhenOutsideBoundaryDown() {
        Position position = new Position(8, 2);
        Board instance = new Board();
        boolean result = instance.isInside(position);
        assertFalse(result);
    }

    @Test
    public void testIsInsideWhenOutsideBoundaryLeft() {
        Position position = new Position(1, -1);
        Board instance = new Board();
        boolean result = instance.isInside(position);
        assertFalse(result);
    }

    @Test
    public void testIsInsideWhenOutsideBoundaryRight() {
        Position position = new Position(3, 8);
        Board instance = new Board();
        boolean result = instance.isInside(position);
        assertFalse(result);
    }

    @Test
    public void testIsInsideWhenInside() {
        Position position = new Position(2, 1);
        Board instance = new Board();
        boolean result = instance.isInside(position);
        assertTrue(result);
    }

    @Test(expected = NullPointerException.class)
    public void testIsInsideWhenPositionIsNull() {
        Board instance = new Board();
        instance.isInside(null);
    }

    // =========== getSquare() =========== 
    @Test
    public void testGetSquareWhenSquareIsFilled() {
        Position position = new Position(2, 2);
        Board instance = new Board();
        instance.put(new Disc(PlayerColor.BLACK), position);
        Square expResult = new Square();
        expResult.put(new Disc(PlayerColor.BLACK));
        Square result = instance.getSquare(position);
        assertEquals(expResult, result);
    }

    @Test
    public void testGetSquareWhenSquareIsEmpty() {
        Position position = new Position(2, 2);
        Board instance = new Board();
        Square expResult = new Square();
        Square result = instance.getSquare(position);
        assertEquals(expResult, result);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testGetSquareWhenPositionOutside() {
        Position position = new Position(-1, 2);
        Board instance = new Board();
        instance.getSquare(position);
    }

    // =========== put() =========== 
    @Test
    public void testPut() {
        Disc disc = new Disc(PlayerColor.BLACK);
        Position position = new Position(1, 1);
        Board instance = new Board();
        instance.put(disc, position);
        Square expResult = new Square();
        expResult.put(disc);
        Square result = instance.getSquare(position);
        assertEquals(expResult, result);
    }

    @Test(expected = NullPointerException.class)
    public void testPutWhenDiscIsNull() {
        Disc disc = null;
        Position position = new Position(1, 1);
        Board instance = new Board();
        instance.put(disc, position);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testPutWhenPositionIsOutside() {
        Disc disc = new Disc(PlayerColor.BLACK);
        Position position = new Position(-1, 2);
        Board instance = new Board();
        instance.put(disc, position);
    }

    // =========== isFree() =========== 
    @Test
    public void testIsFreeWhenSquareEmpty() {
        Position position = new Position(1, 1);
        Board instance = new Board();
        boolean result = instance.isFree(position);
        assertTrue(result);
    }

    @Test
    public void testIsFreeWhenSquareFilled() {
        Position position = new Position(1, 1);
        Board instance = new Board();
        instance.put(new Disc(PlayerColor.BLACK), position);
        boolean result = instance.isFree(position);
        assertFalse(result);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testIsFreeWhenPositionOutside() {
        Position position = new Position(-1, 1);
        Board instance = new Board();
        boolean result = instance.isFree(position);
        assertFalse(result);
    }

    // =========== hasColor() =========== 
    @Test
    public void testHasColorWhenTrue() {
        Position position = new Position(1, 1);
        PlayerColor color = PlayerColor.BLACK;
        Board instance = new Board();
        instance.put(new Disc(PlayerColor.BLACK), position);
        boolean result = instance.hasColor(position, color);
        assertTrue(result);
    }

    @Test
    public void testHasColorWhenFalse() {
        Position position = new Position(1, 1);
        PlayerColor color = PlayerColor.WHITE;
        Board instance = new Board();
        instance.put(new Disc(PlayerColor.BLACK), position);
        boolean result = instance.hasColor(position, color);
        assertFalse(result);
    }

    @Test
    public void testHasColorWhenEmptySquare() {
        Position position = new Position(1, 1);
        PlayerColor color = PlayerColor.WHITE;
        Board instance = new Board();
        boolean result = instance.hasColor(position, color);
        assertFalse(result);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testHasColorWhenPositionOutside() {
        Position position = new Position(-1, 1);
        PlayerColor color = PlayerColor.BLACK;
        Board instance = new Board();
        boolean result = instance.hasColor(position, color);
        assertFalse(result);
    }

    // =========== getDisc() =========== 
    @Test
    public void testGetDiscWhenSquareFilled() {
        Position position = new Position(1, 1);
        Board instance = new Board();
        instance.put(new Disc(PlayerColor.BLACK), position);
        Disc expResult = new Disc(PlayerColor.BLACK);
        Disc result = instance.getDisc(position);
        assertEquals(expResult, result);
    }

    @Test
    public void testGetDiscWhenEmptySquare() {
        Position position = new Position(1, 1);
        Board instance = new Board();
        Disc expResult = null;
        Disc result = instance.getDisc(position);
        assertEquals(expResult, result);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testGetDiscWhenPositionOutside() {
        Position position = new Position(-1, 1);
        Board instance = new Board();
        Disc expResult = null;
        Disc result = instance.getDisc(position);
        assertEquals(expResult, result);
    }

    // =========== isFull() =========== 
    @Test
    public void testIsFullWhenFalse() {
        Board instance = new Board();
        boolean result = instance.isFull();
        assertFalse(result);
    }

    @Test
    public void testIsFullWhenTrue() {
        Board instance = new Board();
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                instance.getSquare(new Position(i, j)).put(new Disc(PlayerColor.BLACK));
            }
        }
        boolean result = instance.isFull();
        assertTrue(result);
    }

    // =========== flip() =========== 
    @Test
    public void testFlip() {
        Position position = new Position(1, 1);
        Board instance = new Board();
        instance.put(new Disc(PlayerColor.BLACK), position);
        instance.flip(position);
        assertEquals(instance.getDisc(position).getColor(), PlayerColor.WHITE);
    }

    @Test(expected = IllegalStateException.class)
    public void testFlipWhenNoDisc() {
        Position position = new Position(1, 1);
        Board instance = new Board();
        instance.flip(position);
    }

}
