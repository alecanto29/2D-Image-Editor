package ch.supsi.os.frontend.model;

import ch.supsi.backend.application.PipelineControllerBack;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

import java.util.ArrayList;
import java.util.List;

import static org.mockito.Mockito.*;

public class PipelineModelFrontTest {

    private PipelineModelFront pipelineModelFront;
    private PipelineControllerBack pipelineControllerBackMock;
    private MockedStatic<PipelineControllerBack> mockedStatic;

    @BeforeEach
    public void setUp() {
        // Crea il mock del PipelineControllerBack
        pipelineControllerBackMock = mock(PipelineControllerBack.class);

        // Mock del metodo statico getInstance
        mockedStatic = Mockito.mockStatic(PipelineControllerBack.class);

        // Configura il comportamento del metodo statico
        mockedStatic.when(PipelineControllerBack::getInstance).thenReturn(pipelineControllerBackMock);

        // Crea l'istanza di PipelineModelFront
        pipelineModelFront = PipelineModelFront.getInstance();
    }

    @Test
    public void testAddTransformation() {
        String id = "transformation1";

        // Chiamata al metodo da testare
        pipelineModelFront.addTransformation(id);

        // Verifica che il metodo addTransformation di PipelineControllerBack sia stato invocato
        verify(pipelineControllerBackMock, times(1)).addTransformation(id);
    }

    @Test
    public void testClearPipeline() {
        // Chiamata al metodo da testare
        pipelineModelFront.clearPipeline();

        // Verifica che il metodo clearPipeline di PipelineControllerBack sia stato invocato
        verify(pipelineControllerBackMock, times(1)).clearPipeline();
    }

    @Test
    public void testTransformationsInPipeline() {
        // Definisci un comportamento del mock
        List<String> mockTransformations = new ArrayList<>();
        mockTransformations.add("transformation1");
        mockTransformations.add("transformation2");
        when(pipelineControllerBackMock.getTransformationNames()).thenReturn(mockTransformations);

        // Chiamata al metodo da testare
        List<String> result = pipelineModelFront.transformationsInPipeline();

        // Verifica che il metodo getTransformationNames di PipelineControllerBack sia stato invocato
        verify(pipelineControllerBackMock, times(1)).getTransformationNames();

        // Verifica che il risultato sia corretto
        assert (result.size() == 2);
        assert (result.contains("transformation1"));
        assert (result.contains("transformation2"));
    }

    @Test
    public void testRunPipeline() {
        // Chiamata al metodo da testare
        pipelineModelFront.runPipeline();

        // Verifica che il metodo runPipeline di PipelineControllerBack sia stato invocato
        verify(pipelineControllerBackMock, times(1)).runPipeline();
    }
}
