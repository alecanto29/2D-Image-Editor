import javafx.scene.Node;
import org.junit.jupiter.api.Test;
import org.testfx.matcher.control.ComboBoxMatchers;
import org.testfx.matcher.control.LabeledMatchers;
import org.testfx.matcher.control.ListViewMatchers;
import org.testfx.matcher.control.TextMatchers;

import static org.testfx.api.FxAssert.verifyThat;

public class MainFx01Test extends AbstractMainGUITest {

    @Test
    public void walkThrough() {
        testViewWhenChangeLanguage();
    }

    private void testViewWhenChangeLanguage() {
        step("views when change language", () -> {
            // Apri la finestra delle preferenze
            sleep(SLEEP_INTERVAL);
            clickOn("#preferencesMenu");

            // Seleziona una nuova lingua dal ComboBox
            sleep(SLEEP_INTERVAL);
            clickOn("#preferencesMenuItem");
            clickOn("#languageComboBox");
            clickOn("English"); // Cambia con il nome esatto che appare nel tuo ComboBox

            // Verifica che la lingua selezionata sia corretta
            verifyThat("#languageComboBox", ComboBoxMatchers.hasSelectedItem("English"));

            // Clicca sul bottone "Salva" e verifica che appaia un alert generico
            sleep(SLEEP_INTERVAL);
            clickOn("#saveButton");

            verifyThat(".alert", Node::isVisible);

            // Chiudi l'alert
            clickOn(translationService.translate("button.close"));

            // Cambia nuovamente lingua e clicca "Cancella"
            sleep(SLEEP_INTERVAL);
            clickOn("#languageComboBox");
            clickOn("Italiano"); // Cambia con il nome corretto

            verifyThat("#languageComboBox", ComboBoxMatchers.hasSelectedItem("Italiano"));

            sleep(SLEEP_INTERVAL);
            clickOn("#preferencesPane #cancelButton");

            });
    }
}
