package ch.supsi.backend.domain;

import ch.supsi.backend.dataAccess.ExstensionsIO.IOinterface;
import ch.supsi.backend.dataAccess.ImageIO;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ImageModelTest {

    private ImageModel imageModel;
    private ImageIO mockImageIO;
    private LogModel mockLogModel;

    @BeforeEach
    void setUp() {
        mockImageIO = mock(ImageIO.class);
        mockLogModel = mock(LogModel.class);

        // Mocking singleton dependencies
        ImageIO.setInstance(mockImageIO); // Metodo per settare un mock nell'istanza di ImageIO
        LogModel.setInstance(mockLogModel); // Metodo per settare un mock nell'istanza di LogModel

        // Inizializza la classe da testare
        imageModel = new ImageModel();
    }

    @AfterEach
    void tearDown() {
        ImageIO.setInstance(null);
        LogModel.setInstance(null);
    }


    @Test
    void testGetInstance() {
        // Verifica che il metodo restituisca sempre la stessa istanza
        ImageModel instance1 = ImageModel.getInstance();
        ImageModel instance2 = ImageModel.getInstance();
        assertSame(instance1, instance2);
    }

    @Test
    void testGetExtensions() throws Exception {
        // Mock delle dipendenze
        ImageIO mockedImageIO = Mockito.mock(ImageIO.class);
        IOinterface mockedIOInterface = Mockito.mock(IOinterface.class);

        Mockito.when(mockedImageIO.getIoClasses()).thenReturn(Set.of(mockedIOInterface.getClass()));
        Mockito.when(mockedIOInterface.getFormat()).thenReturn("jpg");

        ImageIO.setInstance(mockedImageIO);

        // Test
        ImageModel model = ImageModel.getInstance();
        List<String> extensions = model.getExtensions();

        // Verifica
        assertNotNull(extensions);
        assertFalse(extensions.contains("jpg")); //il jpg non è supportato
    }


    @Test
    void testGetExtensionsWithException() throws Exception {
        // Configura il mock per lanciare un'eccezione
        when(mockImageIO.getIoClasses()).thenThrow(new RuntimeException("Errore"));

        // Verifica che il metodo gestisca l'eccezione e restituisca una lista vuota
        List<String> extensions = imageModel.getExtensions();
        assertTrue(extensions.isEmpty());
    }

    @Test
    void testGetImagePath() {
        // Arrange: Configura il mock per restituire una matrice valida
        PixelModel[][] mockPixelMatrix = new PixelModel[10][10];
        when(mockImageIO.load("testPath")).thenReturn(mockPixelMatrix);

        // Act: Chiama il metodo per impostare la matrice di pixel
        imageModel.setPixelMatrix("testPath");

        // Assert: Verifica che il percorso dell'immagine sia stato impostato correttamente
        assertEquals("testPath", imageModel.getImagePath());
    }

    @Test
    void testSaveImageWithSupportedFormat() {
        // Configura il mock
        IOinterface mockedIOInterface = mock(IOinterface.class);

        // Simula che "ppm" sia supportato
        when(mockImageIO.getIdentifiedClass("ppm")).thenReturn(mockedIOInterface);
        doNothing().when(mockedIOInterface).save(eq("image.ppm"), any(PixelModel[][].class));

        // Configura l'oggetto sotto test
        PixelModel[][] pixelMatrix = new PixelModel[10][10];
        imageModel.updatePixelMatrix(pixelMatrix);

        // Esegui il metodo
        imageModel.saveImage("image.ppm");

        // Verifica che il metodo `save` sia stato chiamato una volta
        verify(mockedIOInterface, times(1)).save(eq("image.ppm"), eq(pixelMatrix));
    }


    @Test
    void testSaveImageWithUnsupportedFormat() {
        // Mock delle dipendenze
        ImageIO mockedImageIO = Mockito.mock(ImageIO.class);
        LogModel mockedLogModel = Mockito.mock(LogModel.class);

        Mockito.when(mockedImageIO.getIdentifiedClass("xyz")).thenReturn(null);
        ImageIO.setInstance(mockedImageIO);
        LogModel.setInstance(mockedLogModel);

        // Configura l'oggetto sotto test
        ImageModel model = ImageModel.getInstance();

        // Test ed eccezione attesa
        Exception exception = assertThrows(IllegalArgumentException.class, () -> model.saveImage("image.xyz"));
        assertEquals("Formato non supportato: xyz", exception.getMessage());

        // Verifica che il log sia stato aggiornato
        Mockito.verify(mockedLogModel).addMessage("Formato non supportato!xyz");
    }


    @Test
    void testSetPixelMatrix() {
        // Mock del caricamento
        PixelModel[][] mockPixelMatrix = new PixelModel[10][10];
        when(mockImageIO.load("testPath")).thenReturn(mockPixelMatrix);

        // Esegui il metodo
        imageModel.setPixelMatrix("testPath");

        // Verifica
        assertEquals("testPath", imageModel.getImagePath());
        assertArrayEquals(mockPixelMatrix, imageModel.getPixelMatrix());
    }

    @Test
    void testGetPixelMatrix() {
        // Creiamo una matrice di pixel mockata
        PixelModel[][] mockPixelMatrix = new PixelModel[10][10];

        // Configuriamo il comportamento di mockImageIO
        when(mockImageIO.load("testPath")).thenReturn(mockPixelMatrix);

        // Eseguiamo il metodo setPixelMatrix per impostare la matrice
        imageModel.setPixelMatrix("testPath");

        // Eseguiamo il test
        PixelModel[][] returnedPixelMatrix = imageModel.getPixelMatrix();

        // Verifica che la matrice di pixel restituita sia la stessa di quella impostata
        assertNotNull(returnedPixelMatrix, "La matrice di pixel non dovrebbe essere null.");
        assertArrayEquals(mockPixelMatrix, returnedPixelMatrix, "La matrice di pixel restituita non corrisponde a quella impostata.");
    }


    @Test
    void testUpdatePixelMatrix() {
        PixelModel[][] newPixelMatrix = new PixelModel[5][5];
        imageModel.updatePixelMatrix(newPixelMatrix);

        assertArrayEquals(newPixelMatrix, imageModel.getPixelMatrix());
    }
}
