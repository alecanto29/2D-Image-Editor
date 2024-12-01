package ch.supsi.os.frontend.model;

import ch.supsi.backend.application.TranslationController;
import ch.supsi.os.frontend.view.*;
import org.junit.jupiter.api.*;
import org.mockito.*;
import javafx.stage.Stage;

import static org.mockito.Mockito.*;

public class TranslationServiceTest {

    @Mock
    private TranslationController translationControllerMock;

    @Mock
    private MenuBarView menuBarViewMock;

    @Mock
    private PipelineView pipelineViewMock;

    @Mock
    private AvTrasformationView avTrasformationViewMock;

    @Mock
    private AboutView aboutViewMock;

    @Mock
    private PreferencesView preferencesViewMock;

    private TranslationService translationService;

    private MockedStatic<TranslationController> mockedStatic; // Change here: MockedStatic<TranslationController>

    @BeforeEach
    public void setUp() {

        MockitoAnnotations.openMocks(this);

        // Initialize the mocked static object properly
        mockedStatic = Mockito.mockStatic(TranslationController.class); // Correct way to mock static methods

        // Mock the behavior of getInstance() method
        mockedStatic.when(TranslationController::getInstance).thenReturn(translationControllerMock);

        // Create the TranslationService instance
        translationService = TranslationService.getInstance();
    }

    @AfterEach
    public void tearDown() {
        // Don't forget to close the static mock after each test
        mockedStatic.close();
    }

    @Test
    public void testUpdateMenuBar() {
        // Define mock behaviors for translation
        when(translationControllerMock.translate("menu.file")).thenReturn("File");
        when(translationControllerMock.translate("menu.edit")).thenReturn("Edit");
        when(translationControllerMock.translate("menu.help")).thenReturn("Help");
        when(translationControllerMock.translate("menu.open")).thenReturn("Open");
        when(translationControllerMock.translate("menu.save")).thenReturn("Save");
        when(translationControllerMock.translate("menu.saveAs")).thenReturn("Save As");
        when(translationControllerMock.translate("menu.quit")).thenReturn("Quit");
        when(translationControllerMock.translate("menu.preferences")).thenReturn("Preferences");
        when(translationControllerMock.translate("menu.about")).thenReturn("About");

        // Call the method to test
        translationService.updateMenuBar(menuBarViewMock);

        // Verify that the methods are called with the correct parameters
        verify(menuBarViewMock, times(1)).setFileMenuText("File");
        verify(menuBarViewMock, times(1)).setPreferencesMenu("Edit");
        verify(menuBarViewMock, times(1)).setAboutMenu("Help");
        verify(menuBarViewMock, times(1)).setOpenMenuItemText("Open");
        verify(menuBarViewMock, times(1)).setSaveMenuItemText("Save");
        verify(menuBarViewMock, times(1)).setSaveAsMenuItemText("Save As");
        verify(menuBarViewMock, times(1)).setQuitMenuItemText("Quit");
        verify(menuBarViewMock, times(1)).setPreferencesMenuItemText("Preferences");
        verify(menuBarViewMock, times(1)).setAboutMenuItemText("About");
    }

    @Test
    public void testUpdatePipeLine() {
        // Define mock behaviors for translation
        when(translationControllerMock.translate("pipeline.cancel")).thenReturn("Cancel");
        when(translationControllerMock.translate("pipeline.run")).thenReturn("Run");

        // Call the method to test
        translationService.updatePipeLine(pipelineViewMock);

        // Verify that the methods are called with the correct parameters
        verify(pipelineViewMock, times(1)).setCancelButton("Cancel");
        verify(pipelineViewMock, times(1)).setRunButton("Run");
    }

    @Test
    public void testUpdateAvTrans() {
        // Define mock behavior for translation
        when(translationControllerMock.translate("av.trans")).thenReturn("AV Transformation");

        // Call the method to test
        translationService.updateAvTrans(avTrasformationViewMock);

        // Verify that the method setAvTransformationLabel is called with the correct value
        verify(avTrasformationViewMock, times(1)).setAvTransformationLabel("AV Transformation");
    }

    @Test
    public void testUpdateAbout() {
        // Mock di Stage
        Stage mockStage = mock(Stage.class);

        // Configura il mock per restituire il mockStage
        when(aboutViewMock.getStage()).thenReturn(mockStage);

        // Definisci i comportamenti del controller
        when(translationControllerMock.translate("about.title")).thenReturn("About");
        when(translationControllerMock.translate("about.build")).thenReturn("Build Date");
        when(translationControllerMock.translate("about.description")).thenReturn("Description");
        when(translationControllerMock.translate("about.version")).thenReturn("Version:");
        when(translationControllerMock.translate("about.close")).thenReturn("Close");
        when(translationControllerMock.translate("about.developers")).thenReturn("Developed by:");

        // Chiama il metodo da testare
        translationService.updateAbout(aboutViewMock);

        // Verifica che i metodi siano stati chiamati con i valori corretti
        verify(mockStage, times(1)).setTitle("About");
        verify(aboutViewMock, times(1)).setBuildDate("Build Date");
        verify(aboutViewMock, times(1)).setDescription("Description");
        verify(aboutViewMock, times(1)).setVersion("Version:");
        verify(aboutViewMock, times(1)).setClose("Close");
        verify(aboutViewMock, times(1)).setDevelopers("Developed by:");
    }

    @Test
    public void testUpdatePreferences() {
        // Mock di Stage
        Stage mockStage = mock(Stage.class);

        // Configura il mock per restituire il mockStage
        when(preferencesViewMock.getStage()).thenReturn(mockStage);

        // Definisci i comportamenti del controller
        when(translationControllerMock.translate("preference.title")).thenReturn("Preferences");
        when(translationControllerMock.translate("preference.save")).thenReturn("Save");
        when(translationControllerMock.translate("preference.language")).thenReturn("Language");

        // Chiama il metodo da testare
        translationService.updatePreferences(preferencesViewMock);

        // Verifica che i metodi siano stati chiamati con i valori corretti
        verify(mockStage, times(1)).setTitle("Preferences");
        verify(preferencesViewMock, times(1)).setSaveButton("Save");
        verify(preferencesViewMock, times(1)).setLanguage("Language");
    }

    @Test
    public void testTranslate() {
        // Define mock behavior for translation
        when(translationControllerMock.translate("hello")).thenReturn("Hello");

        // Call the method to test
        String translated = translationService.translate("hello");

        // Verify that the translation is correct
        assert("Hello".equals(translated));
    }
}
