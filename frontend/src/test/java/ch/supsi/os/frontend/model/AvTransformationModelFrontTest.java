package ch.supsi.os.frontend.model;

import ch.supsi.backend.application.AvTransformationControllerBack;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AvTransformationModelFrontTest {

    private AvTransformationControllerBack mockController;
    private AvTransformationModelFront model;

    @BeforeEach
    void setUp() {
        // Creazione di un mock per AvTransformationControllerBack
        mockController = Mockito.mock(AvTransformationControllerBack.class);

        // Instanza della classe front-end con il mock controller
        model = new AvTransformationModelFront() {
            {
                // Sovrascriviamo il controller con il mock
                setController(mockController);
            }
        };
    }

    @Test
    void testGetNamesId() {
        // Simulazione di un comportamento del metodo getNamesId del mock
        Map<String, String> mockResponse = Map.of(
                "1", "Transformation A",
                "2", "Transformation B"
        );
        when(mockController.getNamesId()).thenReturn(mockResponse);

        // Verifica che il metodo della classe front-end restituisca il risultato corretto
        Map<String, String> result = model.getNamesId();
        assertEquals(mockResponse, result, "The getNamesId method should return the mocked response");

        // Verifica che il metodo getNamesId del controller sia stato chiamato
        verify(mockController, times(1)).getNamesId();
    }
}
