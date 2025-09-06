package ch.supsi.backend.application;

import ch.supsi.backend.domain.AvTransformationModelBackInterface;
import ch.supsi.backend.domain.transformation.AvTransformationInterface;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class TransformationsControllerTest {

    private TransformationsController controller;
    private AvTransformationModelBackInterface mockModelBack;

    @BeforeEach
    void setUp() {
        // Crea il mock di AvTransformationModelBackInterface
        mockModelBack = mock(AvTransformationModelBackInterface.class);

        // Inizializza il controller con il mock
        controller = new TransformationsController();
        controller.avTransformationModelBack = mockModelBack;
    }

    @Test
    void testGetInstance() {
        // Testa che getInstance ritorni lo stesso oggetto ogni volta
        TransformationsController firstInstance = TransformationsController.getInstance();
        TransformationsController secondInstance = TransformationsController.getInstance();

        assertSame(firstInstance, secondInstance, "Il metodo getInstance dovrebbe ritornare la stessa istanza ogni volta");
    }


    @Test
    void testGetNames() {
        // Crea un comportamento simulato per il metodo getTransformationsNames
        List<String> mockNames = List.of("Transformation1", "Transformation2");
        when(mockModelBack.getTransformationsNames()).thenReturn(mockNames);

        // Verifica che il metodo getNames ritorni la lista corretta
        List<String> result = controller.getTransformationNames();

        assertNotNull(result, "Il risultato non dovrebbe essere null");
        assertEquals(mockNames, result, "I nomi delle trasformazioni dovrebbero corrispondere a quelli mockati");
    }

    @Test
    void testGetNamesId() {
        // Crea un comportamento simulato per il metodo getTransformationsNamesId
        Map<String, String> mockNamesId = Map.of("id1", "Transformation1", "id2", "Transformation2");
        when(mockModelBack.getTransformationsNamesId()).thenReturn(mockNamesId);

        // Verifica che il metodo getNamesId ritorni la mappa corretta
        Map<String, String> result = controller.getNamesId();

        assertNotNull(result, "Il risultato non dovrebbe essere null");
        assertEquals(mockNamesId, result, "La mappa dei nomi e ID dovrebbe corrispondere a quella mockata");
    }

    @Test
    void testGetTransformations() {
        // Crea un comportamento simulato per il metodo getTransformationsItems
        List<AvTransformationInterface> mockTransformations = List.of(mock(AvTransformationInterface.class), mock(AvTransformationInterface.class));
        when(mockModelBack.getTransformationsItems()).thenReturn(mockTransformations);

        // Verifica che il metodo getTransformations ritorni la lista corretta
        List<AvTransformationInterface> result = controller.getTransformations();

        assertNotNull(result, "Il risultato non dovrebbe essere null");
        assertEquals(mockTransformations, result, "Le trasformazioni dovrebbero corrispondere a quelle mockate");
    }
}
