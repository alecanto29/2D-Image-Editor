package ch.supsi.os.frontend.view;

import ch.supsi.os.frontend.model.AbstractModel;
import ch.supsi.os.frontend.model.ImageModel;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.image.PixelWriter;
import javafx.scene.image.WritableImage;
import javafx.scene.layout.StackPane;

import java.io.IOException;
import java.net.URL;

public class ImageViewerView implements UncontrolledFxView {
    @FXML
    private ImageView display;
    @FXML
    private StackPane stackPane;

    private static ImageViewerView myself;
    private static ImageModel imageModel;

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
        imageModel = (ImageModel) model;
    }

    @Override
    public Node getNode() {
        return this.stackPane;
    }

    @Override
    public void update() {
        int height = imageModel.getPixelMatrix().length;
        int width = imageModel.getPixelMatrix()[0].length;

        // Crea un WritableImage dalle dimensioni della matrice
        WritableImage writableImage = new WritableImage(width, height);
        PixelWriter pixelWriter = writableImage.getPixelWriter();

        int r, g, b;
        // Scrive i pixel della matrice nell'immagine
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {

                //per ogni pixel sovrascriviamo i valori rgb nelle variabili del metodo locale.
                r = imageModel.getPixelMatrix()[y][x].getR();
                g = imageModel.getPixelMatrix()[y][x].getG();
                b = imageModel.getPixelMatrix()[y][x].getB();

                int argb = (0xFF << 24) | (r << 16) | (g << 8) | b; // Ignoriamo il valore w
                pixelWriter.setArgb(x, y, argb);
            }
        }

        // Visualizza l'immagine in una ImageView
        display.setImage(writableImage);
    }
}
