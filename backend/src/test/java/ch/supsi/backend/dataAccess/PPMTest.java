package ch.supsi.backend.dataAccess;

import ch.supsi.backend.dataAccess.ExstensionsIO.PPM;
import ch.supsi.backend.domain.PixelModel;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PPMTest {

    private File testFile;

    @BeforeEach
    public void setUp() throws Exception {
        File targetDir = new File("target/");
        if (!targetDir.exists()) {
            targetDir.mkdirs();
        }

        // Crea un file PPM di test
        testFile = File.createTempFile("frutta", ".ppm", new File("target/"));
        assertTrue(testFile.exists(), "Il file temporaneo non è stato creato!");

        try (PrintWriter writer = new PrintWriter(new FileWriter(testFile))) {
            writer.println("P3");             // Magic number
            writer.println("2 2");           // Larghezza e altezza
            writer.println("255");           // Valore massimo di colore
            writer.println("255 0 0  0 255 0");   // Prima riga di pixel (rosso, verde)
            writer.println("0 0 255  255 255 0"); // Seconda riga di pixel (blu, giallo)
        }


    }

    @AfterEach
    public void tearDown() {
        if (testFile != null && testFile.exists()) {
            testFile.delete();
        }
    }


    @Test
    public void testReadPPM() throws Exception {
        System.out.println("File path: " + testFile.getAbsolutePath());
        PPM ppm = new PPM();

        try (Scanner scanner = new Scanner(testFile)) {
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

    @Test
    public void testSavePPM() throws Exception {
        PPM ppm = new PPM();

        // Crea una matrice di pixel
        PixelModel[][] matrix = new PixelModel[2][2];
        matrix[0][0] = new PixelModel(255, 0, 0);   // Rosso
        matrix[0][1] = new PixelModel(0, 255, 0);   // Verde
        matrix[1][0] = new PixelModel(0, 0, 255);   // Blu
        matrix[1][1] = new PixelModel(255, 255, 0); // Giallo

        // Salva la matrice in un file
        File outputFile = File.createTempFile("fruttaOut", ".ppm");
        ppm.save(outputFile.getPath(), matrix);

        // Verifica che il file sia stato creato
        assertEquals(true, outputFile.exists(), "Il file PPM non è stato creato!");

        // Leggi il file salvato e confronta i dati
        try (Scanner scanner = new Scanner(outputFile)) {
            assertEquals("P3", scanner.nextLine(), "Magic number non corrisponde!");
            assertEquals("2 2", scanner.nextLine(), "Dimensioni non corrispondono!");
            assertEquals("255", scanner.nextLine(), "Valore massimo non corrisponde!");

            assertEquals(255, scanner.nextInt());
            assertEquals(0, scanner.nextInt());
            assertEquals(0, scanner.nextInt());

            assertEquals(0, scanner.nextInt());
            assertEquals(255, scanner.nextInt());
            assertEquals(0, scanner.nextInt());

            assertEquals(0, scanner.nextInt());
            assertEquals(0, scanner.nextInt());
            assertEquals(255, scanner.nextInt());

            assertEquals(255, scanner.nextInt());
            assertEquals(255, scanner.nextInt());
            assertEquals(0, scanner.nextInt());
        } finally {
            if (outputFile.exists()) {
                outputFile.delete();
            }
        }
    }
}
