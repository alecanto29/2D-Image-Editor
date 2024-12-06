package ch.supsi.os.frontend.model;

import ch.supsi.backend.application.LogController;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.junit.jupiter.api.AfterEach;
import org.mockito.MockedStatic;

import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class LogModelFTest {
    private LogModelF model;
    private LogController mockLogController;
    private MockedStatic<LogController> mockedStatic;

    @BeforeEach
    void setUp() {
        // Mock statico di LogController
        mockedStatic = Mockito.mockStatic(LogController.class);
        mockLogController = mock(LogController.class);
        mockedStatic.when(LogController::getInstance).thenReturn(mockLogController);

        // Inizializzazione del modello
        model = LogModelF.getInstance();
    }

    @AfterEach
    void tearDown() {
        // Chiude il mock statico
        mockedStatic.close();
    }

    @Test
    void testAddMessage() {
        String message = "This is a test log message.";
        model.addMessage(message);
        verify(mockLogController, times(1)).addMessage(message);
    }

    @Test
    void testGetMessagesList() {
        ArrayList<String> mockMessages = new ArrayList<>(Arrays.asList("Log1", "Log2", "Log3"));
        when(mockLogController.getMessagesList()).thenReturn(mockMessages);

        ArrayList<String> result = model.getMessagesList();
        verify(mockLogController, times(1)).getMessagesList();
        assertEquals(mockMessages, result);
    }
}
