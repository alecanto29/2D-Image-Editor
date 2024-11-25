package ch.supsi.os.frontend;

import org.junit.jupiter.api.Test;

public class MainFx03Test extends AbstractMainGUITest {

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
            clickOn("#exitMenuItem");
        });
    }

}
