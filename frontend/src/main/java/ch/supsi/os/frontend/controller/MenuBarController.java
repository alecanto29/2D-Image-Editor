package ch.supsi.os.frontend.controller;

import ch.supsi.backend.application.ImageControllerBack;
import ch.supsi.os.frontend.model.ImageModelFront;
import ch.supsi.os.frontend.model.ImageModelFrontInterface;
import ch.supsi.os.frontend.model.MenuBarEventHandler;
import ch.supsi.os.frontend.view.ControlledFxView;
import ch.supsi.os.frontend.view.ImageViewerView;
import ch.supsi.os.frontend.view.MenuBarView;
import ch.supsi.os.frontend.view.UncontrolledFxView;
import javafx.stage.FileChooser;
import javafx.stage.Stage;


import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class MenuBarController implements MenuBarEventHandler {
    private static MenuBarController myself;

    //MODEL
    private final ImageModelFrontInterface imageModelFront;

    //VIEW
    private UncontrolledFxView imageView;
    private ControlledFxView menuBarView;

    public static MenuBarController getInstance() {
        if (myself == null) {
            myself = new MenuBarController();
        }
        return myself;
    }

    public MenuBarController() {
        imageModelFront = ImageModelFront.getInstance();
        this.imageView = ImageViewerView.getInstance();
        this.menuBarView = MenuBarView.getInstance();
    }

    @Override
    public void open() {
        FileChooser fileChooser = new FileChooser();

        // Imposta filtri opzionali per i file
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Immagini", "*.pbm", "*.pgm", "*.ppm"));

        // Ottieni lo Stage dal MenuBarView
        Stage stage = (Stage) menuBarView.getNode().getScene().getWindow();

        // Mostra la finestra di dialogo per selezionare un file
        File selectedFile = fileChooser.showOpenDialog(stage);

        if (selectedFile != null) {
            String filePath = selectedFile.getAbsolutePath();

            imageModelFront.ImageAbstraction(filePath);
            imageView.update();

        } else {
            System.out.println("Nessun file selezionato.");
        }
    }

    @Override
    public void save() {
        imageModelFront.saveImage(imageModelFront.getImagePath(), imageModelFront.getImage());
    }

    @Override
    public void saveAs() {
        List<String> compatibleExtensions = imageModelFront.getCompatibility();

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
                imageModelFront.saveImage(filePath, imageModelFront.getImage());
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

    }

    @Override
    public void preference() {

    }

    @Override
    public void about() {

    }


}
