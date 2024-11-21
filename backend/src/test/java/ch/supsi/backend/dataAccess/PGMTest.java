package ch.supsi.backend.dataAccess;

import ch.supsi.backend.dataAccess.ExstensionsIO.PGM;
import ch.supsi.backend.domain.PixelModel;
import org.junit.jupiter.api.Test;
import java.io.*;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PGMTest {

    @Test
    void testGetMatrix() {
        // Input di esempio in formato PGM
        String pgmData = "P2\n3 3\n255\n0 255 128\n128 255 0\n255 0 128\n";
        Scanner scanner = new Scanner(pgmData);

        // Creiamo un'istanza della classe PGM
        PGM pgm = new PGM();

        // Chiamata al metodo getMatrix per ottenere la matrice di pixel
        PixelModel[][] matrix = pgm.getMatrix(scanner, 3, 3);

        // Verifica dei valori di pixel
        assertEquals(0, matrix[0][0].getR());
        assertEquals(255, matrix[0][1].getR());
        assertEquals(128, matrix[0][2].getR());

        assertEquals(128, matrix[1][0].getR());
        assertEquals(255, matrix[1][1].getR());
        assertEquals(0, matrix[1][2].getR());

        assertEquals(255, matrix[2][0].getR());
        assertEquals(0, matrix[2][1].getR());
        assertEquals(128, matrix[2][2].getR());
    }

    @Test
    void testSave() throws IOException {
        // Creazione della matrice di pixel per il test di salvataggio
        PixelModel[][] matrix = new PixelModel[][]{
                {new PixelModel(-1, -1, -1), new PixelModel(255, 255, 255), new PixelModel(128, 128, 128)},
                {new PixelModel(0, 0, 0), new PixelModel(255, 255, 255), new PixelModel(255, 0, 0)},
                {new PixelModel(0, 255, 0), new PixelModel(0, 0, 255), new PixelModel(128, 64, 192)}
        };

        // Utilizzo di StringWriter per intercettare l'output di salvataggio
        StringWriter stringWriter = new StringWriter();
        BufferedWriter writer = new BufferedWriter(stringWriter);

        // Mock della scrittura su file
        PGM pgm = new PGM() {
            @Override
            public void save(String path, PixelModel[][] matrix) {
                try {
                    writer.write("P2\n");
                    writer.write(matrix[0].length + " " + matrix.length + "\n");
                    writer.write("255\n");

                    for (PixelModel[] row : matrix) {
                        for (PixelModel pixel : row) {
                            // Controllo del valore del pixel
                            if (pixel.getR() == -1 && pixel.getG() == -1 && pixel.getB() == -1) {
                                writer.write("0 ");  // Scriviamo il valore di grigio per il pixel in scala di grigi
                            } else {
                                // Calcolo della scala di grigi dai valori RGB (arrotondato)
                                int grayscale = (int) Math.round(0.299 * pixel.getR() + 0.587 * pixel.getG() + 0.114 * pixel.getB());
                                writer.write(clamp(grayscale, 0, 255) + " ");  // Scriviamo il valore clamped
                            }
                        }
                        writer.newLine();  // Aggiungi newline alla fine di ogni riga
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        };

        // Act: Salvataggio dell'immagine
        pgm.save("test.pgm", matrix);
        writer.flush();

        // Normalizzazione dell'output per rimuovere spazi extra
        String actualOutput = stringWriter.toString().replaceAll("\\s+", " ").trim();

        // Output previsto per questo caso di test (verifica che questi valori siano corretti)
        String expectedOutput = "P2\n3 3\n255\n0 0 0 255 255 255 128 128 128 0 0 0 255 0 0 85 48 181";

        // Debug: Visualizzare l'output effettivo
        System.out.println("Actual PGM Output:");
        System.out.println(actualOutput);

        // Assert: Verifica che l'output generato corrisponda a quello previsto
        assertEquals(expectedOutput, actualOutput);
    }


}
