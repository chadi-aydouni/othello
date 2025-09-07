package esi.atl.g43729.othello.model;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author Aydouni Chadi - 43729
 */
public class SquareTest {

    public SquareTest() {
    }

    // =========== getDisc() =========== 
    @Test
    public void testGetDisc() {
        Square instance = new Square();
        instance.put(new Disc(PlayerColor.BLACK));
        Disc expResult = new Disc(PlayerColor.BLACK);
        Disc result = instance.getDisc();
        assertEquals(expResult, result);
    }

    // =========== put() =========== 
    @Test(expected = IllegalStateException.class)
    public void testPutWhenSquareIsNotEmpty() {
        Disc disc = new Disc(PlayerColor.BLACK);
        Square instance = new Square();
        instance.put(new Disc(PlayerColor.BLACK));
        instance.put(disc);

    }

    @Test(expected = NullPointerException.class)
    public void testPutWhenDiscIsNull() {
        Disc disc = null;
        Square instance = new Square();
        instance.put(disc);
    }

    @Test
    public void testPutWhenSquareIsEmpty() {
        Disc disc = new Disc(PlayerColor.WHITE);
        Square instance = new Square();
        instance.put(disc);
        assertEquals(disc, instance.getDisc());
    }

    // =========== isFree() =========== 
    @Test
    public void testIsFreeWhenTrue() {
        Square instance = new Square();
        boolean result = instance.isFree();
        assertTrue(result);
    }

    @Test
    public void testIsFreeWhenFalse() {
        Square instance = new Square();
        instance.put(new Disc(PlayerColor.BLACK));
        boolean result = instance.isFree();
        assertFalse(result);
    }

    // =========== hasColor() =========== 
    @Test
    public void testHasColorWhenFree() {
        PlayerColor color = PlayerColor.BLACK;
        Square instance = new Square();
        boolean result = instance.hasColor(color);
        assertFalse(result);
    }

    @Test
    public void testHasColorWhenTrue() {
        PlayerColor color = PlayerColor.BLACK;
        Square instance = new Square();
        instance.put(new Disc(PlayerColor.BLACK));
        boolean result = instance.hasColor(color);
        assertTrue(result);
    }

    @Test
    public void testHasColorWhenFalse() {
        PlayerColor color = PlayerColor.BLACK;
        Square instance = new Square();
        instance.put(new Disc(PlayerColor.WHITE));
        boolean result = instance.hasColor(color);
        assertFalse(result);
    }

    // =========== flip() =========== 
    @Test
    public void testFlip() {
        Square instance = new Square();
        instance.put(new Disc(PlayerColor.BLACK));
        instance.flip();
        assertEquals(instance.getDisc().getColor(), PlayerColor.WHITE);
    }

    @Test(expected = IllegalStateException.class)
    public void testFlipWhenNoDiscs() {
        Square instance = new Square();
        instance.flip();
    }

    // =========== equals() =========== 
    @Test
    public void testEqualsWhenTrue() {
        Object obj = new Square();
        Square instance = new Square();
        boolean result = instance.equals(obj);
        assertTrue(result);
    }

    @Test
    public void testEqualsWhenFalse() {
        Object obj = new Square();
        Square instance = new Square();
        instance.put(new Disc(PlayerColor.BLACK));
        boolean result = instance.equals(obj);
        assertFalse(result);
    }
}
