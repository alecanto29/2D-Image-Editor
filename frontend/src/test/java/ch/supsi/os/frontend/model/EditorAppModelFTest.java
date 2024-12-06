package ch.supsi.os.frontend.model;

import ch.supsi.backend.application.PreferencesController;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.HashMap;
import java.util.Map;

import static org.mockito.Mockito.*;

class EditorAppModelFTest {

    private PreferencesController mockPreferencesController;
    private EditorAppModelF model;

    @BeforeEach
    void setUp() {
        // Mock del PreferencesController
        mockPreferencesController = Mockito.mock(PreferencesController.class);

        // Inizializzazione della classe con mock del controller
        model = new EditorAppModelF() {
            {
                setPreferencesController(mockPreferencesController);
            }
        };
    }

    @Test
    void testSavePreferencesEnglish() {
        // Metodo da testare
        model.savePreferences("english");

        // Mappa attesa da passare al controller
        Map<String, String> expectedMap = new HashMap<>();
        expectedMap.put("language", "en-US");

        // Verifica che il metodo savePreferences del controller sia stato chiamato con la mappa corretta
        verify(mockPreferencesController, times(1)).savePreferences(expectedMap);
    }

    @Test
    void testSavePreferencesItaliano() {
        // Metodo da testare
        model.savePreferences("italiano");

        // Mappa attesa da passare al controller
        Map<String, String> expectedMap = new HashMap<>();
        expectedMap.put("language", "it-IT");

        // Verifica che il metodo savePreferences del controller sia stato chiamato con la mappa corretta
        verify(mockPreferencesController, times(1)).savePreferences(expectedMap);
    }

    @Test
    void testSavePreferencesInvalidLanguage() {
        // Metodo da testare con un linguaggio non supportato
        model.savePreferences("francais");

        // Verifica che il metodo savePreferences del controller non sia stato chiamato
        verify(mockPreferencesController, never()).savePreferences(any());
    }
}
