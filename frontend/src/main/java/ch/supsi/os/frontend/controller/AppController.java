package ch.supsi.os.frontend.controller;

import ch.supsi.os.frontend.model.ImageModel;
import ch.supsi.os.frontend.model.ImageModelInterace;
import ch.supsi.os.frontend.model.MenuBarEventHandler;
import ch.supsi.os.frontend.view.*;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.util.List;

public class AppController implements MenuBarEventHandler {
    private static AppController myself;

    private ImageModelInterace imageModel = ImageModel.getInstance();
    private UncontrolledFxView imageView;
    private ControlledFxView menuBarView;

    //private List<DataView> views;

    public static AppController getInstance() {
        if (myself == null) {
            myself = new AppController();
        }
        return myself;
    }

    public void initialize() {
        this.imageView = ImageViewerView.getInstance();
        this.menuBarView = MenuBarView.getInstance();
    }
    @Override
    public void open() {
        FileChooser fileChooser = new FileChooser();

        // Imposta filtri opzionali per i file
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Immagini", "*.png", "*.jpg", "*.jpeg", "*.ppm"));

        // Ottieni lo Stage dal MenuBarView
        Stage stage = (Stage) menuBarView.getNode().getScene().getWindow();

        // Mostra la finestra di dialogo per selezionare un file
        File selectedFile = fileChooser.showOpenDialog(stage);

        if (selectedFile != null) {
            String filePath = selectedFile.getAbsolutePath();
            imageModel.loadPNM(filePath);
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

    }


}
