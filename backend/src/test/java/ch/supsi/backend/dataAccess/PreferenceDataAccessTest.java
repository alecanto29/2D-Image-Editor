package ch.supsi.backend.dataAccess;

import org.junit.jupiter.api.*;
import java.io.*;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class PreferenceDataAccessTest {

    private static final String USER_HOME_DIR = System.getProperty("user.home");
    private static final String PREFERENCES_DIR = ".2DImageEditor";
    private static final String PREFERENCES_FILE = "preferences.properties";

    private PreferenceDataAccess dao;

    @BeforeEach
    void setup() {
        cleanupTestEnvironment(); // Pulisce l'ambiente prima di ogni test
        dao = PreferenceDataAccess.getInstance();
    }

    @AfterEach
    void cleanup() {
        cleanupTestEnvironment(); // Pulisce l'ambiente dopo ogni test
    }

    void cleanupTestEnvironment() {
        // Elimina il file delle preferenze
        File preferencesFile = new File(USER_HOME_DIR + File.separator + PREFERENCES_DIR, PREFERENCES_FILE);
        if (preferencesFile.exists()) {
            boolean deleted = preferencesFile.delete();
            if (!deleted) {
                System.err.println("Impossibile eliminare il file delle preferenze: " + preferencesFile.getAbsolutePath());
            }
        }

        // Elimina la directory delle preferenze se vuota
        File preferencesDir = new File(USER_HOME_DIR, PREFERENCES_DIR);
        if (preferencesDir.exists()) {
            boolean deleted = preferencesDir.delete();
            if (!deleted) {
                System.err.println("Impossibile eliminare la directory delle preferenze: " + preferencesDir.getAbsolutePath());
            }
        }
    }

    @Test
    void testSingleton() {
        PreferenceDataAccess instance1 = PreferenceDataAccess.getInstance();
        PreferenceDataAccess instance2 = PreferenceDataAccess.getInstance();
        assertSame(instance1, instance2, "Le istanze devono essere uguali (singleton)");
    }

    @Test
    void testPreferencesDirectoryCreation() {
        dao.getPreferences(); // Forza la creazione della directory

        File preferencesDir = new File(USER_HOME_DIR, PREFERENCES_DIR);
        System.out.println("Percorso directory preferenze: " + preferencesDir.getAbsolutePath());
        assertTrue(preferencesDir.exists() && preferencesDir.isDirectory(),
                "La directory delle preferenze dovrebbe essere stata creata.");
    }

    @Test
    void testPreferencesFileCreation() {
        dao.getPreferences(); // Forza la creazione del file

        File preferencesFile = new File(USER_HOME_DIR + File.separator + PREFERENCES_DIR, PREFERENCES_FILE);
        System.out.println("Percorso file preferenze: " + preferencesFile.getAbsolutePath());
        assertTrue(preferencesFile.exists() && preferencesFile.isFile(),
                "Il file delle preferenze dovrebbe essere stato creato.");
    }

    @Test
    void testLoadDefaultPreferences() {
        Properties preferences = dao.getPreferences();
        assertNotNull(preferences, "Le preferenze non dovrebbero essere null.");
        assertTrue(preferences.size() > 0, "Le preferenze predefinite dovrebbero contenere dei valori.");
    }

    @Test
    void testUpdatePreference() throws IOException {
        // Aggiorna una preferenza
        dao.updatePreference("testKey", "testValue");

        // Verifica che la preferenza sia stata aggiornata
        Properties preferences = dao.getPreferences();
        assertEquals("testValue", preferences.getProperty("testKey"),
                "La preferenza dovrebbe essere stata aggiornata.");

        // Verifica che la preferenza sia stata salvata nel file
        File preferencesFile = new File(USER_HOME_DIR + File.separator + PREFERENCES_DIR, PREFERENCES_FILE);
        System.out.println("Percorso file preferenze: " + preferencesFile.getAbsolutePath());
        assertTrue(preferencesFile.exists(), "Il file delle preferenze dovrebbe esistere.");

        Properties loadedPreferences = new Properties();
        try (FileInputStream inputStream = new FileInputStream(preferencesFile)) {
            loadedPreferences.load(inputStream);
        }
        assertEquals("testValue", loadedPreferences.getProperty("testKey"),
                "La preferenza salvata dovrebbe essere corretta.");
    }

    @Test
    void testLoadPreferencesFromFile() throws IOException {
        // Forza la creazione del file delle preferenze con valori personalizzati
        File preferencesFile = new File(USER_HOME_DIR + File.separator + PREFERENCES_DIR, PREFERENCES_FILE);
        File preferencesDir = new File(USER_HOME_DIR + File.separator + PREFERENCES_DIR);
        preferencesDir.mkdirs();

        try (FileOutputStream outputStream = new FileOutputStream(preferencesFile)) {
            Properties customPreferences = new Properties();
            customPreferences.setProperty("test", "testPreferenze");
            customPreferences.store(outputStream, "Test Preferences");
        }

        // Carica le preferenze
        Properties preferences = dao.getPreferences();
        assertEquals("testPreferenze", preferences.getProperty("test"),
                "La preferenza personalizzata dovrebbe essere caricata.");
    }
}
