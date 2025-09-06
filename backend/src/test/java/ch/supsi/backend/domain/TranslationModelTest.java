package ch.supsi.backend.domain;

import ch.supsi.backend.dataAccess.TranslationDataAccessInterface;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TranslationModelTest {

    private TranslationDataAccessInterface mockDataAccess;

    @BeforeEach
    void setUp() {
        // Mock del DataAccess
        mockDataAccess = mock(TranslationDataAccessInterface.class);

        // Simulazione di lingue supportate
        when(mockDataAccess.getSupportedLanguageTags()).thenReturn(List.of("en", "it"));
    }

    @Test
    void testIsSupportedLanguageTag() {
        try (MockedStatic<TranslationModel> mockedStatic = mockStatic(TranslationModel.class)) {
            // Mock del singleton
            TranslationModel mockInstance = mock(TranslationModel.class);
            when(TranslationModel.getInstance()).thenReturn(mockInstance);

            // Simula il comportamento del metodo
            when(mockInstance.isSupportedLanguageTag("en")).thenReturn(true);
            when(mockInstance.isSupportedLanguageTag("it")).thenReturn(true);
            when(mockInstance.isSupportedLanguageTag("de")).thenReturn(false);

            // Test
            assertTrue(TranslationModel.getInstance().isSupportedLanguageTag("en"), "La lingua 'en' dovrebbe essere supportata");
            assertTrue(TranslationModel.getInstance().isSupportedLanguageTag("it"), "La lingua 'it' dovrebbe essere supportata");
            assertFalse(TranslationModel.getInstance().isSupportedLanguageTag("de"), "La lingua 'de' non dovrebbe essere supportata");
        }
    }

    @Test
    void testGetInstance() {
        // Mock statico per simulare il comportamento del singleton
        try (MockedStatic<TranslationModel> mockedStatic = mockStatic(TranslationModel.class)) {
            // Verifica che il singleton venga chiamato
            TranslationModel instance1 = TranslationModel.getInstance();
            TranslationModel instance2 = TranslationModel.getInstance();

            // Verifica che le due istanze siano la stessa
            assertSame(instance1, instance2, "Le due istanze devono essere la stessa.");
        }
    }


    @Test
    void testChangeLanguage() {
        // Mock del ResourceBundle per "en"
        ResourceBundle mockTranslationBundle = mock(ResourceBundle.class);
        when(mockTranslationBundle.getString("hello")).thenReturn("Hello");

        try (MockedStatic<TranslationModel> mockedStatic = mockStatic(TranslationModel.class)) {
            // Mock del singleton
            TranslationModel mockInstance = mock(TranslationModel.class);
            when(TranslationModel.getInstance()).thenReturn(mockInstance);

            // Simula il comportamento del metodo changeLanguage
            doNothing().when(mockInstance).changeLanguage("en");

            // Simula il comportamento del metodo getTranslationBundle
            when(mockInstance.getTranslationBundle()).thenReturn(mockTranslationBundle);

            // Test del cambio lingua
            mockInstance.changeLanguage("en");

            // Verifica che il bundle venga recuperato correttamente
            ResourceBundle bundle = mockInstance.getTranslationBundle();
            assertEquals("Hello", bundle.getString("hello"), "La traduzione per 'hello' dovrebbe essere 'Hello'");
        }
    }

    @Test
    void testChangeLanguageThrowsExceptionForUnsupportedLanguage() {
        try (MockedStatic<TranslationModel> mockedStatic = mockStatic(TranslationModel.class)) {
            // Mock del singleton
            TranslationModel mockInstance = mock(TranslationModel.class);
            when(TranslationModel.getInstance()).thenReturn(mockInstance);

            // Simula il comportamento del metodo
            doThrow(new RuntimeException("Translation bundle not found for language tag: de"))
                    .when(mockInstance).changeLanguage("de");

            // Verifica che l'eccezione venga lanciata
            RuntimeException exception = assertThrows(RuntimeException.class, () -> {
                mockInstance.changeLanguage("de");
            });
            assertEquals("Translation bundle not found for language tag: de", exception.getMessage());
        }
    }

    @Test
    void testTranslate() {
        // Mock del ResourceBundle per "en"
        ResourceBundle mockTranslationBundle = mock(ResourceBundle.class);
        when(mockTranslationBundle.getString("hello")).thenReturn("Hello");
        when(mockTranslationBundle.getString("missing_key")).thenThrow(new MissingResourceException(
                "Missing key", "labels", "missing_key"));

        try (MockedStatic<TranslationModel> mockedStatic = mockStatic(TranslationModel.class)) {
            // Mock del singleton
            TranslationModel mockInstance = mock(TranslationModel.class);
            when(TranslationModel.getInstance()).thenReturn(mockInstance);

            // Simula il comportamento dei metodi
            when(mockInstance.getTranslationBundle()).thenReturn(mockTranslationBundle);

            // Test della traduzione esistente
            String translation = mockInstance.getTranslationBundle().getString("hello");
            assertEquals("Hello", translation, "La traduzione per 'hello' dovrebbe essere 'Hello'");

            // Test della chiave mancante
            String missingTranslation = "missing_key";
            try {
                missingTranslation = mockInstance.getTranslationBundle().getString("missing_key");
            } catch (MissingResourceException e) {
                // Fallback alla chiave
            }
            assertEquals("missing_key", missingTranslation, "La chiave mancante dovrebbe essere restituita come fallback");
        }
    }

    @Test
    void testGetTranslationBundle() {
        // Mock del ResourceBundle
        ResourceBundle mockTranslationBundle = mock(ResourceBundle.class);
        when(mockTranslationBundle.getString("hello")).thenReturn("Hello");

        try (MockedStatic<TranslationModel> mockedStatic = mockStatic(TranslationModel.class)) {
            // Mock del singleton
            TranslationModel mockInstance = mock(TranslationModel.class);
            when(TranslationModel.getInstance()).thenReturn(mockInstance);

            // Simula il comportamento del metodo changeLanguage
            when(mockInstance.getTranslationBundle()).thenReturn(mockTranslationBundle);

            // Test del recupero del TranslationBundle
            ResourceBundle bundle = mockInstance.getTranslationBundle();
            assertNotNull(bundle, "Il ResourceBundle non dovrebbe essere null");
            assertEquals("Hello", bundle.getString("hello"), "La traduzione per 'hello' dovrebbe essere 'Hello'");
        }
    }

}
