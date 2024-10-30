package ch.supsi.os.frontend.controller;

import ch.supsi.os.frontend.model.ImageModelFront;
import ch.supsi.os.frontend.model.ImageModelFrontInterface;
import ch.supsi.os.frontend.model.TranslationService;
import ch.supsi.os.frontend.view.*;
import javafx.application.Platform;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.stage.FileChooser;
import javafx.stage.Stage;


import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.io.File;
import java.util.*;

public class MenuBarController implements MenuBarEventHandler {
    private static MenuBarController myself;

    //MODEL
    private final ImageModelFrontInterface imageModelFront;

    //VIEW
    private final UncontrolledFxView imageView;
    private final ControlledFxView menuBarView;
    private final AdditionalStageInterface aboutView;
    private final AdditionalStageInterface preferencesView;
    private final LogControllerFront logControllerFront;

    //SERVICE
    private final TranslationService translationService;

    public static MenuBarController getInstance() {
        if (myself == null) {
            myself = new MenuBarController();
        }
        return myself;
    }

    public MenuBarController() {
        this.imageModelFront = ImageModelFront.getInstance();

        this.imageView = ImageViewerView.getInstance();
        this.menuBarView = MenuBarView.getInstance();
        this.aboutView = AboutView.getInstance();
        this.preferencesView = PreferencesView.getInstance();
        this.logControllerFront = LogControllerFront.getInstance();
        this.translationService = TranslationService.getInstance();
    }

    @Override
    public void open() {
        FileChooser fileChooser = new FileChooser();
        List<String> compatibilityExtensions = imageModelFront.getExtensions();

        List<String> formattedExtensions = new ArrayList<>();
        for (String ext : compatibilityExtensions) {
            formattedExtensions.add("*." + ext);  // Converte in "*.estensione"
        }

        // Imposta filtri opzionali per i file
        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Immagini", formattedExtensions)
        );

        // Ottieni lo Stage dal MenuBarView
        Stage stage = (Stage) menuBarView.getNode().getScene().getWindow();

        // Mostra la finestra di dialogo per selezionare un file
        File selectedFile = fileChooser.showOpenDialog(stage);

        if (selectedFile != null) {
            String filePath = selectedFile.getAbsolutePath();

            imageModelFront.ImageAbstraction(filePath);
            imageView.update();
            logControllerFront.addMessageToModel(translationService.translate("log.open") + filePath);

        } else {
            System.out.println("Nessun file selezionato.");
        }
    }

    @Override
    public void save() {
        imageModelFront.saveImage(imageModelFront.getImagePath());
        logControllerFront.addMessageToModel(translationService.translate("log.save"));
    }

    @Override
    public void saveAs() {
        List<String> compatibleExtensions = imageModelFront.getExtensions();

        // Crea il file chooser
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Salva come");

        // Aggiungi i formati compatibili come tipi di file
        if (!compatibleExtensions.isEmpty()) {
            // Utilizza un Set per evitare duplicati se le estensioni compatibili sono uguali
            Set<String> uniqueExtensions = new LinkedHashSet<>(compatibleExtensions);

            for (String ext : uniqueExtensions) {
                fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter(ext.toUpperCase() + " files", "*." + ext));
            }
        }

        // Imposta il tipo di file di default
        if (!fileChooser.getExtensionFilters().isEmpty()) {
            fileChooser.setSelectedExtensionFilter(fileChooser.getExtensionFilters().get(0));
        }

        // Ottieni lo Stage dal MenuBarView
        Stage stage = (Stage) menuBarView.getNode().getScene().getWindow();

        // Mostra il file chooser per il salvataggio
        File fileToSave = fileChooser.showSaveDialog(stage);

        if (fileToSave != null) {
            // Costruisci la path completa con l'estensione selezionata
            String filePath = fileToSave.getAbsolutePath();
            String selectedExtension = fileChooser.getSelectedExtensionFilter().getExtensions().get(0).replace("*.", "");

            // Assicurati che la path finale contenga l'estensione corretta
            if (!filePath.endsWith("." + selectedExtension)) {
                filePath += "." + selectedExtension;
            }

            // Salva l'immagine
            try {
                imageModelFront.saveImage(filePath);
                System.out.println("Immagine salvata in formato " + selectedExtension + ": " + filePath);
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            System.out.println("Salvataggio annullato.");
        }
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

    @Override
    public void preference() {
        preferencesView.getStage().show();
    }

    @Override
    public void about() {
        aboutView.getStage().show();
    }


}
