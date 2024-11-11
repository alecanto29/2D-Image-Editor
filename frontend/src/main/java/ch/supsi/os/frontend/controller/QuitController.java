package ch.supsi.os.frontend.controller;


import ch.supsi.os.frontend.model.TranslationService;
import javafx.application.Platform;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.stage.Stage;

import java.util.Optional;

public class QuitController implements QuitEventHandler {

    static QuitController myself;
    private final TranslationService translationService;

    public static QuitController getInstance() {
        if (myself == null) {
            myself = new QuitController();
        }
        return myself;
    }

    public QuitController() {
        this.translationService = TranslationService.getInstance();
    }

    @Override
    public void quit() {
        // Crea una finestra di dialogo di conferma
        Alert quitConfirmation = new Alert(Alert.AlertType.CONFIRMATION);
        quitConfirmation.setTitle(translationService.translate("quit.confirm"));
        quitConfirmation.setHeaderText(translationService.translate("quit.sure"));
        quitConfirmation.setContentText(translationService.translate("quit.content"));

        // Aggiungi pulsanti OK e Cancel
        ButtonType okButton = new ButtonType("Ok", ButtonBar.ButtonData.YES);
        ButtonType cancelButton = new ButtonType("Cancel", ButtonBar.ButtonData.CANCEL_CLOSE);
        quitConfirmation.getButtonTypes().setAll(okButton, cancelButton);

        // Mostra la finestra e attendi l'input dell'utente
        Optional<ButtonType> result = quitConfirmation.showAndWait();
        if (result.isPresent() && result.get() == okButton) {
            // Se l'utente ha scelto "Ok", chiudi l'applicazione
            Platform.exit();
        } else {
            // Se l'utente ha scelto "Cancel" o chiude il dialogo, non fare nulla
            quitConfirmation.close();
        }
    }

    @Override
    public void setStage(Stage stage) {
    }
}
