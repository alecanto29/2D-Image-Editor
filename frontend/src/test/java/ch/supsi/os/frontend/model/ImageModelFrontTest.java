package ch.supsi.os.frontend.model;

import ch.supsi.backend.application.ImageControllerBack;
import ch.supsi.backend.domain.PixelModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ImageModelFrontTest {
    private ImageModelFront model;
    private ImageControllerBack mockImageControllerBack;

    @BeforeEach
    void setUp() {
        // Mock del controller
        mockImageControllerBack = mock(ImageControllerBack.class);

        // Stub del metodo getInstance per restituire il mock
        Mockito.mockStatic(ImageControllerBack.class);
        when(ImageControllerBack.getInstance()).thenReturn(mockImageControllerBack);

        // Inizializzazione del modello
        model = ImageModelFront.getInstance();
    }

    @Test
    void testImageAbstraction() {
        String filePath = "path/to/image.jpg";

        // Testa il metodo ImageAbstraction
        model.ImageAbstraction(filePath);

        // Verifica che il metodo ImageAbstraction del controller sia stato chiamato con il parametro corretto
        verify(mockImageControllerBack, times(1)).ImageAbstraction(filePath);
    }

    @Test
    void testGetImage() {
        // Stub del metodo getImage del controller
        PixelModel[][] mockPixels = new PixelModel[2][2];
        when(mockImageControllerBack.getImage()).thenReturn(mockPixels);

        // Testa il metodo getImage
        PixelModel[][] result = model.getImage();

        // Verifica che il metodo getImage del controller sia stato chiamato e che restituisca il risultato atteso
        verify(mockImageControllerBack, times(1)).getImage();
        assertEquals(mockPixels, result);
    }

    @Test
    void testGetExtensions() {
        // Stub del metodo getExtensions del controller
        List<String> mockExtensions = Arrays.asList("jpg", "png", "bmp");
        when(mockImageControllerBack.getExtensions()).thenReturn(mockExtensions);

        // Testa il metodo getExtensions
        List<String> result = model.getExtensions();

        // Verifica che il metodo getExtensions del controller sia stato chiamato e che restituisca il risultato atteso
        verify(mockImageControllerBack, times(1)).getExtensions();
        assertEquals(mockExtensions, result);
    }

    @Test
    void testGetImagePath() {
        // Stub del metodo getImagePath del controller
        String mockPath = "path/to/image.jpg";
        when(mockImageControllerBack.getImagePath()).thenReturn(mockPath);

        // Testa il metodo getImagePath
        String result = model.getImagePath();

        // Verifica che il metodo getImagePath del controller sia stato chiamato e che restituisca il risultato atteso
        verify(mockImageControllerBack, times(1)).getImagePath();
        assertEquals(mockPath, result);
    }

    @Test
    void testSaveImage() {
        String exportPath = "path/to/export/image.jpg";

        // Testa il metodo saveImage
        model.saveImage(exportPath);

        // Verifica che il metodo saveImage del controller sia stato chiamato con il parametro corretto
        verify(mockImageControllerBack, times(1)).saveImage(exportPath);
    }
}
