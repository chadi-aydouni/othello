package esi.atl.g43729.othello.model;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author Aydouni Chadi - 43729
 */
public class DirectionTest {

    public DirectionTest() {
    }

    // =========== values() =========== 
    @Test
    public void testValues() {
        Direction[] expResult = {Direction.UP, Direction.DOWN, Direction.LEFT,
            Direction.RIGHT, Direction.UPLEFT, Direction.UPRIGHT, Direction.DOWNLEFT, Direction.DOWNRIGHT};
        Direction[] result = Direction.values();
        assertArrayEquals(expResult, result);
    }

    // =========== valueOf() =========== 
    @Test
    public void testValueOfWhenUp() {
        String name = "UP";
        Direction expResult = Direction.UP;
        Direction result = Direction.valueOf(name);
        assertEquals(expResult, result);
    }

    @Test
    public void testValueOfWhenDown() {
        String name = "DOWN";
        Direction expResult = Direction.DOWN;
        Direction result = Direction.valueOf(name);
        assertEquals(expResult, result);
    }

    @Test
    public void testValueOfWhenLeft() {
        String name = "LEFT";
        Direction expResult = Direction.LEFT;
        Direction result = Direction.valueOf(name);
        assertEquals(expResult, result);
    }

    @Test
    public void testValueOfWhenRight() {
        String name = "RIGHT";
        Direction expResult = Direction.RIGHT;
        Direction result = Direction.valueOf(name);
        assertEquals(expResult, result);
    }

    @Test
    public void testValueOfWhenUpLeft() {
        String name = "UPLEFT";
        Direction expResult = Direction.UPLEFT;
        Direction result = Direction.valueOf(name);
        assertEquals(expResult, result);
    }

    @Test
    public void testValueOfWhenUpRight() {
        String name = "UPRIGHT";
        Direction expResult = Direction.UPRIGHT;
        Direction result = Direction.valueOf(name);
        assertEquals(expResult, result);
    }

    @Test
    public void testValueOfWhenDownLeft() {
        String name = "DOWNLEFT";
        Direction expResult = Direction.DOWNLEFT;
        Direction result = Direction.valueOf(name);
        assertEquals(expResult, result);
    }

    @Test
    public void testValueOfWhenDownRight() {
        String name = "DOWNRIGHT";
        Direction expResult = Direction.DOWNRIGHT;
        Direction result = Direction.valueOf(name);
        assertEquals(expResult, result);
    }

    // =========== getRow() =========== 
    @Test
    public void testGetRowWhenUp() {
        Direction instance = Direction.UP;
        int expResult = -1;
        int result = instance.getRow();
        assertEquals(expResult, result);
    }

    @Test
    public void testGetRowWhenDown() {
        Direction instance = Direction.DOWN;
        int expResult = 1;
        int result = instance.getRow();
        assertEquals(expResult, result);
    }

    @Test
    public void testGetRowWhenLeft() {
        Direction instance = Direction.LEFT;
        int expResult = 0;
        int result = instance.getRow();
        assertEquals(expResult, result);
    }

    @Test
    public void testGetRowWhenRight() {
        Direction instance = Direction.RIGHT;
        int expResult = 0;
        int result = instance.getRow();
        assertEquals(expResult, result);
    }

    @Test
    public void testGetRowWhenUpLeft() {
        Direction instance = Direction.UPLEFT;
        int expResult = -1;
        int result = instance.getRow();
        assertEquals(expResult, result);
    }

    @Test
    public void testGetRowWhenUpRight() {
        Direction instance = Direction.UPRIGHT;
        int expResult = -1;
        int result = instance.getRow();
        assertEquals(expResult, result);
    }

    @Test
    public void testGetRowWhenDownLeft() {
        Direction instance = Direction.DOWNLEFT;
        int expResult = 1;
        int result = instance.getRow();
        assertEquals(expResult, result);
    }

    @Test
    public void testGetRowWhenDownRight() {
        Direction instance = Direction.DOWNRIGHT;
        int expResult = 1;
        int result = instance.getRow();
        assertEquals(expResult, result);
    }

    // =========== getColumn() =========== 
    @Test
    public void testGetColumnWhenUp() {
        Direction instance = Direction.UP;
        int expResult = 0;
        int result = instance.getColumn();
        assertEquals(expResult, result);
    }

    @Test
    public void testGetColumnWhenDown() {
        Direction instance = Direction.DOWN;
        int expResult = 0;
        int result = instance.getColumn();
        assertEquals(expResult, result);
    }

    @Test
    public void testGetColumnWhenLeft() {
        Direction instance = Direction.LEFT;
        int expResult = -1;
        int result = instance.getColumn();
        assertEquals(expResult, result);
    }

    @Test
    public void testGetColumnWhenRight() {
        Direction instance = Direction.RIGHT;
        int expResult = 1;
        int result = instance.getColumn();
        assertEquals(expResult, result);
    }

    @Test
    public void testGetColumnWhenUpLeft() {
        Direction instance = Direction.UPLEFT;
        int expResult = -1;
        int result = instance.getColumn();
        assertEquals(expResult, result);
    }

    @Test
    public void testGetColumnWhenUpRight() {
        Direction instance = Direction.UPRIGHT;
        int expResult = 1;
        int result = instance.getColumn();
        assertEquals(expResult, result);
    }

    @Test
    public void testGetColumnWhenDownLeft() {
        Direction instance = Direction.DOWNLEFT;
        int expResult = -1;
        int result = instance.getColumn();
        assertEquals(expResult, result);
    }

    @Test
    public void testGetColumnWhenDownRight() {
        Direction instance = Direction.DOWNRIGHT;
        int expResult = 1;
        int result = instance.getColumn();
        assertEquals(expResult, result);
    }

}
