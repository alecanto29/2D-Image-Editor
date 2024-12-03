package ch.supsi.os.frontend.controller;

import ch.supsi.os.frontend.model.PipelineModelFront;
import ch.supsi.os.frontend.model.TranslationService;
import ch.supsi.os.frontend.view.PipelineView;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;

import static org.mockito.Mockito.*;

class AvTransformationControllerTest {

    private AvTransformationController controller;
    private PipelineModelFront pipelineMock; // Cambiato a PipelineModelFront
    private PipelineView pipelineViewMock;
    private TranslationService translationServiceMock;
    private LogControllerFront logControllerMock;

    @BeforeEach
    void setUp() {
        pipelineMock = mock(PipelineModelFront.class); // Mock PipelineModelFront
        logControllerMock = mock(LogControllerFront.class);
        translationServiceMock = mock(TranslationService.class);
        pipelineViewMock = mock(PipelineView.class);

        // Mock static methods for singleton instances
        try (MockedStatic<PipelineModelFront> pipelineStaticMock = mockStatic(PipelineModelFront.class);
             MockedStatic<LogControllerFront> logControllerStaticMock = mockStatic(LogControllerFront.class);
             MockedStatic<TranslationService> translationServiceStaticMock = mockStatic(TranslationService.class);
             MockedStatic<PipelineView> pipelineViewStaticMock = mockStatic(PipelineView.class)) {

            pipelineStaticMock.when(PipelineModelFront::getInstance).thenReturn(pipelineMock);
            logControllerStaticMock.when(LogControllerFront::getInstance).thenReturn(logControllerMock);
            translationServiceStaticMock.when(TranslationService::getInstance).thenReturn(translationServiceMock);
            pipelineViewStaticMock.when(PipelineView::getInstance).thenReturn(pipelineViewMock);

            // Create controller with mocked dependencies
            controller = new AvTransformationController();
        }
    }

    @Test
    void testAddTrasformation() {
        String id = "testId";
        String transformation = "testTransformation";

        // Define behavior of mocks
        when(translationServiceMock.translate("log.transformation")).thenReturn("Transformation: ");

        // Call method under test
        controller.addTrasformation(id, transformation);

        // Verify interactions
        verify(logControllerMock).addMessageToModel("Transformation: " + transformation);
        verify(pipelineMock).addTransformation(id);
        verify(pipelineViewMock).update();
    }
}
