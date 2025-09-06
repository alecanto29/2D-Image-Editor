package ch.supsi.backend.service.transformation;

import ch.supsi.backend.application.TranslationController;
import ch.supsi.backend.domain.PixelModel;
import ch.supsi.backend.domain.transformation.FlipSide;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class FlipSideTest {

    private TranslationController mockController;

    @BeforeEach
    void setUp() {
        mockController = mock(TranslationController.class);
    }

    @Test
    void testApply() {
        PixelModel[][] matrix = new PixelModel[2][2];
        matrix[0][0] = new PixelModel(0, 0, 0);
        matrix[0][1] = new PixelModel(255, 255, 255);
        matrix[1][0] = new PixelModel(128, 128, 128);
        matrix[1][1] = new PixelModel(64, 64, 64);

        try (MockedStatic<TranslationController> mockedStatic = mockStatic(TranslationController.class)) {
            mockedStatic.when(TranslationController::getInstance).thenReturn(mockController);
            when(mockController.translate("transformation.flipSide")).thenReturn("Flip Side");

            FlipSide flipSide = new FlipSide();
            PixelModel[][] flippedMatrix = flipSide.apply(matrix);

            // Verifica che le colonne siano invertite
            assertEquals(matrix[0][1].getR(), flippedMatrix[0][0].getR());
            assertEquals(matrix[0][0].getR(), flippedMatrix[0][1].getR());
            assertEquals(matrix[1][1].getR(), flippedMatrix[1][0].getR());
            assertEquals(matrix[1][0].getR(), flippedMatrix[1][1].getR());
        }
    }

    @Test
    void testGetId() {
        // Act
        FlipSide flipSide1 = new FlipSide();
        FlipSide flipSide2 = new FlipSide();

        String id1 = flipSide1.getId();
        String id2 = flipSide2.getId();

        // Assert
        assertNotNull(id1, "L'ID non dovrebbe essere null");
        assertNotNull(id2, "L'ID non dovrebbe essere null");
        assertNotEquals(id1, id2, "Ogni istanza dovrebbe avere un ID unico");
    }

    @Test
    void testGetName() {
        try (MockedStatic<TranslationController> mockedStatic = mockStatic(TranslationController.class)) {
            mockedStatic.when(TranslationController::getInstance).thenReturn(mockController);
            when(mockController.translate("transformation.flipSide")).thenReturn("Flip Side");

            FlipSide flipSide = new FlipSide();
            assertEquals("Flip Side", flipSide.getName());
        }
    }
}
