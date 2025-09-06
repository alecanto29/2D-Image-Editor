package ch.supsi.backend.service.transformation;

import ch.supsi.backend.application.TranslationController;
import ch.supsi.backend.domain.PixelModel;
import ch.supsi.backend.domain.transformation.RotateTransformation;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class RotateTransformationTest {

    private TranslationController mockController;

    @BeforeEach
    void setUp() {
        mockController = mock(TranslationController.class);
    }

    @Test
    void testApply() {
        // Creazione della matrice di input 2x2
        PixelModel[][] matrix = new PixelModel[2][2];
        matrix[0][0] = new PixelModel(0, 0, 0);       // Pixel in alto a sinistra
        matrix[0][1] = new PixelModel(255, 255, 255); // Pixel in alto a destra
        matrix[1][0] = new PixelModel(128, 128, 128); // Pixel in basso a sinistra
        matrix[1][1] = new PixelModel(64, 64, 64);   // Pixel in basso a destra

        // Creazione dell'oggetto RotateTransformation
        RotateTransformation rotateTransformation = new RotateTransformation();

        // Applicazione della rotazione
        PixelModel[][] rotatedMatrix = rotateTransformation.apply(matrix);

        // Verifica che la matrice sia ruotata correttamente
        assertEquals(128, rotatedMatrix[0][0].getR()); // Pixel in basso a sinistra va in alto a sinistra
        assertEquals(0, rotatedMatrix[0][1].getR());   // Pixel in alto a sinistra va in alto a destra
        assertEquals(64, rotatedMatrix[1][0].getR());  // Pixel in basso a destra va in basso a sinistra
        assertEquals(255, rotatedMatrix[1][1].getR()); // Pixel in alto a destra va in basso a destra
    }

    @Test
    void testGetId() {
        // Act
        RotateTransformation rot1 = new RotateTransformation();
        RotateTransformation rot2 = new RotateTransformation();

        String id1 = rot1.getId();
        String id2 = rot2.getId();

        // Assert
        assertNotNull(id1, "L'ID non dovrebbe essere null");
        assertNotNull(id2, "L'ID non dovrebbe essere null");
        assertNotEquals(id1, id2, "Ogni istanza dovrebbe avere un ID unico");
    }

    @Test
    void testGetName() {
        try (MockedStatic<TranslationController> mockedStatic = mockStatic(TranslationController.class)) {
            mockedStatic.when(TranslationController::getInstance).thenReturn(mockController);
            when(mockController.translate("transformation.rotate")).thenReturn("Rotate Transformation");

            RotateTransformation rotateTransformation = new RotateTransformation();
            assertEquals("Rotate Transformation", rotateTransformation.getName());
        }
    }
}
