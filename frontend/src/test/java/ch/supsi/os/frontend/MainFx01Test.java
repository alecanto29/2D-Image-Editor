package ch.supsi.os.frontend;

import org.junit.jupiter.api.Test;
import org.testfx.matcher.control.TextInputControlMatchers;

import static org.testfx.api.FxAssert.verifyThat;

public class MainFx01Test extends AbstractMainGUITest {

    @Test
    public void walkThrough() {
        testViewWhenDoSomething();
        testViewWhenDoSomethingElse();
    }

    private void testViewWhenDoSomething() {
        step("views when do something", () -> {
            // open menu
            sleep(SLEEP_INTERVAL);
            clickOn("#editMenu");

            sleep(SLEEP_INTERVAL);
            clickOn("#doMenuItem");

            verifyThat("#mainView",TextInputControlMatchers.hasText(
                    "Something was done" + System.lineSeparator())
            );

            verifyThat("#consoleView",TextInputControlMatchers.hasText(
                    "Language set to English" + System.lineSeparator() +
                    "Something was done" + System.lineSeparator())
            );

            sleep(SLEEP_INTERVAL);
            clickOn("#doToolBarButton");

            verifyThat("#mainView",TextInputControlMatchers.hasText(
                    "Something was done" + System.lineSeparator() +
                    "Something was done" + System.lineSeparator()
            ));
            verifyThat("#consoleView",TextInputControlMatchers.hasText(
                    "Language set to English" + System.lineSeparator() +
                    "Something was done" + System.lineSeparator() +
                    "Something was done" + System.lineSeparator()
            ));
        });
    }

    private void testViewWhenDoSomethingElse() {
        step("views when do something else", () -> {
            // open menu
            sleep(SLEEP_INTERVAL);
            clickOn("#editMenu");

            sleep(SLEEP_INTERVAL);
            clickOn("#doElseMenuItem");

            verifyThat("#mainView",TextInputControlMatchers.hasText(
                    "Something was done" + System.lineSeparator() +
                    "Something was done" + System.lineSeparator() +
                    "Something else was done" + System.lineSeparator()
            ));
            verifyThat("#consoleView",TextInputControlMatchers.hasText(
                    "Language set to English" + System.lineSeparator() +
                    "Something was done" + System.lineSeparator() +
                    "Something was done" + System.lineSeparator() +
                    "Something else was done" + System.lineSeparator()
            ));

            sleep(SLEEP_INTERVAL);
            clickOn("#doElseToolBarButton");

            verifyThat("#mainView",TextInputControlMatchers.hasText(
                    "Something was done" + System.lineSeparator() +
                    "Something was done" + System.lineSeparator() +
                    "Something else was done" + System.lineSeparator() +
                    "Something else was done" + System.lineSeparator()
            ));
            verifyThat("#consoleView",TextInputControlMatchers.hasText(
                    "Language set to English" + System.lineSeparator() +
                    "Something was done" + System.lineSeparator() +
                    "Something was done" + System.lineSeparator() +
                    "Something else was done" + System.lineSeparator() +
                    "Something else was done" + System.lineSeparator()
            ));
        });
    }

}
