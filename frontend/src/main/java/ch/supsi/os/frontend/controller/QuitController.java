package ch.supsi.os.frontend.controller;


import ch.supsi.os.frontend.model.TranslationService;
import ch.supsi.os.frontend.util.AlertManager;
import ch.supsi.os.frontend.util.StageManager;
import javafx.application.Platform;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.stage.Stage;

import java.util.Optional;

public class QuitController implements QuitEventHandler {

    static QuitController myself;
    private final TranslationService translationService;
    private final AlertManager alert;
    private final StageManager stageManager;

    public static QuitController getInstance() {
        if (myself == null) {
            myself = new QuitController();
        }
        return myself;
    }

    public QuitController() {
        this.translationService = TranslationService.getInstance();
        this.alert = AlertManager.getInstance();
        this.stageManager = StageManager.getInstance();
    }

    @Override
    public void quit() {
        if(alert.alertStage(translationService.translate("quit.confirm"),
                translationService.translate("quit.header"),
                translationService.translate("quit.content"))) {

            stageManager.closeAllStages();
        }
    }

    @Override
    public void setStage(Stage stage) {
    }
}
