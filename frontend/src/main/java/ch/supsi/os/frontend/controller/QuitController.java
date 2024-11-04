package ch.supsi.os.frontend.controller;


import javafx.application.Platform;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;

import java.util.Optional;

public class QuitController implements QuitEventHandler {

    static QuitController myself;

    public static QuitController getInstance() {
        if (myself == null) {
            myself = new QuitController();
        }
        return myself;
    }

    @Override
    public void quit() {
        // Crea una finestra di dialogo di conferma
        Alert quitConfirmation = new Alert(Alert.AlertType.CONFIRMATION);
        quitConfirmation.setTitle("Conferma uscita");
        quitConfirmation.setHeaderText("Sei sicuro di voler uscire?");
        quitConfirmation.setContentText("Vuoi veramente chiudere l'applicazione?");

        // Mostra la finestra e attendi l'input dell'utente
        Optional<ButtonType> result = quitConfirmation.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            // Se l'utente ha scelto "OK", chiudi l'applicazione
            Platform.exit();
        } else {
            // Se l'utente ha scelto "Cancel" o chiude il dialogo, non fare nulla
            quitConfirmation.close();
        }
    }
}
