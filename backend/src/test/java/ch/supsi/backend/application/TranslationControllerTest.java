package ch.supsi.backend.application;

import ch.supsi.backend.domain.PreferenceModelInterface;
import ch.supsi.backend.domain.TranslationModelInterface;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ResourceBundle;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TranslationControllerTest {

    private TranslationController translationController;
    private TranslationModelInterface mockTranslationModel;
    private PreferenceModelInterface mockPreferenceModel;

    @BeforeEach
    void setUp() throws Exception {
        // Mocking dependencies
        mockTranslationModel = mock(TranslationModelInterface.class);
        mockPreferenceModel = mock(PreferenceModelInterface.class);

        // Resetting the singleton instance
        var myselfField = TranslationController.class.getDeclaredField("myself");
        myselfField.setAccessible(true);
        myselfField.set(null, null);

        // Injecting mocks using reflection
        var translationModelField = TranslationController.class.getDeclaredField("translationsModel");
        translationModelField.setAccessible(true);
        translationModelField.set(null, mockTranslationModel);

        var preferenceModelField = TranslationController.class.getDeclaredField("preferencesModel");
        preferenceModelField.setAccessible(true);
        preferenceModelField.set(null, mockPreferenceModel);

        // Mocking behavior
        when(mockPreferenceModel.getCurrentLanguage()).thenReturn("en");

        // Initializing the TranslationController
        translationController = TranslationController.getInstance();
    }

    @Test
    void testTranslate() {
        // Arrange
        String key = "welcome";
        String expectedTranslation = "Welcome!";
        when(mockTranslationModel.translate(key)).thenReturn(expectedTranslation);

        // Act
        String result = translationController.translate(key);

        // Assert
        assertNotNull(result);
        assertEquals(expectedTranslation, result);
        verify(mockTranslationModel, times(1)).translate(key);
    }

    @Test
    void testGetTranslationBundle() {
        // Arrange
        ResourceBundle mockBundle = mock(ResourceBundle.class);
        when(mockTranslationModel.getTranslationBundle()).thenReturn(mockBundle);

        // Act
        ResourceBundle result = translationController.getTranslationBundle();

        // Assert
        assertNotNull(result);
        assertEquals(mockBundle, result);
        verify(mockTranslationModel, times(1)).getTranslationBundle();
    }
}
