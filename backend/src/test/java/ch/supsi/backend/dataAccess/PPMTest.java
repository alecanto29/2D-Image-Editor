package ch.supsi.backend.dataAccess;

import ch.supsi.backend.dataAccess.ExstensionsIO.PPM;
import ch.supsi.backend.domain.PixelModel;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.InputStream;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PPMTest {

    @Test
    public void testReadPPM() throws Exception {
        // Carica il file dalle risorse
        InputStream resourceStream = getClass().getClassLoader().getResourceAsStream("frutta.ppm");
        if (resourceStream == null) {
            throw new IllegalStateException("Il file 'frutta.ppm' non è stato trovato nelle risorse!");
        }

        PPM ppm = new PPM();

        try (Scanner scanner = new Scanner(resourceStream)) {
            // Leggi il magic number
            String magicNumber = scanner.nextLine();
            assertEquals("P3", magicNumber, "Magic number non corrisponde!");

            // Leggi larghezza e altezza
            int width = scanner.nextInt();
            int height = scanner.nextInt();
            assertEquals(2, width, "Larghezza non corretta!");
            assertEquals(2, height, "Altezza non corretta!");

            // Usa getMatrix per leggere i dati
            PixelModel[][] matrix = ppm.getMatrix(scanner, width, height);

            // Verifica i valori dei pixel
            assertEquals(255, matrix[0][0].getR());
            assertEquals(0, matrix[0][0].getG());
            assertEquals(0, matrix[0][0].getB());

            assertEquals(0, matrix[0][1].getR());
            assertEquals(255, matrix[0][1].getG());
            assertEquals(0, matrix[0][1].getB());

            assertEquals(0, matrix[1][0].getR());
            assertEquals(0, matrix[1][0].getG());
            assertEquals(255, matrix[1][0].getB());

            assertEquals(255, matrix[1][1].getR());
            assertEquals(255, matrix[1][1].getG());
            assertEquals(0, matrix[1][1].getB());
        }
    }
}
