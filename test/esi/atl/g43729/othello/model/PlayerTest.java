package esi.atl.g43729.othello.model;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author Aydouni Chadi - 43729
 */
public class PlayerTest {

    public PlayerTest() {
    }

    // =========== constructor() =========== 
    @Test(expected = NullPointerException.class)
    public void testConstructorWhenColorIsNull() {
        Player instance = new Player(null);
    }

    // =========== getColor() =========== 
    @Test
    public void testGetColor() {
        Player instance = new Player(PlayerColor.BLACK);
        PlayerColor expResult = PlayerColor.BLACK;
        PlayerColor result = instance.getColor();
        assertEquals(expResult, result);
    }

    // =========== equals() =========== 
    @Test
    public void testEqualsWhenTrue() {
        Object obj = new Player(PlayerColor.BLACK);
        Player instance = new Player(PlayerColor.BLACK);
        boolean result = instance.equals(obj);
        assertTrue(result);
    }

    @Test
    public void testEqualsWhenFalse() {
        Object obj = new Player(PlayerColor.BLACK);
        Player instance = new Player(PlayerColor.WHITE);
        boolean result = instance.equals(obj);
        assertFalse(result);
    }

}
