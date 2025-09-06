package ch.supsi.backend.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class LogModelTest {

    private LogModel logModel;

    @BeforeEach
    void setUp() {
        // Reset dell'istanza Singleton prima di ogni test
        LogModel.setInstance(null);
        logModel = LogModel.getInstance();
    }

    @Test
    void testSingletonInstance() {
        // Verifica che la stessa istanza venga restituita
        LogModel instance1 = LogModel.getInstance();
        LogModel instance2 = LogModel.getInstance();

        assertSame(instance1, instance2, "Le istanze non corrispondono");
    }

    @Test
    void testAddMessage() {
        // Aggiunge un messaggio e verifica la lista dei messaggi
        logModel.addMessage("Primo messaggio");
        logModel.addMessage("Secondo messaggio");

        ArrayList<String> messages = logModel.getMessagesList();
        assertEquals(2, messages.size(), "La dimensione della lista non è corretta");
        assertEquals("Primo messaggio", messages.get(0), "Il primo messaggio non corrisponde");
        assertEquals("Secondo messaggio", messages.get(1), "Il secondo messaggio non corrisponde");
    }

    @Test
    void testAddObserver() {
        // Mock di un osservatore
        LogObserver mockObserver = mock(LogObserver.class);

        logModel.addObserver(mockObserver);
        logModel.addMessage("Nuovo messaggio");

        // Verifica che l'osservatore sia stato notificato
        verify(mockObserver).onLogUpdate("Nuovo messaggio");
    }

    @Test
    void testRemoveObserver() {
        // Mock di un osservatore
        LogObserver mockObserver = mock(LogObserver.class);

        logModel.addObserver(mockObserver);
        logModel.removeObserver(mockObserver);
        logModel.addMessage("Messaggio che non dovrebbe notificare");

        // Verifica che l'osservatore non venga notificato
        verify(mockObserver, never()).onLogUpdate(anyString());
    }

    @Test
    void testSetMockInstance() {
        // Mock di una nuova istanza
        LogModel mockInstance = mock(LogModel.class);
        LogModel.setInstance(mockInstance);

        LogModel singletonInstance = LogModel.getInstance();

        // Verifica che l'istanza mock sia stata impostata
        assertSame(mockInstance, singletonInstance, "L'istanza mock non è stata impostata correttamente");
    }
}
