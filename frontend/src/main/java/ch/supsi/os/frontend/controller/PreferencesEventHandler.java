package ch.supsi.os.frontend.controller;
import javafx.stage.Stage;

public interface PreferencesEventHandler extends EventHandler {
    void savePreferences(String selectedTheme, String selectedLanguage, Stage stage);
}
