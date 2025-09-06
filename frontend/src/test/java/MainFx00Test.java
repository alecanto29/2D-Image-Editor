import javafx.scene.Node;
import javafx.scene.control.MenuItem;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ListView;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.testfx.api.FxAssert.verifyThat;
import static org.testfx.matcher.base.NodeMatchers.*;
import static org.testfx.matcher.control.LabeledMatchers.hasText;

public class MainFx00Test extends AbstractMainGUITest {

    @Test
    public void walkThrough() {
        testMenuBar();
        testPreferencesPane();
        testPipeline();
        testImageViewer();
        testTransformationsList();
        testLogSection();
        testAboutPane();
    }

    private void testMenuBar() {
        step("menu bar", () -> {
            verifyThat("#fileMenu", isVisible());
            verifyThat("#preferencesMenu", isVisible());
            verifyThat("#aboutMenu", isVisible());

            // Test file menu items
            clickOn("#fileMenu");
            verifyThat("#openMenuItem", isVisible());
            verifyThat("#saveMenuItem", isVisible());
            verifyThat("#saveAsMenuItem", isVisible());

            verifyThat("#quitMenuItem", isVisible());
            clickOn("#fileMenu"); // Close the menu
        });
    }

    private void testPreferencesPane() {
        step("preferences pane", () -> {
            clickOn("#preferencesMenu");
            clickOn("#preferencesMenuItem");

            verifyThat("#languageText", hasText(translationService.translate("preference.language")));
            verifyThat("#languageComboBox", isVisible());
            verifyThat("#saveButton", isVisible());
            verifyThat("#cancelButton", isVisible());

            ComboBox<String> languageComboBox = lookup("#languageComboBox").queryAs(ComboBox.class);
            Assertions.assertNotNull(languageComboBox);
            Assertions.assertTrue(languageComboBox.getItems().containsAll(List.of("Italiano", "English")));
        });
    }

    private void testPipeline() {
        step("pipeline section", () -> {
            verifyThat("#pipelineLabel", hasText("Pipeline"));
            verifyThat("#pipeline_ListView", isVisible());
            verifyThat("#runButton", isDisabled());
            verifyThat("#anchorPane #cancelButton", isDisabled());
        });
    }

    private void testImageViewer() {
        step("image viewer", () -> {
            verifyThat("#stackPane", isVisible());
            verifyThat("#display", isVisible());
        });
    }

    private void testTransformationsList() {
        step("transformations list", () -> {
            verifyThat("#avTransformationLabel", hasText(translationService.translate("av.trans")));
            verifyThat("#transformations_ListView", isVisible());
        });
    }

    private void testLogSection() {
        step("log section", () -> {
            verifyThat("#logLabel", hasText("Log"));
            verifyThat("#log_listView", isVisible());
        });
    }

    private void testAboutPane() {
        step("about pane", () -> {
            clickOn("#aboutMenu");
            clickOn("#aboutMenuItem");

            verifyThat("#nameText", hasText(translationService.translate("about.name")));
            verifyThat("#versionText", hasText(translationService.translate("about.version")));
            verifyThat("#buildText", hasText(translationService.translate("about.build")));
            verifyThat("#developersText", hasText(translationService.translate("about.developers")));
            verifyThat("#descriptionText", hasText(translationService.translate("about.description")));
            verifyThat("#close", isEnabled());

            clickOn("#aboutPane #close");
        });
    }
}
