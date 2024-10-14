package ch.supsi.os.frontend.view;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.net.URL;
import java.util.ResourceBundle;

public class ImageViewerView implements Initializable {
    @FXML
    private ImageView display;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        // Carica l'immagine dal percorso
        Image image = new Image(getClass().getResourceAsStream("/background_trasparency.jpg"));
        // Imposta l'immagine nell'ImageView
        display.setImage(image);
    }
}
