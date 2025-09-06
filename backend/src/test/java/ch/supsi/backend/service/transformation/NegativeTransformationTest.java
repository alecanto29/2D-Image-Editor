package ch.supsi.backend.service.transformation;

import ch.supsi.backend.application.TranslationController;
import ch.supsi.backend.domain.PixelModel;
import ch.supsi.backend.domain.transformation.NegativeTransformation;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class NegativeTransformationTest {

    private TranslationController mockController;

    @BeforeEach
    void setUp() {
        mockController = mock(TranslationController.class);
    }

    @Test
    void testApply() {
        PixelModel[][] matrix = new PixelModel[2][2];
        matrix[0][0] = new PixelModel(0, 0, 0);  // Black
        matrix[0][1] = new PixelModel(255, 255, 255);  // White
        matrix[1][0] = new PixelModel(128, 128, 128);  // Gray
        matrix[1][1] = new PixelModel(64, 64, 64);  // Dark gray

        try (MockedStatic<TranslationController> mockedStatic = mockStatic(TranslationController.class)) {
            mockedStatic.when(TranslationController::getInstance).thenReturn(mockController);
            when(mockController.translate("transformation.negative")).thenReturn("Negative Transformation");

            NegativeTransformation negativeTransformation = new NegativeTransformation();
            PixelModel[][] negativeMatrix = negativeTransformation.apply(matrix);

            // Verifica che i valori RGB siano invertiti
            assertEquals(255, negativeMatrix[0][0].getR());  // Black -> White
            assertEquals(0, negativeMatrix[0][1].getR());    // White -> Black
            assertEquals(127, negativeMatrix[1][0].getR());  // Gray -> Dark gray
            assertEquals(191, negativeMatrix[1][1].getR());  // Dark gray -> Light gray
        }
    }

    @Test
    void testGetId() {
        // Act
        NegativeTransformation neg1 = new NegativeTransformation();
        NegativeTransformation neg2 = new NegativeTransformation();

        String id1 = neg1.getId();
        String id2 = neg2.getId();

        // Assert
        assertNotNull(id1, "L'ID non dovrebbe essere null");
        assertNotNull(id2, "L'ID non dovrebbe essere null");
        assertNotEquals(id1, id2, "Ogni istanza dovrebbe avere un ID unico");
    }

    @Test
    void testGetName() {
        try (MockedStatic<TranslationController> mockedStatic = mockStatic(TranslationController.class)) {
            mockedStatic.when(TranslationController::getInstance).thenReturn(mockController);
            when(mockController.translate("transformation.negative")).thenReturn("Negative Transformation");

            NegativeTransformation negativeTransformation = new NegativeTransformation();
            assertEquals("Negative Transformation", negativeTransformation.getName());
        }
    }
}
