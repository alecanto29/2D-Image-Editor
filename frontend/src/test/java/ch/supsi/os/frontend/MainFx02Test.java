package ch.supsi.os.frontend;

import org.junit.jupiter.api.Test;
import org.testfx.matcher.base.NodeMatchers;

import static org.testfx.api.FxAssert.verifyThat;

public class MainFx02Test extends AbstractMainGUITest {

    //private final LocalizationModel localizationModel = LocalizationModel.instance();

    @Test
    public void walkThrough() {
        testViewWhenHelp();
        testViewWhenAbout();
    }

    private void testViewWhenHelp() {
        step("views when help", () -> {
            // open menu
            sleep(SLEEP_INTERVAL);
            clickOn("#helpMenu");

            sleep(SLEEP_INTERVAL);
            clickOn("#helpMenuItem");

            verifyThat("#helpPopup", NodeMatchers.isVisible());

            sleep(SLEEP_INTERVAL);
            clickOn("#helpPopupOkButton");
        });
    }

    private void testViewWhenAbout() {
        step("views when about", () -> {
            // open menu
            sleep(SLEEP_INTERVAL);
            clickOn("#helpMenu");

            sleep(SLEEP_INTERVAL);
            clickOn("#aboutMenuItem");

            verifyThat("#aboutPopup", NodeMatchers.isVisible());

            sleep(SLEEP_INTERVAL);
            clickOn("#aboutPopupOkButton");
        });
    }

}
