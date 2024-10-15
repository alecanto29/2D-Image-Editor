package ch.supsi.os.frontend.view;

import ch.supsi.os.frontend.model.AbstractModel;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;

import java.io.IOException;
import java.net.URL;

public class ImageViewerView implements UncontrolledFxView {
    @FXML
    private ImageView display;

    @FXML
    private StackPane stackPane;

    private static ImageViewerView myself;

    public static ImageViewerView getInstance() {
        if (myself == null) {
            myself = new ImageViewerView();

            try {
                URL fxmlUrl = ImageViewerView.class.getResource("/fxml/ImageViewer.fxml");
                if (fxmlUrl != null) {
                    FXMLLoader fxmlLoader = new FXMLLoader(fxmlUrl);
                    fxmlLoader.setController(myself);
                    fxmlLoader.load();
                }

            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        return myself;
    }

    @Override
    public void initialize(AbstractModel model) {
        // Carica l'immagine dal percorso
        Image image = new Image(getClass().getResourceAsStream("/background_trasparency.jpg"));
        // Imposta l'immagine nell'ImageView
        display.setImage(image);
    }

    @Override
    public Node getNode() {
        return this.stackPane;
    }

    @Override
    public void update() {

    }
}
