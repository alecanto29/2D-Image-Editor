package ch.supsi.backend.dataAccess;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Locale;
import java.util.Properties;
import java.util.ResourceBundle;

import static org.junit.jupiter.api.Assertions.*;

class TranslationDataAccessTest {
    private TranslationDataAccess translationDataAccess;

    @BeforeEach
    void setUp() {
        translationDataAccess = TranslationDataAccess.getInstance();
    }

    @Test
    void testGetSupportedLanguageTags() {
        // Ottiene la lista dei tag delle lingue supportate
        List<String> supportedLanguages = translationDataAccess.getSupportedLanguageTags();

        // Verifica che la lista non sia vuota
        assertNotNull(supportedLanguages, "La lista delle lingue supportate non dovrebbe essere null.");
        assertFalse(supportedLanguages.isEmpty(), "La lista delle lingue supportate non dovrebbe essere vuota.");
        System.out.println(supportedLanguages);
        // Aggiungi un controllo specifico, ad esempio, che "en" sia nella lista
        assertTrue(supportedLanguages.contains("l1"), "La lingua 'en-US' dovrebbe essere supportata.");
        assertTrue(supportedLanguages.contains("l2"), "La lingua 'it_it' dovrebbe essere supportata.");

    }

    @Test
    void testGetTranslationsForValidLocale() {
        // Carica le traduzioni per una lingua supportata
        Locale locale = Locale.forLanguageTag("it-IT");
        ResourceBundle bundle = translationDataAccess.getTranslations(locale);

        // Verifica che il bundle non sia null
        assertNotNull(bundle, "Il ResourceBundle non dovrebbe essere null per una lingua supportata.");

        // Controlla una chiave specifica (ad esempio "greeting")
        String key = "l1"; // Assumendo che "greeting" esista nei file delle traduzioni
        assertTrue(bundle.containsKey(key), "Il bundle dovrebbe contenere la chiave 'greeting'.");
        assertEquals("provaIta", bundle.getString(key), "La traduzione per 'greeting' dovrebbe essere 'Hello'.");
    }

    @Test
    void testFallbackToDefaultLanguage() {
        // Carica le traduzioni per una lingua non supportata
        Locale unsupportedLocale = Locale.forLanguageTag("francese");
        ResourceBundle bundle = translationDataAccess.getTranslations(unsupportedLocale);

        // Verifica che il bundle fallback alla lingua inglese (o una lingua predefinita)
        assertNotNull(bundle, "Il ResourceBundle non dovrebbe essere null per una lingua non supportata.");

        // Controlla una chiave specifica
        String key = "greeting";
        assertTrue(bundle.containsKey(key), "Il bundle dovrebbe contenere la chiave 'greeting' anche in fallback.");
        assertEquals("Hello", bundle.getString(key), "La traduzione per 'greeting' in fallback dovrebbe essere 'Hello'.");
    }

    @Test
    void testMissingTranslationKey() {
        // Carica le traduzioni per una lingua supportata
        Locale locale = Locale.forLanguageTag("en-US");
        ResourceBundle bundle = translationDataAccess.getTranslations(locale);

        // Verifica comportamento quando una chiave è mancante
        String missingKey = "nonexistent_key";
        assertFalse(bundle.containsKey(missingKey), "Il bundle non dovrebbe contenere una chiave inesistente.");

        // Controlla che venga lanciata un'eccezione se si prova a ottenere una chiave mancante
        assertThrows(java.util.MissingResourceException.class, () -> bundle.getString(missingKey));
    }
}
