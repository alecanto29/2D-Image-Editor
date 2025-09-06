package ch.supsi.backend.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PixelModelTest {

    @Test
    void testConstructorRGB() {
        PixelModel pixel = new PixelModel(100, 150, 200);

        assertEquals(100, pixel.getR(), "Il valore del rosso non è corretto");
        assertEquals(150, pixel.getG(), "Il valore del verde non è corretto");
        assertEquals(200, pixel.getB(), "Il valore del blu non è corretto");
    }

    @Test
    void testConstructorGrayscale() {
        PixelModel pixel = new PixelModel(128);

        assertEquals(128, pixel.getR(), "Il valore del rosso non è corretto per la scala di grigi");
        assertEquals(128, pixel.getG(), "Il valore del verde non è corretto per la scala di grigi");
        assertEquals(128, pixel.getB(), "Il valore del blu non è corretto per la scala di grigi");
    }

    @Test
    void testClampingRGB() {
        PixelModel pixel = new PixelModel(-50, 300, 150);

        assertEquals(0, pixel.getR(), "Il valore del rosso non è stato clampato correttamente");
        assertEquals(255, pixel.getG(), "Il valore del verde non è stato clampato correttamente");
        assertEquals(150, pixel.getB(), "Il valore del blu non è stato clampato correttamente");
    }

    @Test
    void testToString() {
        PixelModel pixel = new PixelModel(50, 100, 150);
        String expected = "R: 50 G: 100 B: 150";

        assertEquals(expected, pixel.toString(), "La rappresentazione toString non è corretta");
    }
}
