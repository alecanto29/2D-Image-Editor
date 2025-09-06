package ch.supsi.backend.application;

import ch.supsi.backend.domain.PipelineModelInterface;
import ch.supsi.backend.domain.PixelModel;
import ch.supsi.backend.domain.transformation.AvTransformationInterface;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PipelineControllerTest {

    private PipelineController pipelineController;
    private PipelineModelInterface mockPipelineModel;
    private TransformationsController mockAvTransformationController;
    private ImageController mockImageController;

    @BeforeEach
    void setUp() throws Exception {
        // Mocking dependencies
        mockPipelineModel = mock(PipelineModelInterface.class);
        mockAvTransformationController = mock(TransformationsController.class);
        mockImageController = mock(ImageController.class);

        // Resetting the singleton instance
        var myselfField = PipelineController.class.getDeclaredField("myself");
        myselfField.setAccessible(true);
        myselfField.set(null, null);

        // Creating a new instance of PipelineController
        pipelineController = new PipelineController();

        // Injecting mocks using reflection
        var pipelineModelField = PipelineController.class.getDeclaredField("pipelineModel");
        pipelineModelField.setAccessible(true);
        pipelineModelField.set(pipelineController, mockPipelineModel);

        var avTransformationControllerField = PipelineController.class.getDeclaredField("transformationsController");
        avTransformationControllerField.setAccessible(true);
        avTransformationControllerField.set(pipelineController, mockAvTransformationController);

        var imageControllerField = PipelineController.class.getDeclaredField("imageController");
        imageControllerField.setAccessible(true);
        imageControllerField.set(pipelineController, mockImageController);
    }

    @Test
    void testGetInstance() {
        // Act: Ottenere due istanze usando il metodo getInstance
        PipelineController firstInstance = PipelineController.getInstance();
        PipelineController secondInstance = PipelineController.getInstance();

        // Assert: Le due istanze devono essere identiche (singleton)
        assertNotNull(firstInstance, "L'istanza non dovrebbe essere null");
        assertNotNull(secondInstance, "L'istanza non dovrebbe essere null");
        assertSame(firstInstance, secondInstance, "getInstance dovrebbe restituire sempre la stessa istanza");
    }

    @Test
    void testGetNames() {
        // Arrange
        List<String> mockNames = List.of("Transformation1", "Transformation2");
        when(mockPipelineModel.getTransformationsNames()).thenReturn(mockNames);

        // Act
        List<String> result = pipelineController.getTransformationNames();

        // Assert
        assertNotNull(result);
        assertEquals(mockNames, result);
        verify(mockPipelineModel, times(1)).getTransformationsNames();
    }

    @Test
    void testAddTransformation() {
        // Arrange
        AvTransformationInterface mockTransformation = mock(AvTransformationInterface.class);
        when(mockTransformation.getId()).thenReturn("MockTransformation");

        when(mockAvTransformationController.getTransformations()).thenReturn(List.of(mockTransformation));

        // Act
        pipelineController.addTransformation("MockTransformation");

        // Assert
        verify(mockPipelineModel, times(1)).addTransformation(mockTransformation);
    }

    @Test
    void testClearPipeline() {
        // Act
        pipelineController.clearPipeline();

        // Assert
        verify(mockPipelineModel, times(1)).clearPipeline();
    }

    @Test
    void testRunPipeline() {
        // Arrange
        PixelModel[][] mockImage = new PixelModel[2][2];
        PixelModel[][] transformedImage = new PixelModel[2][2];
        when(mockImageController.getImage()).thenReturn(mockImage);
        when(mockPipelineModel.runPipeline(mockImage)).thenReturn(transformedImage);

        // Act
        pipelineController.runPipeline();

        // Assert
        verify(mockImageController, times(1)).getImage();
        verify(mockPipelineModel, times(1)).runPipeline(mockImage);
        verify(mockImageController, times(1)).setNewMatrix(transformedImage);
    }
}
