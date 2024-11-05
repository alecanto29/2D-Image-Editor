package ch.supsi.os.frontend.controller;

import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.stage.Stage;

import java.util.Optional;

public class QuitController implements QuitEventHandler {

    private static QuitController myself;
    private Stage primaryStage;

    private QuitController(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }

    public static QuitController getInstance(Stage primaryStage) {
        if (myself == null) {
            myself = new QuitController(primaryStage);
        } else if (primaryStage != null) {
            // Se già esiste un'istanza, aggiorna il primary stage se passato come parametro
            myself.primaryStage = primaryStage;
        }
        return myself;
    }

    @Override
    public void quit() {
        Alert quitConfirmation = new Alert(Alert.AlertType.CONFIRMATION);
        quitConfirmation.setTitle("Conferma uscita");
        quitConfirmation.setHeaderText("Sei sicuro di voler uscire?");
        quitConfirmation.setContentText("Vuoi veramente chiudere l'applicazione?");

        Optional<ButtonType> result = quitConfirmation.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            if (primaryStage != null) {
                primaryStage.close();
            }
        } else {
            quitConfirmation.close();
        }
    }
}
