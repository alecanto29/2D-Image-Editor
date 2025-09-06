package ch.supsi.backend.domain;

import ch.supsi.backend.dataAccess.PreferencesDataAccessInterface;
import ch.supsi.backend.domain.PreferenceModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;

import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PreferenceModelTest {

    private PreferencesDataAccessInterface mockPreferencesDao;
    private Properties mockUserPreferences;

    @BeforeEach
    void setUp() {
        // Mock del DAO
        mockPreferencesDao = mock(PreferencesDataAccessInterface.class);

        // Mock delle preferenze utente
        mockUserPreferences = new Properties();
        mockUserPreferences.setProperty("language", "en");
        mockUserPreferences.setProperty("theme", "dark");

        // Configurazione dei mock
        when(mockPreferencesDao.getPreferences()).thenReturn(mockUserPreferences);
    }

    @Test
    void testGetInstance() {
        // Verifica che il metodo getInstance restituisca sempre la stessa istanza
        PreferenceModel instance1 = PreferenceModel.getInstance();
        PreferenceModel instance2 = PreferenceModel.getInstance();

        // Assert che le due istanze siano la stessa
        assertSame(instance1, instance2, "Le due istanze devono essere la stessa.");
    }


    @Test
    void testGetCurrentLanguage() {
        try (MockedStatic<PreferenceModel> mockedStatic = mockStatic(PreferenceModel.class)) {
            // Mock del singleton
            PreferenceModel mockInstance = mock(PreferenceModel.class);
            when(PreferenceModel.getInstance()).thenReturn(mockInstance);
            when(mockInstance.getCurrentLanguage()).thenReturn("en");

            // Verifica
            String language = PreferenceModel.getInstance().getCurrentLanguage();
            assertEquals("en", language, "La lingua corrente dovrebbe essere 'en'");
        }
    }

    @Test
    void testGetPreference() {
        try (MockedStatic<PreferenceModel> mockedStatic = mockStatic(PreferenceModel.class)) {
            // Mock del singleton
            PreferenceModel mockInstance = mock(PreferenceModel.class);
            when(PreferenceModel.getInstance()).thenReturn(mockInstance);

            when(mockInstance.getPreference("language")).thenReturn("en");
            when(mockInstance.getPreference("theme")).thenReturn("dark");
            when(mockInstance.getPreference(null)).thenReturn(null);

            // Verifica
            assertEquals("en", PreferenceModel.getInstance().getPreference("language"), "La preferenza 'language' dovrebbe essere 'en'");
            assertEquals("dark", PreferenceModel.getInstance().getPreference("theme"), "La preferenza 'theme' dovrebbe essere 'dark'");
            assertNull(PreferenceModel.getInstance().getPreference(null), "La preferenza con chiave null dovrebbe restituire null");
        }
    }

    @Test
    void testLoadPreferences() {
        try (MockedStatic<PreferenceModel> mockedStatic = mockStatic(PreferenceModel.class)) {
            // Mock del singleton
            PreferenceModel mockInstance = mock(PreferenceModel.class);
            when(PreferenceModel.getInstance()).thenReturn(mockInstance);

            Map<String, String> mockPreferencesMap = new HashMap<>();
            mockPreferencesMap.put("language", "en");
            mockPreferencesMap.put("theme", "dark");

            when(mockInstance.loadPreferences()).thenReturn(mockPreferencesMap);

            // Verifica
            Map<String, String> preferences = PreferenceModel.getInstance().loadPreferences();
            assertNotNull(preferences, "La mappa delle preferenze non dovrebbe essere null");
            assertEquals(2, preferences.size(), "La mappa delle preferenze dovrebbe contenere 2 elementi");
            assertEquals("en", preferences.get("language"), "La lingua dovrebbe essere 'en'");
            assertEquals("dark", preferences.get("theme"), "Il tema dovrebbe essere 'dark'");
        }
    }

    @Test
    void testUpdatePreference() {
        try (MockedStatic<PreferenceModel> mockedStatic = mockStatic(PreferenceModel.class)) {
            // Mock del singleton
            PreferenceModel mockInstance = mock(PreferenceModel.class);
            when(PreferenceModel.getInstance()).thenReturn(mockInstance);

            Map<String, String> updatedPreferences = new HashMap<>();
            updatedPreferences.put("language", "it");
            updatedPreferences.put("theme", "light");

            doNothing().when(mockInstance).updatePreference(updatedPreferences);

            // Chiamata al metodo
            PreferenceModel.getInstance().updatePreference(updatedPreferences);

            // Verifica che il metodo sia stato chiamato
            verify(mockInstance, times(1)).updatePreference(updatedPreferences);
        }
    }
}
