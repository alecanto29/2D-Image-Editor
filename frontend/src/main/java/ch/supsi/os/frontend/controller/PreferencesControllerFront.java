package ch.supsi.os.frontend.controller;

import ch.supsi.os.frontend.model.EditorAppModel;
import ch.supsi.os.frontend.model.EditorAppModelInterface;
import ch.supsi.os.frontend.model.TranslationService;
import ch.supsi.os.frontend.view.AdditionalStageInterface;
import ch.supsi.os.frontend.view.PreferencesView;
import javafx.application.Platform;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.stage.Stage;

import java.util.Optional;

public class PreferencesControllerFront implements PreferencesEventHandler{
    private static PreferencesControllerFront myself;
    private final EditorAppModelInterface preferencesModel;
    private final AdditionalStageInterface preferencesView;
    private final TranslationService translationService;
    private final LogControllerFront logController;

    public static PreferencesControllerFront getInstance() {
        if (myself == null) {
            myself = new PreferencesControllerFront();
        }
        return myself;
    }

    public PreferencesControllerFront() {
        this.preferencesModel = EditorAppModel.getInstance();
        this.preferencesView = PreferencesView.getInstance();
        this.translationService = TranslationService.getInstance();
        this.logController = LogControllerFront.getInstance();
    }

    @Override
    public void savePreferences(String selectedLanguage, Stage stage) {

        // Salva le preferenze nel modello
        preferencesModel.savePreferences(selectedLanguage);

        // Mostra il dialogo di riavvio
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle(translationService.translate("preferences.title"));
        alert.setHeaderText(translationService.translate("preferences.header"));

        // Aggiungi pulsanti OK e Annulla
        ButtonType okButton = new ButtonType("Ok", ButtonBar.ButtonData.YES);
        ButtonType cancelButton = new ButtonType(translationService.translate("button.exit"), ButtonBar.ButtonData.CANCEL_CLOSE);
        alert.getButtonTypes().setAll(okButton, cancelButton);

        logController.addMessageToModel(translationService.translate("log.preferences"));


        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent() && result.get() == okButton) {
            stage.close();
        }
    }

    @Override
    public void closePreferences(Stage stage) {
        stage.close();
        logController.addMessageToModel(translationService.translate("log.preferences.close"));
    }


    @Override
    public void preference() {
        preferencesView.getStage().show();
    }
}
