package esi.atl.g43729.othello.model;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author Aydouni Chadi - 43729
 */
public class DiscTest {

    public DiscTest() {
    }

    // =========== getColor() =========== 
    @Test
    public void testGetColor() {
        Disc instance = new Disc(PlayerColor.BLACK);
        PlayerColor expResult = PlayerColor.BLACK;
        PlayerColor result = instance.getColor();
        assertEquals(expResult, result);
    }

    // =========== flip() =========== 
    @Test
    public void testFlipBlackToWhite() {
        Disc instance = new Disc(PlayerColor.BLACK);
        instance.flip();
        PlayerColor result = PlayerColor.WHITE;
        assertEquals(instance.getColor(), result);
    }

    @Test
    public void testFlipWhiteToBlack() {
        Disc instance = new Disc(PlayerColor.WHITE);
        instance.flip();
        PlayerColor result = PlayerColor.BLACK;
        assertEquals(instance.getColor(), result);
    }

    @Test
    public void testFlipDoubleSwitch() {
        Disc instance = new Disc(PlayerColor.BLACK);
        instance.flip();
        instance.flip();
        PlayerColor result = PlayerColor.BLACK;
        assertEquals(instance.getColor(), result);
    }

    // =========== equals() =========== 
    @Test
    public void testEqualsWhenTrue() {
        Object obj = new Disc(PlayerColor.BLACK);
        Disc instance = new Disc(PlayerColor.BLACK);;
        boolean result = instance.equals(obj);
        assertTrue(result);
    }

    @Test
    public void testEqualsWhenFalse() {
        Object obj = new Disc(PlayerColor.BLACK);
        Disc instance = new Disc(PlayerColor.WHITE);;
        boolean result = instance.equals(obj);
        assertFalse(result);
    }

}
