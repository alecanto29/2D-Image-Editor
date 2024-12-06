package ch.supsi.os.frontend.model;

import ch.supsi.backend.application.ImageController;
import ch.supsi.backend.domain.PixelModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ImageModelFTest {
    private ImageModelF model;
    private ImageController mockImageController;

    @BeforeEach
    void setUp() {
        // Mock del controller
        mockImageController = mock(ImageController.class);

        // Stub del metodo getInstance per restituire il mock
        Mockito.mockStatic(ImageController.class);
        when(ImageController.getInstance()).thenReturn(mockImageController);

        // Inizializzazione del modello
        model = ImageModelF.getInstance();
    }

    @Test
    void testImageAbstraction() {
        String filePath = "path/to/image.jpg";

        // Testa il metodo ImageAbstraction
        model.ImageAbstraction(filePath);

        // Verifica che il metodo ImageAbstraction del controller sia stato chiamato con il parametro corretto
        verify(mockImageController, times(1)).ImageAbstraction(filePath);
    }

    @Test
    void testGetImage() {
        // Stub del metodo getImage del controller
        PixelModel[][] mockPixels = new PixelModel[2][2];
        when(mockImageController.getImage()).thenReturn(mockPixels);

        // Testa il metodo getImage
        PixelModel[][] result = model.getImage();

        // Verifica che il metodo getImage del controller sia stato chiamato e che restituisca il risultato atteso
        verify(mockImageController, times(1)).getImage();
        assertEquals(mockPixels, result);
    }

    @Test
    void testGetExtensions() {
        // Stub del metodo getExtensions del controller
        List<String> mockExtensions = Arrays.asList("jpg", "png", "bmp");
        when(mockImageController.getExtensions()).thenReturn(mockExtensions);

        // Testa il metodo getExtensions
        List<String> result = model.getExtensions();

        // Verifica che il metodo getExtensions del controller sia stato chiamato e che restituisca il risultato atteso
        verify(mockImageController, times(1)).getExtensions();
        assertEquals(mockExtensions, result);
    }

    @Test
    void testGetImagePath() {
        // Stub del metodo getImagePath del controller
        String mockPath = "path/to/image.jpg";
        when(mockImageController.getImagePath()).thenReturn(mockPath);

        // Testa il metodo getImagePath
        String result = model.getImagePath();

        // Verifica che il metodo getImagePath del controller sia stato chiamato e che restituisca il risultato atteso
        verify(mockImageController, times(1)).getImagePath();
        assertEquals(mockPath, result);
    }

    @Test
    void testSaveImage() {
        String exportPath = "path/to/export/image.jpg";

        // Testa il metodo saveImage
        model.saveImage(exportPath);

        // Verifica che il metodo saveImage del controller sia stato chiamato con il parametro corretto
        verify(mockImageController, times(1)).saveImage(exportPath);
    }
}
