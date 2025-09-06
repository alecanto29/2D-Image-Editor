import javafx.scene.Node;
import org.junit.jupiter.api.Test;

import static org.testfx.api.FxAssert.verifyThat;

public class MainFx02Test extends AbstractMainGUITest {

    @Test
    public void walkThrough() {
        testExit();
    }

    private void testExit() {
        step("exit", () -> {
            // open menu
            sleep(SLEEP_INTERVAL);
            clickOn("#fileMenu");

            sleep(SLEEP_INTERVAL);
            clickOn("#quitMenuItem");

            verifyThat(".alert", Node::isVisible);

            // Chiudi l'alert
            clickOn(translationService.translate("button.close"));

            clickOn("#fileMenu");

            sleep(SLEEP_INTERVAL);
            clickOn("#quitMenuItem");
            clickOn("Ok");
        });
    }

}
