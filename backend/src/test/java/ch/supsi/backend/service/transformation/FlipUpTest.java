package ch.supsi.backend.service.transformation;

import ch.supsi.backend.application.TranslationController;
import ch.supsi.backend.domain.PixelModel;
import ch.supsi.backend.domain.transformation.FlipUp;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class FlipUpTest {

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
            when(mockController.translate("transformation.flipUp")).thenReturn("Flip Up");

            FlipUp flipUp = new FlipUp();
            PixelModel[][] flippedMatrix = flipUp.apply(matrix);

            // Verifica che le righe siano invertite
            assertEquals(matrix[1][0].getR(), flippedMatrix[0][0].getR());
            assertEquals(matrix[1][1].getR(), flippedMatrix[0][1].getR());
            assertEquals(matrix[0][0].getR(), flippedMatrix[1][0].getR());
            assertEquals(matrix[0][1].getR(), flippedMatrix[1][1].getR());
        }
    }

    @Test
    void testGetId() {
        // Act
        FlipUp flipUp1 = new FlipUp();
        FlipUp flipUp2 = new FlipUp();

        String id1 = flipUp1.getId();
        String id2 = flipUp2.getId();

        // Assert
        assertNotNull(id1, "L'ID non dovrebbe essere null");
        assertNotNull(id2, "L'ID non dovrebbe essere null");
        assertNotEquals(id1, id2, "Ogni istanza dovrebbe avere un ID unico");
    }

    @Test
    void testGetName() {
        try (MockedStatic<TranslationController> mockedStatic = mockStatic(TranslationController.class)) {
            mockedStatic.when(TranslationController::getInstance).thenReturn(mockController);
            when(mockController.translate("transformation.flipUp")).thenReturn("Flip Up");

            FlipUp flipUp = new FlipUp();
            assertEquals("Flip Up", flipUp.getName());
        }
    }
}
