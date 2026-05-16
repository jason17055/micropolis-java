package micropolisj.gui;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.awt.Color;

import org.junit.jupiter.api.Test;

class ColorParserTest {

    @Test
    void parsesHexColorFormat() {
        Color color = ColorParser.parseColor("#12AB34");

        assertEquals(0x12, color.getRed());
        assertEquals(0xAB, color.getGreen());
        assertEquals(0x34, color.getBlue());
        assertEquals(255, color.getAlpha());
    }

    @Test
    void parsesRgbaColorFormatAndComputesAlpha() {
        Color color = ColorParser.parseColor("rgba(10,20,30,0.5)");

        assertEquals(10, color.getRed());
        assertEquals(20, color.getGreen());
        assertEquals(30, color.getBlue());
        assertEquals(128, color.getAlpha());
    }

    @Test
    void capsAlphaAt255ForLargeValues() {
        Color color = ColorParser.parseColor("rgba(1,2,3,1.2)");

        assertEquals(255, color.getAlpha());
    }

    @Test
    void rejectsUnsupportedColorFormat() {
        assertThrows(Error.class, () -> ColorParser.parseColor("rgb(10,20,30)"));
    }
}
