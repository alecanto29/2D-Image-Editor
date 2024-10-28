package ch.supsi.os.frontend.controller;

import ch.supsi.os.frontend.MainFX;
import ch.supsi.os.frontend.model.PreferencesModel;
import ch.supsi.os.frontend.model.PreferencesModelInterface;
import ch.supsi.os.frontend.model.TranslationService;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.stage.Stage;

import java.util.Optional;
import java.util.prefs.Preferences;

public class PreferencesController implements PreferencesEventHandler{
    private static PreferencesController myself;
    private final PreferencesModelInterface preferencesModel;

    //SERVICE
    private final TranslationService translationService;

    public static PreferencesController getInstance() {
        if (myself == null) {
            myself = new PreferencesController();
        }
        return myself;
    }

    public PreferencesController() {
        this.preferencesModel = PreferencesModel.getInstance();
        this.translationService = TranslationService.getInstance();
    }

    @Override
    public void savePreferences(String selectedTheme, String selectedLanguage, Stage stage) {

        // Salva le preferenze nel modello
        preferencesModel.savePreferences(selectedTheme, selectedLanguage);

        // Mostra il dialogo di riavvio
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Riavvio necessario");
        alert.setHeaderText("Le modifiche per essere applicate necessitano il riavvio del programma.");
        ButtonType okButton = new ButtonType("Ok", ButtonBar.ButtonData.YES);
        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent() && result.get().equals(okButton)) {
            Platform.exit();
            alert.close();
            stage.close();
        }
    }
}
