package esi.atl.g43729.othello.model;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author Aydouni Chadi - 43729
 */
public class PlayerColorTest {

    public PlayerColorTest() {
    }

    // =========== values() =========== 
    @Test
    public void testValues() {
        PlayerColor[] expResult = {PlayerColor.BLACK, PlayerColor.WHITE};
        PlayerColor[] result = PlayerColor.values();
        assertArrayEquals(expResult, result);
    }

    // =========== valueOf() =========== 
    @Test
    public void testValueOfBlack() {
        String name = "BLACK";
        PlayerColor expResult = PlayerColor.BLACK;
        PlayerColor result = PlayerColor.valueOf(name);
        assertEquals(expResult, result);
    }

    @Test
    public void testValueOfWhite() {
        String name = "WHITE";
        PlayerColor expResult = PlayerColor.WHITE;
        PlayerColor result = PlayerColor.valueOf(name);
        assertEquals(expResult, result);
    }

}
