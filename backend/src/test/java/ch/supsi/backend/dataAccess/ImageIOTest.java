package ch.supsi.backend.dataAccess;

import ch.supsi.backend.dataAccess.ExstensionsIO.IOinterface;
import ch.supsi.backend.domain.PixelModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.reflections.Reflections;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ImageIOTest {

    private ImageIO imageIO;

    @BeforeEach
    void setUp() {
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
        Set<Class<? extends IOinterface>> ioClasses = imageIO.getIoClasses();
        assertNotNull(ioClasses, "Il set di classi IO non dovrebbe essere null.");
        assertFalse(ioClasses.isEmpty(), "Il set di classi IO non dovrebbe essere vuoto.");
    }

    @Test
    void testReadMagicNumberValidFile() {
        String validImagePath = "src/main/resources/balloons.ascii - Copia.pgm"; // File di esempio con magic number "P2"
        String magicNumber = imageIO.readMagicNumber(validImagePath);

        assertEquals("P2", magicNumber, "Il magic number letto dovrebbe corrispondere a quello del file.");
    }

    @Test
    void testReadMagicNumberInvalidFile() {
        String invalidImagePath = "src/test/resources/invalid.txt"; // File di esempio senza magic number
        String magicNumber = imageIO.readMagicNumber(invalidImagePath);

        assertNull(magicNumber, "Il magic number dovrebbe essere null per un file non valido.");
    }

    @Test
    void testGetIdentifiedClassValid() {
        IOinterface mockIOInterface = Mockito.mock(IOinterface.class);
        when(mockIOInterface.getMagicNumber()).thenReturn("P2");

        // Mock del set di classi
        imageIO.getIoClasses().clear();
        imageIO.getIoClasses().add(mockIOInterface.getClass());

        IOinterface result = imageIO.getIdentifiedClass("P2");
        assertNotNull(result, "La classe identificata non dovrebbe essere null per un magic number valido.");
    }

    @Test
    void testGetIdentifiedClassInvalid() {
        IOinterface result = imageIO.getIdentifiedClass("p777");
        assertNull(result, "La classe identificata dovrebbe essere null per un magic number non valido.");
    }

    @Test
    void testLoadValidFile() {
        IOinterface mockIOInterface = Mockito.mock(IOinterface.class);
        when(mockIOInterface.getMagicNumber()).thenReturn("P2");
        when(mockIOInterface.getMatrix(any(), eq(10), eq(10)))
                .thenReturn(new PixelModel[10][10]);

        // Mock del set di classi
        imageIO.getIoClasses().clear();
        imageIO.getIoClasses().add(mockIOInterface.getClass());

        String validImagePath = "src/main/resources/balloons.ascii - Copia.pgm"; // File di esempio
        System.out.println("ciao" + imageIO.getIdentifiedClass(validImagePath));
        PixelModel[][] pixels = imageIO.load(validImagePath);

        assertNotNull(pixels, "La matrice di pixel non dovrebbe essere null per un file valido.");
        assertEquals(640, pixels.length, "La matrice di pixel dovrebbe avere l'altezza corretta.");
        assertEquals(480, pixels[0].length, "La matrice di pixel dovrebbe avere la larghezza corretta.");
    }

    @Test
    void testLoadInvalidFile() {
        String invalidImagePath = "src/test/resources/invalid.txt"; // File di esempio non valido
        PixelModel[][] pixels = imageIO.load(invalidImagePath);

        assertNull(pixels, "La matrice di pixel dovrebbe essere null per un file non valido.");
    }
}
