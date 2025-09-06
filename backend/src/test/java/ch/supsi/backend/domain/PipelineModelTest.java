package ch.supsi.backend.domain;

import ch.supsi.backend.domain.transformation.AvTransformationInterface;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PipelineModelTest {

    private PipelineModel pipelineModel;

    @BeforeEach
    void setUp() {
        // Reset dell'istanza Singleton prima di ogni test
        PipelineModel.getInstance().clearPipeline();
        pipelineModel = PipelineModel.getInstance();
    }

    @Test
    void testSingletonInstance() {
        // Verifica che venga restituita sempre la stessa istanza
        PipelineModel instance1 = PipelineModel.getInstance();
        PipelineModel instance2 = PipelineModel.getInstance();

        assertSame(instance1, instance2, "Le istanze di PipelineModel non corrispondono");
    }

    @Test
    void testAddTransformation() {
        // Mock di una trasformazione
        AvTransformationInterface mockTransformation = mock(AvTransformationInterface.class);

        pipelineModel.addTransformation(mockTransformation);

        List<String> transformationsNames = pipelineModel.getTransformationsNames();
        assertEquals(1, transformationsNames.size(), "Il numero di trasformazioni non è corretto");
    }

    @Test
    void testGetTransformationsNames() {
        // Mock di due trasformazioni con nomi diversi
        AvTransformationInterface mockTransformation1 = mock(AvTransformationInterface.class);
        AvTransformationInterface mockTransformation2 = mock(AvTransformationInterface.class);

        when(mockTransformation1.getName()).thenReturn("Trasformazione 1");
        when(mockTransformation2.getName()).thenReturn("Trasformazione 2");

        pipelineModel.addTransformation(mockTransformation1);
        pipelineModel.addTransformation(mockTransformation2);

        List<String> names = pipelineModel.getTransformationsNames();

        assertEquals(2, names.size(), "Il numero di nomi delle trasformazioni non è corretto");
        assertTrue(names.contains("Trasformazione 1"), "Il nome della trasformazione 1 non è presente");
        assertTrue(names.contains("Trasformazione 2"), "Il nome della trasformazione 2 non è presente");
    }

    @Test
    void testRunPipeline() {
        // Mock di una matrice di pixel
        PixelModel[][] mockImageMatrix = new PixelModel[2][2];

        // Mock di una trasformazione
        AvTransformationInterface mockTransformation = mock(AvTransformationInterface.class);
        when(mockTransformation.apply(mockImageMatrix)).thenReturn(mockImageMatrix);

        pipelineModel.addTransformation(mockTransformation);

        PixelModel[][] result = pipelineModel.runPipeline(mockImageMatrix);

        assertSame(mockImageMatrix, result, "La matrice risultante non corrisponde");
        verify(mockTransformation).apply(mockImageMatrix);
    }

    @Test
    void testClearPipeline() {
        // Mock di una trasformazione
        AvTransformationInterface mockTransformation = mock(AvTransformationInterface.class);

        pipelineModel.addTransformation(mockTransformation);
        pipelineModel.clearPipeline();

        List<String> transformationsNames = pipelineModel.getTransformationsNames();
        assertTrue(transformationsNames.isEmpty(), "La pipeline non è stata svuotata correttamente");
    }
}
