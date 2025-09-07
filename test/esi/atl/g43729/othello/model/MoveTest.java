package esi.atl.g43729.othello.model;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author Aydouni Chadi - 43729
 */
public class MoveTest {

    public MoveTest() {
    }

    // =========== getPlayer() =========== 
    @Test
    public void testGetPlayer() {
        Move instance = new Move(new Player(PlayerColor.BLACK), "x", new Position(0, 0), 1);
        Player expResult = new Player(PlayerColor.BLACK);
        Player result = instance.getPlayer();
        assertEquals(expResult, result);
    }

    // =========== getAction() =========== 
    @Test
    public void testGetAction() {
        Move instance = new Move(new Player(PlayerColor.BLACK), "x", new Position(0, 0), 1);
        String expResult = "x";
        String result = instance.getAction();
        assertEquals(expResult, result);
    }

    // =========== getPosition() =========== 
    @Test
    public void testGetPosition() {
        Move instance = new Move(new Player(PlayerColor.BLACK), "x", new Position(0, 0), 1);
        Position expResult = new Position(0, 0);
        Position result = instance.getPosition();
        assertEquals(expResult, result);
    }

    @Test
    public void testGetPositionWhenNoneGiven() {
        Move instance = new Move(new Player(PlayerColor.BLACK), "x", 1);
        Position result = instance.getPosition();
        assertNull(result);
    }

    // =========== getAmountDiscs() =========== 
    @Test
    public void testGetAmountDiscs() {
        Move instance = new Move(new Player(PlayerColor.BLACK), "x", new Position(0, 0), 1);
        int expResult = 1;
        int result = instance.getAmountDiscs();
        assertEquals(expResult, result);
    }

    // =========== equals() =========== 
    @Test
    public void testEqualsWhenTrue() {
        Object obj = new Move(new Player(PlayerColor.BLACK), "x", new Position(0, 0), 1);
        Move instance = new Move(new Player(PlayerColor.BLACK), "x", new Position(0, 0), 1);
        boolean result = instance.equals(obj);
        assertTrue(result);
    }

    @Test
    public void testEqualsWhenFalse() {
        Object obj = new Move(new Player(PlayerColor.BLACK), "x", new Position(0, 0), 1);
        Move instance = new Move(new Player(PlayerColor.BLACK), "x", new Position(0, 0), 2);
        boolean result = instance.equals(obj);
        assertFalse(result);
    }

}
