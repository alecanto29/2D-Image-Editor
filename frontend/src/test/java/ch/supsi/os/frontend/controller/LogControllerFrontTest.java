package ch.supsi.os.frontend.controller;

import ch.supsi.os.frontend.model.LogModelInterface;
import ch.supsi.os.frontend.view.UncontrolledFxView;
import javafx.application.Platform;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.lang.reflect.Field;
import java.util.concurrent.CountDownLatch;

import static org.mockito.Mockito.*;

class LogControllerFrontTest {

    @Mock
    private UncontrolledFxView mockLogView;

    @Mock
    private LogModelInterface mockLogModel;

    @BeforeAll
    static void initToolkit() throws Exception {
        // Start JavaFX toolkit in a thread-safe way
        CountDownLatch latch = new CountDownLatch(1);
        Platform.startup(latch::countDown);
        latch.await(); // Wait for JavaFX initialization
    }

    @BeforeEach
    void setUp() throws Exception {
        MockitoAnnotations.openMocks(this);

        // Get the singleton instance
        LogControllerFront logController = LogControllerFront.getInstance();

        // Use reflection to inject mocks into the singleton instance
        Field logViewField = LogControllerFront.class.getDeclaredField("logView");
        logViewField.setAccessible(true);
        logViewField.set(logController, mockLogView);

        Field logModelField = LogControllerFront.class.getDeclaredField("logModel");
        logModelField.setAccessible(true);
        logModelField.set(logController, mockLogModel);
    }

    @Test
    void testAddMessageToModel() {
        String testMessage = "Test log message";

        // Get the singleton instance
        LogControllerFront logController = LogControllerFront.getInstance();

        // Call the method under test
        logController.addMessageToModel(testMessage);

        // Verify interactions
        verify(mockLogModel).addMessage(testMessage);
        verify(mockLogView).update();
    }
}
