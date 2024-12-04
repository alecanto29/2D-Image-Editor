package ch.supsi.backend.application;

import ch.supsi.backend.domain.PipelineModelBackInterface;
import ch.supsi.backend.domain.PixelModel;
import ch.supsi.backend.service.transformation.AvTransformationInterface;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PipelineControllerBackTest {

    private PipelineControllerBack pipelineController;
    private PipelineModelBackInterface mockPipelineModel;
    private AvTransformationControllerBack mockAvTransformationController;
    private ImageControllerBack mockImageController;

    @BeforeEach
    void setUp() throws Exception {
        // Mocking dependencies
        mockPipelineModel = mock(PipelineModelBackInterface.class);
        mockAvTransformationController = mock(AvTransformationControllerBack.class);
        mockImageController = mock(ImageControllerBack.class);

        // Resetting the singleton instance
        var myselfField = PipelineControllerBack.class.getDeclaredField("myself");
        myselfField.setAccessible(true);
        myselfField.set(null, null);

        // Creating a new instance of PipelineControllerBack
        pipelineController = new PipelineControllerBack();

        // Injecting mocks using reflection
        var pipelineModelField = PipelineControllerBack.class.getDeclaredField("pipelineModel");
        pipelineModelField.setAccessible(true);
        pipelineModelField.set(pipelineController, mockPipelineModel);

        var avTransformationControllerField = PipelineControllerBack.class.getDeclaredField("avTransformationControllerBack");
        avTransformationControllerField.setAccessible(true);
        avTransformationControllerField.set(pipelineController, mockAvTransformationController);

        var imageControllerField = PipelineControllerBack.class.getDeclaredField("imageControllerBack");
        imageControllerField.setAccessible(true);
        imageControllerField.set(pipelineController, mockImageController);
    }

    @Test
    void testGetInstance() {
        // Act: Ottenere due istanze usando il metodo getInstance
        PipelineControllerBack firstInstance = PipelineControllerBack.getInstance();
        PipelineControllerBack secondInstance = PipelineControllerBack.getInstance();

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
