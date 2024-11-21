package ch.supsi.os.frontend.controller;

import ch.supsi.os.frontend.model.EditorAppModel;
import ch.supsi.os.frontend.model.EditorAppModelInterface;
import ch.supsi.os.frontend.model.TranslationService;
import ch.supsi.os.frontend.util.AlertManager;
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
    private final AlertManager alertManager;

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
        this.alertManager = AlertManager.getInstance();
    }

    @Override
    public void savePreferences(String selectedLanguage, Stage stage) {

        if(alertManager.alertStage(translationService.translate("preferences.title"),
                translationService.translate("preferences.header"),
                translationService.translate("preferences.content"))) {

            // Salva le preferenze nel modello
            preferencesModel.savePreferences(selectedLanguage);
            // avvisa sul log
            logController.addMessageToModel(translationService.translate("log.preferencesSaved"));
            //chiudi stage
            stage.close();
        } else {
            logController.addMessageToModel(translationService.translate("log.preferencesNotSaved"));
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
