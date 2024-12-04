package ch.supsi.backend.domain;

import ch.supsi.backend.service.transformation.AvTransformationInterface;
import ch.supsi.backend.service.transformation.FlipSide;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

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
    void testGetTransformationsNamesId() {
        // Mock di due trasformazioni
        AvTransformationInterface mockTransformation1 = mock(AvTransformationInterface.class);
        AvTransformationInterface mockTransformation2 = mock(AvTransformationInterface.class);

        when(mockTransformation1.getId()).thenReturn("ID1");
        when(mockTransformation1.getName()).thenReturn("Transformation1");
        when(mockTransformation2.getId()).thenReturn("ID2");
        when(mockTransformation2.getName()).thenReturn("Transformation2");

        // Configura la lista con i mock
        model.setTransformationsItems(List.of(mockTransformation1, mockTransformation2));

        // Act
        Map<String, String> namesIdMap = model.getTransformationsNamesId();

        // Assert
        assertNotNull(namesIdMap, "La mappa dei nomi e ID non dovrebbe essere null.");
        assertEquals(2, namesIdMap.size(), "La mappa dovrebbe contenere due elementi.");
        assertEquals("Transformation1", namesIdMap.get("ID1"), "Il nome della trasformazione per ID1 non è corretto.");
        assertEquals("Transformation2", namesIdMap.get("ID2"), "Il nome della trasformazione per ID2 non è corretto.");
    }


    @Test
    void testPopulateTransformations() {
        // Mock delle classi che devono essere caricate tramite reflection
        Class<? extends AvTransformationInterface> mockClass = FlipSide.class;

        // Crea un'istanza di AvTransformationModelBack e simula una lista di trasformazioni
        AvTransformationInterface mockTransformation = mock(AvTransformationInterface.class);
        when(mockTransformation.getName()).thenReturn("Reflected Transformation");
        when(mockTransformation.getId()).thenReturn("REFLECT_ID");

        // Aggiungi il mock alla lista
        model.setTransformationsItems(List.of(mockTransformation));

        // Act: Popolamento manuale della lista delle trasformazioni
        model.populateTransformations();

        // Verifica che la lista delle trasformazioni contenga effettivamente l'elemento mockato
        List<AvTransformationInterface> transformations = model.getTransformationsItems();

        // Assert
        assertNotNull(transformations, "La lista delle trasformazioni non dovrebbe essere null.");
        assertEquals(1, transformations.size(), "La lista dovrebbe contenere una trasformazione.");
        assertEquals("Reflected Transformation", transformations.get(0).getName(), "Il nome della trasformazione riflessa non è corretto.");
        assertEquals("REFLECT_ID", transformations.get(0).getId(), "L'ID della trasformazione riflessa non è corretto.");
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
