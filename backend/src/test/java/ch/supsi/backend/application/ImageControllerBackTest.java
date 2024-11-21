package ch.supsi.backend.application;


import ch.supsi.backend.domain.ImageModelBackInterface;
import ch.supsi.backend.domain.PixelModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ImageControllerBackTest {

    private ImageControllerBack imageController;
    private ImageModelBackInterface mockImageModel;

    @BeforeEach
    void setUp() throws Exception {
        // Mocking the ImageModelBackInterface
        mockImageModel = mock(ImageModelBackInterface.class);

        // Using Reflection to inject the mock instance into ImageControllerBack
        Field myselfField = ImageControllerBack.class.getDeclaredField("myself");
        myselfField.setAccessible(true);
        myselfField.set(null, null); // Reset the singleton instance

        Field imageModelBackField = ImageControllerBack.class.getDeclaredField("imageModelBack");
        imageModelBackField.setAccessible(true);

        // Creating a new instance of ImageControllerBack with mocked dependency
        imageController = new ImageControllerBack();
        imageModelBackField.set(imageController, mockImageModel);
    }

    @Test
    void testGetImage() {
        PixelModel[][] mockMatrix = new PixelModel[2][2];
        when(mockImageModel.getPixelMatrix()).thenReturn(mockMatrix);

        PixelModel[][] result = imageController.getImage();

        assertNotNull(result);
        assertEquals(mockMatrix, result);
        verify(mockImageModel, times(1)).getPixelMatrix();
    }

    @Test
    void testGetImagePath() {
        String mockPath = "/mock/path/image.png";
        when(mockImageModel.getImagePath()).thenReturn(mockPath);

        String result = imageController.getImagePath();

        assertEquals(mockPath, result);
        verify(mockImageModel, times(1)).getImagePath();
    }

    @Test
    void testGetExtensions() {
        List<String> mockExtensions = List.of("png", "jpg", "jpeg");
        when(mockImageModel.getExtensions()).thenReturn(mockExtensions);

        List<String> result = imageController.getExtensions();

        assertNotNull(result);
        assertEquals(mockExtensions, result);
        verify(mockImageModel, times(1)).getExtensions();
    }

    @Test
    void testSaveImage() {
        String exportPath = "/mock/export/path/image.png";

        imageController.saveImage(exportPath);

        verify(mockImageModel, times(1)).saveImage(exportPath);
    }

    @Test
    void testImageAbstraction() {
        String path = "/mock/path/image.png";

        imageController.ImageAbstraction(path);

        verify(mockImageModel, times(1)).setPixelMatrix(path);
    }

    @Test
    void testSetNewMatrix() {
        PixelModel[][] newMatrix = new PixelModel[3][3];

        imageController.setNewMatrix(newMatrix);

        verify(mockImageModel, times(1)).updatePixelMatrix(newMatrix);
    }
}
