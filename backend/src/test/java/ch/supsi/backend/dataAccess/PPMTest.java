package ch.supsi.backend.dataAccess;


import ch.supsi.backend.dataAccess.ExstensionsIO.PPM;
import ch.supsi.backend.domain.PixelModel;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Scanner;

public class PPMTest {

    @Test
    void testGetMatrix() {
        // Esempio di input in formato PPM (P3)
        String ppmData = "P3\n3 3\n255\n255 0 0 0 255 0 0 0 255\n0 255 0 255 0 0 255 255 255\n";

        // Usa un Scanner per leggere i dati di input
        Scanner scanner = new Scanner(ppmData);

        // Crea un'istanza della classe PPM
        PPM ppm = new PPM();

        // Leggi e ignora magic number (P3)
        String magicNumber = scanner.nextLine();
        assertEquals("P3", magicNumber); // Verifica che il magic number sia "P3"

        // Leggi le dimensioni dell'immagine (width e height)
        int width = scanner.nextInt();
        int height = scanner.nextInt();

        // Leggi il valore massimo di colore (maxVal), che però non viene utilizzato
        int maxVal = scanner.nextInt();

        // Assicurati di consumare la riga vuota che segue (può essere una riga vuota dopo i dati di maxVal)
        scanner.nextLine(); // Consuma la fine di riga dopo maxVal

        // Chiamata al metodo getMatrix per ottenere la matrice di pixel
        PixelModel[][] matrix = ppm.getMatrix(scanner, width, height);

        // Verifica che i valori siano corretti
        assertEquals(255, matrix[0][0].getR());
        assertEquals(0, matrix[0][0].getG());
        assertEquals(0, matrix[0][0].getB());

        assertEquals(0, matrix[0][1].getR());
        assertEquals(255, matrix[0][1].getG());
        assertEquals(0, matrix[0][1].getB());

        assertEquals(0, matrix[0][2].getR());
        assertEquals(0, matrix[0][2].getG());
        assertEquals(255, matrix[0][2].getB());

        assertEquals(0, matrix[1][0].getR());
        assertEquals(255, matrix[1][0].getG());
        assertEquals(0, matrix[1][0].getB());

        assertEquals(255, matrix[1][1].getR());
        assertEquals(0, matrix[1][1].getG());
        assertEquals(0, matrix[1][1].getB());

        assertEquals(255, matrix[2][0].getR());
        assertEquals(255, matrix[2][0].getG());
        assertEquals(255, matrix[2][0].getB());
    }


    @Test
    void testSave() throws IOException, IOException {
        // Esempio di matrice di pixel
        PixelModel[][] matrix = new PixelModel[3][3];
        matrix[0][0] = new PixelModel(255, 0, 0);  // Rosso
        matrix[0][1] = new PixelModel(0, 255, 0);  // Verde
        matrix[0][2] = new PixelModel(0, 0, 255);  // Blu
        matrix[1][0] = new PixelModel(0, 255, 0);  // Verde
        matrix[1][1] = new PixelModel(255, 0, 0);  // Rosso
        matrix[1][2] = new PixelModel(255, 0, 0);  // Rosso
        matrix[2][0] = new PixelModel(255, 255, 255); // Bianco
        matrix[2][1] = new PixelModel(255, 255, 255); // Bianco
        matrix[2][2] = new PixelModel(255, 255, 255); // Bianco

        // Crea una classe PPM
        PPM ppm = new PPM();

        // Salva l'immagine in un file temporaneo
        String filePath = "test.ppm";
        ppm.save(filePath, matrix);

        // Verifica che il file sia stato creato
        File file = new File(filePath);
        assertTrue(file.exists());

        // Leggi il contenuto del file e verificare che sia corretto
        String content = new String(Files.readAllBytes(Paths.get(filePath)));

        // Contenuto atteso del file
        String expectedContent = "P3\n3 3\n255\n255 0 0 0 255 0 0 0 255 \n0 255 0 255 0 0 255 255 255 \n";

        // Confronta il contenuto del file con l'output atteso
        assertTrue(content.contains(expectedContent));

        // Rimuovi il file di test
        Files.delete(Paths.get(filePath));
    }
}
