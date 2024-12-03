package ch.supsi.os.frontend.controller;

import javafx.stage.Stage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import javafx.application.Platform;
import org.testfx.framework.junit5.ApplicationTest;


public class AboutControllerTest extends ApplicationTest {

    private AboutController aboutController;

    @Override
    public void start(Stage stage) {
    }

    @BeforeEach
    public void setUp() {
        Platform.runLater(() -> {
            aboutController = AboutController.getInstance();
        });
        waitForFxEvents();
    }

    @Test
    public void testGetInstance() {
        Platform.runLater(() -> {
            assertNotNull(aboutController, "AboutController should not be null");
        });
        waitForFxEvents();
    }

    @Test
    public void testAboutViewInitialization() {
        Platform.runLater(() -> {
            assertNotNull(aboutController.getAboutView(), "AboutView should not be null");
            assertNotNull(aboutController.getAboutView().getStage(), "Stage of AboutView should not be null");
        });
        waitForFxEvents();
    }

    private void waitForFxEvents() {
        try {
            Thread.sleep(200);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}