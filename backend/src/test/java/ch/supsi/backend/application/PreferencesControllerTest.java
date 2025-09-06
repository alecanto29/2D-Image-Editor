package ch.supsi.backend.application;

import ch.supsi.backend.domain.PreferenceModelInterface;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.*;

class PreferencesControllerTest {

    private PreferencesController preferencesController;
    private PreferenceModelInterface mockPreferenceModel;

    @BeforeEach
    void setUp() throws Exception {
        // Mocking PreferenceModelInterface
        mockPreferenceModel = mock(PreferenceModelInterface.class);

        // Resetting the singleton instance
        var myselfField = PreferencesController.class.getDeclaredField("myself");
        myselfField.setAccessible(true);
        myselfField.set(null, null);

        // Creating a new instance of PreferencesController
        preferencesController = new PreferencesController();

        // Injecting the mock into PreferencesController
        var preferenceModelField = PreferencesController.class.getDeclaredField("preferenceModel");
        preferenceModelField.setAccessible(true);
        preferenceModelField.set(preferencesController, mockPreferenceModel);
    }

    @Test
    void testGetInstance() {
        // Act: Ottenere due istanze usando il metodo getInstance
        PreferencesController firstInstance = PreferencesController.getInstance();
        PreferencesController secondInstance = PreferencesController.getInstance();

        // Assert: Le due istanze devono essere identiche (singleton)
        assertNotNull(firstInstance, "L'istanza non dovrebbe essere null");
        assertNotNull(secondInstance, "L'istanza non dovrebbe essere null");
        assertSame(firstInstance, secondInstance, "getInstance dovrebbe restituire sempre la stessa istanza");
    }

    @Test
    void testSavePreferences() {
        // Arrange
        Map<String, String> mockPreferences = Map.of(
                "theme", "dark",
                "language", "en"
        );

        // Act
        preferencesController.savePreferences(mockPreferences);

        // Assert
        verify(mockPreferenceModel, times(1)).updatePreference(mockPreferences);
    }
}
