package ch.supsi.os.frontend.model;

import ch.supsi.backend.application.LogControllerBack;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.junit.jupiter.api.AfterEach;
import org.mockito.MockedStatic;

import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class LogModelTest {
    private LogModel model;
    private LogControllerBack mockLogControllerBack;
    private MockedStatic<LogControllerBack> mockedStatic;

    @BeforeEach
    void setUp() {
        // Mock statico di LogControllerBack
        mockedStatic = Mockito.mockStatic(LogControllerBack.class);
        mockLogControllerBack = mock(LogControllerBack.class);
        mockedStatic.when(LogControllerBack::getInstance).thenReturn(mockLogControllerBack);

        // Inizializzazione del modello
        model = LogModel.getInstance();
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
        verify(mockLogControllerBack, times(1)).addMessage(message);
    }

    @Test
    void testGetMessagesList() {
        ArrayList<String> mockMessages = new ArrayList<>(Arrays.asList("Log1", "Log2", "Log3"));
        when(mockLogControllerBack.getMessagesList()).thenReturn(mockMessages);

        ArrayList<String> result = model.getMessagesList();
        verify(mockLogControllerBack, times(1)).getMessagesList();
        assertEquals(mockMessages, result);
    }
}
