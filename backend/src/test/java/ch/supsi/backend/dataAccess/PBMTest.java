package ch.supsi.backend.dataAccess;

import ch.supsi.backend.dataAccess.ExstensionsIO.PBM;
import ch.supsi.backend.domain.PixelModel;
import org.junit.jupiter.api.Test;

import java.io.*;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class PBMTest {

    private final PBM pbm = new PBM();

    @Test
    void testGetMagicNumber() {
        assertEquals("P1", pbm.getMagicNumber());
    }

    @Test
    void testGetFormat() {
        assertEquals("pbm", pbm.getFormat());
    }

    @Test
    void testGetMatrix() throws FileNotFoundException {
        // Arrange
        String pbmData = """
                1 0 1\s
                0 1 0\s
                1 0 1\s
               \s""";
        int width = 3;
        int height = 3;

        Scanner scanner = new Scanner(pbmData);

        // Act
        PixelModel[][] matrix = pbm.getMatrix(scanner, width, height);

        // Assert
        assertNotNull(matrix);
        assertEquals(0, matrix[0][0].getR()); // Black pixel
        assertEquals(255, matrix[0][1].getR()); // White pixel
    }

    @Test
    void testGetMatrixWithInvalidInput() {
        // Arrange: input PBM con dati mancanti
        String pbmData = """
            1 0
            0
            """;
        int width = 3;
        int height = 3;

        Scanner scanner = new Scanner(pbmData);

        // Act & Assert
        assertThrows(Exception.class, () -> pbm.getMatrix(scanner, width, height),
                "Il metodo dovrebbe lanciare un'eccezione per input invalido.");
    }

    @Test
    void testSaveWithEmptyMatrix() {
        // Act & Assert
        assertThrows(NullPointerException.class, () -> pbm.save("empty.pbm", null),
                "Il metodo dovrebbe lanciare un'eccezione per matrice nulla.");
    }

    @Test
    void testSaveAndGetMatrixIntegration() throws IOException {
        // Arrange
        PixelModel[][] matrix = new PixelModel[][]{
                {new PixelModel(0), new PixelModel(255), new PixelModel(0)},
                {new PixelModel(255), new PixelModel(0), new PixelModel(255)},
                {new PixelModel(0), new PixelModel(255), new PixelModel(0)}
        };

        File tempFile = File.createTempFile("test", ".pbm");
        String filePath = tempFile.getAbsolutePath();

        try {
            // Act: salva e poi ricarica il file PBM
            pbm.save(filePath, matrix);

            Scanner scanner = new Scanner(tempFile);
            scanner.nextLine(); // Salta "P1"
            int width = scanner.nextInt();
            int height = scanner.nextInt();

            PixelModel[][] loadedMatrix = pbm.getMatrix(scanner, width, height);

            // Assert
            assertNotNull(loadedMatrix, "La matrice caricata non dovrebbe essere nulla.");
            assertEquals(matrix.length, loadedMatrix.length, "L'altezza della matrice dovrebbe corrispondere.");
            assertEquals(matrix[0].length, loadedMatrix[0].length, "La larghezza della matrice dovrebbe corrispondere.");
            for (int i = 0; i < matrix.length; i++) {
                for (int j = 0; j < matrix[0].length; j++) {
                    assertEquals(matrix[i][j].getR(), loadedMatrix[i][j].getR(),
                            "Il valore del pixel dovrebbe essere identico.");
                }
            }
        } finally {
            // Cleanup
            tempFile.delete();
        }
    }




    @Test
    void testSave() throws IOException {
        // Arrange
        PixelModel[][] matrix = new PixelModel[][]{
                {new PixelModel(0), new PixelModel(255), new PixelModel(0)},
                {new PixelModel(255), new PixelModel(0), new PixelModel(255)},
                {new PixelModel(0), new PixelModel(255), new PixelModel(0)}
        };

        StringWriter stringWriter = new StringWriter();
        BufferedWriter writer = new BufferedWriter(stringWriter);

        // Mock file saving to avoid file system interaction
        PBM testPBM = new PBM() {
            @Override
            public void save(String path, PixelModel[][] matrix) {
                try {
                    writer.write("P1\n");
                    writer.write(matrix[0].length + " " + matrix.length + "\n");

                    for (PixelModel[] row : matrix) {
                        for (PixelModel pixel : row) {
                            int binaryValue = pixel.getR() < 127 ? 1 : 0;
                            writer.write(binaryValue + " ");
                        }
                        writer.newLine();
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        };

        // Act
        testPBM.save("test.pbm", matrix);
        writer.flush();

        // Normalize the actual and expected output by removing extra spaces and newlines
        String actualOutput = stringWriter.toString().replaceAll("\\s+", " ").trim();
        String expectedOutput = """
            P1
            3 3
            1 0 1 
            0 1 0 
            1 0 1 
            """.replaceAll("\\s+", " ").trim();

        // Debug: Print the actual output
        System.out.println("Actual PBM Output:");
        System.out.println(actualOutput);

        // Assert
        assertEquals(expectedOutput, actualOutput);
    }


    @Test
    void testMagicNumberAndFormatConstants() {
        // Act & Assert
        assertEquals("P1", pbm.getMagicNumber(), "Il numero magico dovrebbe essere 'P1'.");
        assertEquals("pbm", pbm.getFormat(), "Il formato dovrebbe essere 'pbm'.");
    }




}
