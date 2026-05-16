package micropolisj.engine;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.Test;

class CityValueObjectsTest {

    @Test
    void cityLocationSupportsEqualityHashCodeAndString() {
        CityLocation a = new CityLocation(4, 7);
        CityLocation b = new CityLocation(4, 7);
        CityLocation c = new CityLocation(4, 8);

        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
        assertNotEquals(a, c);
        assertFalse(a.equals("(4,7)"));
        assertEquals("(4,7)", a.toString());
    }

    @Test
    void cityDimensionSupportsEqualityHashCodeAndString() {
        CityDimension a = new CityDimension(32, 24);
        CityDimension b = new CityDimension(32, 24);
        CityDimension c = new CityDimension(24, 32);

        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
        assertNotEquals(a, c);
        assertFalse(a.equals("32x24"));
        assertEquals("32x24", a.toString());
    }

    @Test
    void cityRectSupportsEqualityAndString() {
        CityRect a = new CityRect(1, 2, 3, 4);
        CityRect b = new CityRect(1, 2, 3, 4);
        CityRect c = new CityRect(1, 2, 4, 3);

        assertEquals(a, b);
        assertNotEquals(a, c);
        assertFalse(a.equals("[1,2,3x4]"));
        assertEquals("[1,2,3x4]", a.toString());
    }
}
