package ch.supsi.backend.dataAccess;

import ch.supsi.backend.dataAccess.ExstensionsIO.PGM;
import ch.supsi.backend.domain.PixelModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class PGMTest {
    private PGM pgm;

    @BeforeEach
    void setUp() {
        pgm = new PGM();
    }

    @Test
    void testReadPGM() throws IOException {
        String testFilePath = "src/test/resources/balloons.ppm";
        createTestPGMFile(testFilePath);

        try (Scanner scanner = new Scanner(new File(testFilePath))) {
            int width = 4;
            int height = 4;

            // Lettura della matrice
            PixelModel[][] matrix = pgm.getMatrix(scanner, width, height);

            // Verifica che la matrice non sia null
            assertNotNull(matrix);

            // Verifica dei valori letti
            int[][] expectedGrayscaleValues = {
                    {0, 50, 100, 150},
                    {50, 100, 150, 200},
                    {100, 150, 200, 255},
                    {150, 200, 255, 0}
            };

            for (int i = 0; i < height; i++) {
                for (int j = 0; j < width; j++) {
                    int expectedGray = expectedGrayscaleValues[i][j];
                    PixelModel pixel = matrix[i][j];

                    // Verifica che i tre valori RGB siano uguali (scala di grigi)
                    assertEquals(expectedGray, pixel.getR(), "Il valore rosso non corrisponde");
                    assertEquals(expectedGray, pixel.getG(), "Il valore verde non corrisponde");
                    assertEquals(expectedGray, pixel.getB(), "Il valore blu non corrisponde");
                }
            }
        } finally {
            // Pulizia: elimina il file di test
            new File(testFilePath).delete();
        }
    }

    @Test
    void testWritePGM() {
        String outputFilePath = "output_test_image.pgm";

        // Creazione di una matrice di test
        int width = 4;
        int height = 4;
        PixelModel[][] matrix = new PixelModel[height][width];
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                int grayValue = (i + j) * 30;
                matrix[i][j] = new PixelModel(grayValue);
            }
        }

        // Salvataggio del file PGM
        pgm.save(outputFilePath, matrix);

        // Verifica che il file sia stato creato
        File outputFile = new File(outputFilePath);
        assertTrue(outputFile.exists(), "Il file PGM non è stato creato");

        // Verifica del contenuto del file
        try (Scanner scanner = new Scanner(outputFile)) {
            assertEquals("P2", scanner.nextLine(), "Il magic number non corrisponde");
            assertEquals("4 4", scanner.nextLine(), "La dimensione dell'immagine non corrisponde");
            assertEquals("255", scanner.nextLine(), "Il valore massimo di grigio non corrisponde");

            int[][] expectedGrayscaleValues = {
                    {0, 30, 60, 90},
                    {30, 60, 90, 120},
                    {60, 90, 120, 150},
                    {90, 120, 150, 180}
            };

            for (int i = 0; i < height; i++) {
                for (int j = 0; j < width; j++) {
                    int expectedGray = expectedGrayscaleValues[i][j];
                    assertEquals(expectedGray, scanner.nextInt(), "Il valore del pixel non corrisponde");
                }
            }
        } catch (IOException e) {
            fail("Errore nella lettura del file salvato: " + e.getMessage());
        } finally {
            // Pulizia: elimina il file di test
            outputFile.delete();
        }
    }

    // Metodo di utilità per creare un file PGM di test
    private void createTestPGMFile(String path) throws IOException {
        String pgmContent = """
                255
                0 50 100 150
                50 100 150 200
                100 150 200 255
                150 200 255 0
                """;

        try (FileWriter writer = new FileWriter(path)) {
            writer.write(pgmContent);
        }
    }
}
