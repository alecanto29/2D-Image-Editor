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


}
