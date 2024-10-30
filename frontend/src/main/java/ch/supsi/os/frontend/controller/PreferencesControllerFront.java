package ch.supsi.os.frontend.controller;

import ch.supsi.os.frontend.model.EditorAppModel;
import ch.supsi.os.frontend.model.EditorAppModelInterface;
import javafx.application.Platform;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.stage.Stage;

import java.util.Optional;

public class PreferencesControllerFront implements PreferencesEventHandler{
    private static PreferencesControllerFront myself;
    private final EditorAppModelInterface preferencesModel;

    public static PreferencesControllerFront getInstance() {
        if (myself == null) {
            myself = new PreferencesControllerFront();
        }
        return myself;
    }

    public PreferencesControllerFront() {
        this.preferencesModel = EditorAppModel.getInstance();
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
        if (result.isPresent() && result.get().getText().equals("OK")) {
            stage.close();
        }
    }
}
