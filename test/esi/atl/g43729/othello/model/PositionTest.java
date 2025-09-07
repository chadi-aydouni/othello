package esi.atl.g43729.othello.model;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author Aydouni Chadi - 43729
 */
public class PositionTest {

    public PositionTest() {
    }

    // =========== getColumn() =========== 
    @Test
    public void testGetColumn() {
        Position instance = new Position(8, -5);
        int expResult = -5;
        int result = instance.getColumn();
        assertEquals(expResult, result);
    }

    // =========== getRow() =========== 
    @Test
    public void testGetRow() {
        Position instance = new Position(7, 4);
        int expResult = 7;
        int result = instance.getRow();
        assertEquals(expResult, result);
    }

    // =========== next() =========== 
    @Test
    public void testNextWhenUp() {
        Direction direction = Direction.UP;
        Position instance = new Position(1, 1);
        Position expResult = new Position(0, 1);
        Position result = instance.next(direction);
        assertEquals(expResult, result);
    }

    @Test
    public void testNextWhenDown() {
        Direction direction = Direction.DOWN;
        Position instance = new Position(1, 1);
        Position expResult = new Position(2, 1);
        Position result = instance.next(direction);
        assertEquals(expResult, result);
    }

    @Test
    public void testNextWhenLeft() {
        Direction direction = Direction.LEFT;
        Position instance = new Position(1, 1);
        Position expResult = new Position(1, 0);
        Position result = instance.next(direction);
        assertEquals(expResult, result);
    }

    @Test
    public void testNextWhenRight() {
        Direction direction = Direction.RIGHT;
        Position instance = new Position(1, 1);
        Position expResult = new Position(1, 2);
        Position result = instance.next(direction);
        assertEquals(expResult, result);
    }

    @Test
    public void testNextWhenUpLeft() {
        Direction direction = Direction.UPLEFT;
        Position instance = new Position(1, 1);
        Position expResult = new Position(0, 0);
        Position result = instance.next(direction);
        assertEquals(expResult, result);
    }

    @Test
    public void testNextWhenUpRight() {
        Direction direction = Direction.UPRIGHT;
        Position instance = new Position(1, 1);
        Position expResult = new Position(0, 2);
        Position result = instance.next(direction);
        assertEquals(expResult, result);
    }

    @Test
    public void testNextWhenDownLeft() {
        Direction direction = Direction.DOWNLEFT;
        Position instance = new Position(1, 1);
        Position expResult = new Position(2, 0);
        Position result = instance.next(direction);
        assertEquals(expResult, result);
    }

    @Test
    public void testNextWhenDownRight() {
        Direction direction = Direction.DOWNRIGHT;
        Position instance = new Position(1, 1);
        Position expResult = new Position(2, 2);
        Position result = instance.next(direction);
        assertEquals(expResult, result);
    }

    // =========== equals() =========== 
    @Test
    public void testEqualsWhenTrue() {
        Position position1 = new Position(-2, 10);
        Position position2 = new Position(-2, 10);
        assertTrue(position1.equals(position2));
        assertTrue(position1.hashCode() == position2.hashCode());
    }

    @Test
    public void testEqualsWhenDifferentRow() {
        Position position1 = new Position(-6, 7);
        Position position2 = new Position(4, 7);
        assertFalse(position1.equals(position2));
    }

    @Test
    public void testEqualsWhenDifferentColumn() {
        Position position1 = new Position(1, 3);
        Position position2 = new Position(1, 4);
        assertFalse(position1.equals(position2));
    }

}
