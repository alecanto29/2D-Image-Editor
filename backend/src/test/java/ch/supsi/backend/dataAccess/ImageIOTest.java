package ch.supsi.backend.dataAccess;

import ch.supsi.backend.dataAccess.ExstensionsIO.IOinterface;
import ch.supsi.backend.domain.PixelModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.reflections.Reflections;

import java.io.File;
import java.io.PrintWriter;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ImageIOTest {

    private ImageIO imageIO;

    @BeforeEach
    void setUp() {
        // Reinizializza l'istanza singleton
        ImageIO.setInstance(null);
        imageIO = ImageIO.getInstance();
    }

    @Test
    void testSingletonInstance() {
        ImageIO instance1 = ImageIO.getInstance();
        ImageIO instance2 = ImageIO.getInstance();

        assertSame(instance1, instance2, "Il metodo getInstance dovrebbe restituire sempre la stessa istanza.");
    }

    @Test
    void testPopulateIOClasses() {
        // Usa una Reflection vera per verificare le classi IO rilevate
        Reflections reflections = new Reflections("ch.supsi.backend.dataAccess.ExstensionsIO");
        Set<Class<? extends IOinterface>> expectedClasses = reflections.getSubTypesOf(IOinterface.class);

        Set<Class<? extends IOinterface>> ioClasses = imageIO.getIoClasses();

        assertEquals(expectedClasses, ioClasses, "Le classi IO rilevate dovrebbero corrispondere a quelle attese.");
    }

    @Test
    void testReadMagicNumberValidFile() throws Exception {
        // Crea un file temporaneo con un magic number valido
        File tempFile = File.createTempFile("test", ".pgm");
        try (PrintWriter writer = new PrintWriter(tempFile)) {
            writer.println("P2");
            writer.println("10 10");
            writer.println("255");
        }

        String magicNumber = imageIO.readMagicNumber(tempFile.getAbsolutePath());
        assertEquals("P2", magicNumber, "Il magic number letto dovrebbe corrispondere a quello del file.");

        tempFile.deleteOnExit();
    }

    @Test
    void testReadMagicNumberInvalidFile() throws Exception {
        // Crea un file temporaneo senza un magic number valido
        File tempFile = File.createTempFile("test", ".txt");
        try (PrintWriter writer = new PrintWriter(tempFile)) {
            writer.println("INVALID");
        }

        String magicNumber = imageIO.readMagicNumber(tempFile.getAbsolutePath());
        assertNull(magicNumber, "Il magic number dovrebbe essere null per un file non valido.");

        tempFile.deleteOnExit();
    }

    @Test
    void testGetIdentifiedClassValid() {
        // Spy dell'istanza di ImageIO
        ImageIO spyImageIO = Mockito.spy(ImageIO.getInstance());

        // Mocka un'implementazione di IOinterface
        IOinterface mockIOInterface = Mockito.mock(IOinterface.class);

        // Configura il mock per restituire un valore valido
        when(mockIOInterface.getMagicNumber()).thenReturn("P2");

        // Mock del metodo populateIOClasses per evitare la scansione reale delle classi
        Set<Class<? extends IOinterface>> mockClasses = new HashSet<>();
        mockClasses.add(mockIOInterface.getClass());

        // Inietta le classi mockate nel set di ImageIO
        doReturn(mockClasses).when(spyImageIO).getIoClasses();

        // Usa lo spy invece dell'istanza originale
        IOinterface result = spyImageIO.getIdentifiedClass("P2");

        // Verifica che il risultato non sia null
        assertNotNull(result, "La classe identificata non dovrebbe essere null per un magic number valido.");
    }

    @Test
    void testGetIdentifiedClassInvalid() {
        // Spy sull'istanza di ImageIO
        ImageIO spyImageIO = Mockito.spy(ImageIO.getInstance());

        // Mock del metodo getIoClasses per evitare la scansione reale delle classi
        Set<Class<? extends IOinterface>> mockClasses = new HashSet<>();
        doReturn(mockClasses).when(spyImageIO).getIoClasses();

        // Usa lo spy per chiamare il metodo
        IOinterface result = spyImageIO.getIdentifiedClass("INVALID");

        // Verifica che il risultato sia null per un magic number non valido
        assertNull(result, "La classe identificata dovrebbe essere null per un magic number non valido.");
    }

    @Test
    void testReadMagicNumberNonexistentFile() {
        String invalidPath = "nonexistent_file.pgm";
        String magicNumber = imageIO.readMagicNumber(invalidPath);

        assertNull(magicNumber, "Il magic number dovrebbe essere null per un file inesistente.");
    }




    @Test
    void testLoadValidFile() throws Exception {
        // Spy dell'istanza di ImageIO
        ImageIO spyImageIO = Mockito.spy(imageIO);

        // Crea un mock per IOinterface
        IOinterface mockIOInterface = Mockito.mock(IOinterface.class);
        when(mockIOInterface.getMagicNumber()).thenReturn("P2");
        when(mockIOInterface.getMatrix(any(), eq(10), eq(10)))
                .thenReturn(new PixelModel[10][10]);

        // Mock del metodo getIoClasses per restituire la classe mockata
        Set<Class<? extends IOinterface>> mockClasses = new HashSet<>();
        mockClasses.add(mockIOInterface.getClass());

        // Inietta la lista di classi mockate nello spy di ImageIO
        doReturn(mockClasses).when(spyImageIO).getIoClasses();

        // Crea un file temporaneo valido
        File tempFile = File.createTempFile("test", ".pgm");
        try (PrintWriter writer = new PrintWriter(tempFile)) {
            writer.println("P2");       // Magic number corretto per il formato ASCII PGM
            writer.println("10 10");    // Dimensioni dell'immagine (10x10)
            writer.println("255");      // Valore massimo per il colore
            for (int i = 0; i < 100; i++) {
                writer.print("0 ");    // Scrive i pixel come valori (0-255)
            }
        }

        // Esegui il test chiamando il metodo load con il percorso del file temporaneo
        PixelModel[][] pixels = spyImageIO.load(tempFile.getAbsolutePath());

        // Verifica che la matrice di pixel non sia null
        assertNotNull(pixels, "La matrice di pixel non dovrebbe essere null per un file valido.");
        assertEquals(10, pixels.length, "La matrice di pixel dovrebbe avere l'altezza corretta.");
        assertEquals(10, pixels[0].length, "La matrice di pixel dovrebbe avere la larghezza corretta.");

        // Elimina il file temporaneo al termine
        tempFile.deleteOnExit();
    }



    @Test
    void testLoadInvalidFile() throws Exception {
        // Crea un file temporaneo senza un magic number valido
        File tempFile = File.createTempFile("test", ".txt");
        try (PrintWriter writer = new PrintWriter(tempFile)) {
            writer.println("INVALID");
        }

        PixelModel[][] pixels = imageIO.load(tempFile.getAbsolutePath());
        assertNull(pixels, "La matrice di pixel dovrebbe essere null per un file non valido.");

        tempFile.deleteOnExit();
    }
}
