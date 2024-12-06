package ch.supsi.os.frontend.model;

import ch.supsi.backend.application.PipelineController;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

import java.util.ArrayList;
import java.util.List;

import static org.mockito.Mockito.*;

public class PipelineModelFTest {

    private PipelineModelF pipelineModelF;
    private PipelineController pipelineControllerMock;
    private MockedStatic<PipelineController> mockedStatic;

    @BeforeEach
    public void setUp() {
        // Crea il mock del PipelineControllerF
        pipelineControllerMock = mock(PipelineController.class);

        // Mock del metodo statico getInstance
        mockedStatic = Mockito.mockStatic(PipelineController.class);

        // Configura il comportamento del metodo statico
        mockedStatic.when(PipelineController::getInstance).thenReturn(pipelineControllerMock);

        // Crea l'istanza di PipelineModelF
        pipelineModelF = PipelineModelF.getInstance();
    }

    @Test
    public void testAddTransformation() {
        String id = "transformation1";

        // Chiamata al metodo da testare
        pipelineModelF.addTransformation(id);

        // Verifica che il metodo addTransformation di PipelineControllerF sia stato invocato
        verify(pipelineControllerMock, times(1)).addTransformation(id);
    }

    @Test
    public void testClearPipeline() {
        // Chiamata al metodo da testare
        pipelineModelF.clearPipeline();

        // Verifica che il metodo clearPipeline di PipelineControllerF sia stato invocato
        verify(pipelineControllerMock, times(1)).clearPipeline();
    }

    @Test
    public void testTransformationsInPipeline() {
        // Definisci un comportamento del mock
        List<String> mockTransformations = new ArrayList<>();
        mockTransformations.add("transformation1");
        mockTransformations.add("transformation2");
        when(pipelineControllerMock.getTransformationNames()).thenReturn(mockTransformations);

        // Chiamata al metodo da testare
        List<String> result = pipelineModelF.transformationsInPipeline();

        // Verifica che il metodo getTransformationNames di PipelineControllerF sia stato invocato
        verify(pipelineControllerMock, times(1)).getTransformationNames();

        // Verifica che il risultato sia corretto
        assert (result.size() == 2);
        assert (result.contains("transformation1"));
        assert (result.contains("transformation2"));
    }

    @Test
    public void testRunPipeline() {
        // Chiamata al metodo da testare
        pipelineModelF.runPipeline();

        // Verifica che il metodo runPipeline di PipelineControllerF sia stato invocato
        verify(pipelineControllerMock, times(1)).runPipeline();
    }
}
