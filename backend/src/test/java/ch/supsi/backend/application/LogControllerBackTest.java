package ch.supsi.backend.application;

import ch.supsi.backend.domain.LogModelBack;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class LogControllerBackTest {

    private LogControllerBack logController;
    private LogModelBack mockLogModel;

    @BeforeEach
    void setUp() throws Exception {
        // Mocking LogModelBack
        mockLogModel = mock(LogModelBack.class);

        // Using Reflection to reset the singleton instance
        var myselfField = LogControllerBack.class.getDeclaredField("myself");
        myselfField.setAccessible(true);
        myselfField.set(null, null);

        // Creating a new instance of LogControllerBack
        logController = new LogControllerBack();

        // Injecting the mock into the controller
        var logModelField = LogControllerBack.class.getDeclaredField("logModelBack");
        logModelField.setAccessible(true);
        logModelField.set(logController, mockLogModel);
    }

    @Test
    void testGetInstance() {
        // Act: Ottenere due istanze usando il metodo getInstance
        LogControllerBack firstInstance = LogControllerBack.getInstance();
        LogControllerBack secondInstance = LogControllerBack.getInstance();

        // Assert: Le due istanze devono essere identiche (singleton)
        assertNotNull(firstInstance, "L'istanza non dovrebbe essere null");
        assertNotNull(secondInstance, "L'istanza non dovrebbe essere null");
        assertSame(firstInstance, secondInstance, "getInstance dovrebbe restituire sempre la stessa istanza");
    }

    @Test
    void testAddMessage() {
        // Arrange
        String testMessage = "This is a log message";

        // Act
        logController.addMessage(testMessage);

        // Assert
        verify(mockLogModel, times(1)).addMessage(contains(testMessage));
    }

    @Test
    void testGetMessagesList() {
        // Arrange
        List<String> mockMessages = List.of(
                "[21-11-2024 14:30:45] First message",
                "[21-11-2024 14:35:20] Second message"
        );
        when(mockLogModel.getMessagesList()).thenReturn(new ArrayList<>(mockMessages));

        // Act
        ArrayList<String> result = logController.getMessagesList();

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals(mockMessages, result);
        verify(mockLogModel, times(1)).getMessagesList();
    }
}
