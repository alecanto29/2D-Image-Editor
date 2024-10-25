package ch.supsi.os.frontend.controller;

import ch.supsi.os.frontend.model.ImageModelFront;
import ch.supsi.os.frontend.model.ImageModelFrontInterface;
import ch.supsi.os.frontend.view.*;
import javafx.stage.FileChooser;
import javafx.stage.Stage;


import java.io.File;

public class MenuBarController implements MenuBarEventHandler {
    private static MenuBarController myself;

    //MODEL
    private final ImageModelFrontInterface imageModelFront;

    //VIEW
    private UncontrolledFxView imageView;
    private ControlledFxView menuBarView;
    private AdditionalStageInterface aboutView;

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
        this.aboutView = AboutView.getInstance();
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

    }

    @Override
    public void saveAs() {

    }

    @Override
    public void quit() {

    }

    @Override
    public void preference() {

    }

    @Override
    public void about() {
        aboutView.getStage().show();
    }


}
