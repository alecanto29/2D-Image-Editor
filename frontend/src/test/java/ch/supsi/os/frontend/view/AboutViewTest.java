package ch.supsi.os.frontend.view;

import ch.supsi.os.frontend.controller.AboutEventHandler;
import ch.supsi.os.frontend.model.AboutModelInterface;
import ch.supsi.os.frontend.model.AbstractModel;
import ch.supsi.os.frontend.util.StyleManager;
import javafx.application.Platform;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.testfx.framework.junit5.ApplicationTest;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class AboutViewTest extends ApplicationTest {

    @Mock
    private AboutModelInterface aboutModel;

    @Mock
    private AboutEventHandler aboutEventHandler;

    @Mock
    private StyleManager styleManager;

    private AboutView aboutView;

    @BeforeAll
    static void setupJavaFX() {
        // Inizializza il toolkit JavaFX
        Platform.startup(() -> {});
    }

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        // Mock di StyleManager come singleton
        styleManager = mock(StyleManager.class);
        when(styleManager.getStyle()).thenReturn("test-style.css");

        // Inizializza l'istanza singleton di AboutView
        Platform.runLater(() -> aboutView = AboutView.getInstance());
    }

    @AfterAll
    static void cleanupJavaFX() {
        Platform.exit();
    }

    @Test
    void testSingletonInstance() {
        Platform.runLater(() -> {
            AboutView secondInstance = AboutView.getInstance();
            assertSame(aboutView, secondInstance, "getInstance dovrebbe restituire sempre la stessa istanza.");
        });
    }

    @Test
    void testInitialize() {
        Platform.runLater(() -> {
            aboutView.initialize((AbstractModel) aboutModel, aboutEventHandler);
            assertNotNull(aboutView.getStage(), "Lo stage non dovrebbe essere null dopo l'inizializzazione.");
        });
    }

    @Test
    void testUpdate() {
        Platform.runLater(() -> {
            when(aboutModel.getVersion()).thenReturn("1.0");
            when(aboutModel.getBuildTimestamp()).thenReturn("2024-12-01");
            when(aboutModel.getDevelopers()).thenReturn("Team Dev");
            when(aboutModel.getApplicationName()).thenReturn("TestApp");

            aboutView.initialize((AbstractModel) aboutModel, aboutEventHandler);
            aboutView.update();

            assertEquals("1.0", aboutView.getVersion().getText());
            assertEquals("2024-12-01", aboutView.getBuildDate().getText());
            assertEquals("Team Dev", aboutView.getDevelopers().getText());
            assertEquals("TestApp", aboutView.getDescription().getText());
        });
    }

    @Test
    void testSetters() {
        Platform.runLater(() -> {
            aboutView.setVersion("Version 1.0");
            aboutView.setBuildDate("2024-12-01");
            aboutView.setDevelopers("Team Dev");
            aboutView.setDescription("A great app");
            aboutView.setClose("Close");

            assertEquals("Version 1.0", aboutView.getVersion().getText());
            assertEquals("2024-12-01", aboutView.getBuildDate().getText());
            assertEquals("Team Dev", aboutView.getDevelopers().getText());
            assertEquals("A great app", aboutView.getDescription().getText());
            assertEquals("Close", aboutView.getClose().getText());
        });
    }

    @Test
    void testCloseButtonBehaviour() {
        Platform.runLater(() -> {
            aboutView.initialize((AbstractModel) aboutModel, aboutEventHandler);
            Button closeButton = aboutView.getClose();

            closeButton.fire(); // Simula un clic sul pulsante
            verify(aboutEventHandler, times(1)).closeStage(any(Stage.class));
        });
    }
}
