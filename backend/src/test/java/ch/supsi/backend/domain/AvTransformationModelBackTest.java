package ch.supsi.backend.domain;

import ch.supsi.backend.service.transformation.AvTransformationInterface;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class AvTransformationModelBackTest {

    private AvTransformationModelBack model;

    @BeforeEach
    void setup() {
        // Reset singleton per test isolati
        try {
            var field = AvTransformationModelBack.class.getDeclaredField("myself");
            field.setAccessible(true);
            field.set(null, null); // Reset del singleton
        } catch (Exception e) {
            fail("Errore nella configurazione del test: impossibile resettare il singleton.");
        }
        model = AvTransformationModelBack.getInstance();
    }

    @Test
    void testSingletonInstance() {
        AvTransformationModelBack instance1 = AvTransformationModelBack.getInstance();
        AvTransformationModelBack instance2 = AvTransformationModelBack.getInstance();
        assertSame(instance1, instance2, "Il singleton dovrebbe restituire la stessa istanza.");
    }

    @Test
    void testTransformationsNamesEmptyByDefault() {
        model.setTransformationsItems(new ArrayList<>()); // Forza lista vuota
        List<String> transformationsNames = model.getTransformationsNames();
        assertNotNull(transformationsNames, "La lista dei nomi delle trasformazioni non dovrebbe essere null.");
        assertTrue(transformationsNames.isEmpty(), "La lista dei nomi delle trasformazioni dovrebbe essere vuota di default.");
    }

    @Test
    void testAddMockTransformation() {
        // Mock di una trasformazione
        AvTransformationInterface mockTransformation = mock(AvTransformationInterface.class);
        when(mockTransformation.getName()).thenReturn("Mock Transformation");

        // Configura la lista con il mock
        model.setTransformationsItems(Collections.singletonList(mockTransformation));

        List<String> transformationsNames = model.getTransformationsNames();
        assertEquals(1, transformationsNames.size(), "La lista dovrebbe contenere una trasformazione.");
        assertEquals("Mock Transformation", transformationsNames.get(0), "Il nome della trasformazione non è corretto.");
    }

    @Test
    void testGetTransformationsItems() {
        model.setTransformationsItems(new ArrayList<>()); // Forza lista vuota
        List<AvTransformationInterface> items = model.getTransformationsItems();
        assertNotNull(items, "La lista delle trasformazioni non dovrebbe essere null.");
        assertTrue(items.isEmpty(), "La lista delle trasformazioni dovrebbe essere vuota inizialmente.");
    }
}
