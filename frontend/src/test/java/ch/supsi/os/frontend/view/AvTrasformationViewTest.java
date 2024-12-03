package ch.supsi.os.frontend.view;

import ch.supsi.os.frontend.controller.AvTrasformationEventHandler;
import ch.supsi.os.frontend.model.AvTransformationModelFront;
import javafx.application.Platform;
import javafx.scene.Parent;
import javafx.scene.control.ListView;
import javafx.scene.control.Label;
import javafx.scene.input.MouseButton;
import javafx.stage.Stage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.testfx.framework.junit5.ApplicationTest;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class AvTrasformationViewTest extends ApplicationTest {
    private AvTrasformationView view;
    private AvTransformationModelFront mockModel;
    private AvTrasformationEventHandler mockEventHandler;

    @Override
    public void start(Stage stage) {
        // Mocking the model and event handler
        mockModel = mock(AvTransformationModelFront.class);
        mockEventHandler = mock(AvTrasformationEventHandler.class);

        // Initialize the view
        view = AvTrasformationView.getInstance();
        view.initialize(mockModel, mockEventHandler);

        stage.setScene(new javafx.scene.Scene((Parent) view.getNode()));
        stage.show();
    }

    @BeforeEach
    void setUp() {
        Platform.runLater(() -> {
            // Reset the mock objects before each test
            reset(mockModel, mockEventHandler);
        });
    }

    @Test
    void testInitializeView() {
        Platform.runLater(() -> {
            assertNotNull(view);
            assertNotNull(view.getNode());
            assertTrue(view.getNode().isVisible());
        });
    }

    @Test
    void testUpdateListView() {
        Platform.runLater(() -> {
            // Mock transformations
            Map<String, String> transformations = new HashMap<>();
            transformations.put("t1", "Transformation 1");
            transformations.put("t2", "Transformation 2");
            when(mockModel.getNamesId()).thenReturn(transformations);

            // Trigger the update
            view.update();

            ListView<?> listView = lookup("#transformations_ListView").query();
            assertEquals(2, listView.getItems().size());
        });
    }

    @Test
    void testAddTransformationButton() {
        Platform.runLater(() -> {
            // Mock a single transformation
            Map<String, String> transformations = new HashMap<>();
            transformations.put("t1", "Test Transformation");
            when(mockModel.getNamesId()).thenReturn(transformations);

            // Trigger the update
            view.update();

            // Click the "+" button
            clickOn(".plus-button", MouseButton.PRIMARY);

            // Verify that the event handler was triggered
            verify(mockEventHandler, times(1)).addTrasformation("t1", "Test Transformation");
        });
    }

    @Test
    void testEnableDisableListView() {
        Platform.runLater(() -> {
            view.enableListView(true);
            assertTrue(view.getNode().isDisable());

            view.enableListView(false);
            assertFalse(view.getNode().isDisable());
        });
    }

    @Test
    void testSetLabelText() {
        Platform.runLater(() -> {
            Label label = lookup("#avTransformationLabel").query();
            view.setAvTransformationLabel("New Label");
            assertEquals("New Label", label.getText());
        });
    }
}
