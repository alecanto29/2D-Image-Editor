package ch.supsi.backend.domain;

import ch.supsi.backend.dataAccess.PreferencesDataAccessInterface;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PreferenceModelTest {

    @Mock
    private PreferencesDataAccessInterface mockPreferencesDao;

    private Properties mockProperties;
    private PreferenceModel preferenceModel;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        mockProperties = new Properties();
        mockProperties.setProperty("language", "en-US");

        when(mockPreferencesDao.getPreferences()).thenReturn(mockProperties);

        // Inietta la dipendenza mock nel modello
        preferenceModel = new PreferenceModel() {
            public PreferencesDataAccessInterface preferencesDao() {
                return mockPreferencesDao;
            }
        };
    }

    @Test
    void testGetCurrentLanguage() {
        assertEquals("en-US", preferenceModel.getCurrentLanguage(), "La lingua attuale non è corretta");
    }


    @Test
    void testGetPreferenceValidKey() {
        assertEquals("en-US", preferenceModel.getPreference("language"), "Il valore della preferenza non è corretto");
    }

    @Test
    void testGetPreferenceInvalidKey() {
        assertNull(preferenceModel.getPreference("invalidKey"), "Una chiave non valida dovrebbe restituire null");
    }

    @Test
    void testLoadPreferences() {
        Map<String, String> preferencesMap = preferenceModel.loadPreferences();
        assertEquals(2, preferencesMap.size(), "La mappa delle preferenze non ha la dimensione corretta");
        assertEquals("en-US", preferencesMap.get("language"), "La lingua non è stata caricata correttamente");
        }

    @Test
    void testUpdatePreference() {
        Map<String, String> updatedPreferences = new HashMap<>();
        updatedPreferences.put("language", "it-IT");

        preferenceModel.updatePreference(updatedPreferences);

        verify(mockPreferencesDao, times(1)).updatePreference("language", "it-IT");
    }
}
