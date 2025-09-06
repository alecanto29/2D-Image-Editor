package ch.supsi.backend.application;

import ch.supsi.backend.domain.PreferenceModelInterface;
import ch.supsi.backend.domain.TranslationModelInterface;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.util.ResourceBundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

class TranslationControllerTest {

    private TranslationController translationController;
    private TranslationModelInterface mockTranslationModel;
    private PreferenceModelInterface mockPreferenceModel;

    @BeforeEach
    void setUp() throws Exception {
        // Mock dependencies
        mockTranslationModel = mock(TranslationModelInterface.class);
        mockPreferenceModel = mock(PreferenceModelInterface.class);

        // Reset singleton instance
        Field myselfField = TranslationController.class.getDeclaredField("myself");
        myselfField.setAccessible(true);
        myselfField.set(null, null);

        // Create a subclass to override the private final fields
        translationController = new TranslationController() {
            {
                Field translationModelField = TranslationController.class.getDeclaredField("translationsModel");
                translationModelField.setAccessible(true);
                translationModelField.set(this, mockTranslationModel);

                Field preferenceModelField = TranslationController.class.getDeclaredField("preferencesModel");
                preferenceModelField.setAccessible(true);
                preferenceModelField.set(this, mockPreferenceModel);
            }
        };

        // Mock behavior
        when(mockPreferenceModel.getCurrentLanguage()).thenReturn("en");
        doNothing().when(mockTranslationModel).changeLanguage("en");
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
