package ch.supsi.os.frontend;

import com.sun.javafx.scene.control.ContextMenuContent;
import javafx.scene.control.MenuItem;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.testfx.matcher.control.TextInputControlMatchers;

import static org.testfx.api.FxAssert.verifyThat;
import static org.testfx.matcher.base.NodeMatchers.isEnabled;
import static org.testfx.matcher.base.NodeMatchers.isVisible;

public class MainFx00Test extends AbstractMainGUITest {

    @Test
    public void walkThrough() {
        testMainScene();
        testFileMenu();
        testEditMenu();
        testHelpMenu();
        testToolBar();
    }

    private void testMainScene() {
        step("main scene", () -> {
            verifyThat("#fileMenu", isVisible());
            verifyThat("#editMenu", isVisible());
            verifyThat("#helpMenu", isVisible());
            verifyThat("#mainView", TextInputControlMatchers.hasText(""));
            verifyThat("#consoleView", TextInputControlMatchers.hasText("Language set to English" + System.lineSeparator()));
        });
    }

    private void testFileMenu() {
        step("file menu", () -> {
            // open menu
            sleep(SLEEP_INTERVAL);
            clickOn("#fileMenu");
            sleep(SLEEP_INTERVAL);

            MenuItem exitMenuItem = lookup("#exitMenuItem").queryAs(ContextMenuContent.MenuItemContainer.class).getItem();
            Assertions.assertTrue(exitMenuItem.isVisible());
            Assertions.assertFalse(exitMenuItem.isDisable());

            // close menu
            sleep(SLEEP_INTERVAL);
            clickOn("#fileMenu");
        });
    }

    private void testEditMenu() {
        step("edit menu", () -> {
            // open menu
            sleep(SLEEP_INTERVAL);
            clickOn("#editMenu");
            sleep(SLEEP_INTERVAL);

            MenuItem doMenuItem = lookup("#doMenuItem").queryAs(ContextMenuContent.MenuItemContainer.class).getItem();
            Assertions.assertTrue(doMenuItem.isVisible());
            Assertions.assertFalse(doMenuItem.isDisable());

            MenuItem doElseMenuItem = lookup("#doElseMenuItem").queryAs(ContextMenuContent.MenuItemContainer.class).getItem();
            Assertions.assertTrue(doElseMenuItem.isVisible());
            Assertions.assertFalse(doElseMenuItem.isDisable());

            // close menu
            sleep(SLEEP_INTERVAL);
            clickOn("#editMenu");
        });
    }

    private void testHelpMenu() {
        step("help menu", () -> {
            // open menu
            sleep(SLEEP_INTERVAL);
            clickOn("#helpMenu");
            sleep(SLEEP_INTERVAL);

            MenuItem helpMenuItem = lookup("#helpMenuItem").queryAs(ContextMenuContent.MenuItemContainer.class).getItem();
            Assertions.assertTrue(helpMenuItem.isVisible());
            Assertions.assertFalse(helpMenuItem.isDisable());

            MenuItem aboutMenuItem = lookup("#aboutMenuItem").queryAs(ContextMenuContent.MenuItemContainer.class).getItem();
            Assertions.assertTrue(aboutMenuItem.isVisible());
            Assertions.assertFalse(aboutMenuItem.isDisable());

            // close menu
            sleep(SLEEP_INTERVAL);
            clickOn("#helpMenu");
        });
    }

    private void testToolBar() {
        step("tool bar", () -> {
            // toolbar
            sleep(SLEEP_INTERVAL);
            verifyThat("#doToolBarButton", isVisible());
            verifyThat("#doToolBarButton", isEnabled());

            verifyThat("#doElseToolBarButton", isVisible());
            verifyThat("#doElseToolBarButton", isEnabled());
        });
    }

}
