package ch.supsi.os.frontend.controller;

import ch.supsi.os.frontend.model.ImageModel;
import ch.supsi.os.frontend.view.DataView;
import ch.supsi.os.frontend.view.ImageViewerView;

import java.util.List;

public class ImageController {
    private static ImageController myself;
    private static ImageViewerView imageViewer;
    private static ImageModel imageModel;

    public static ImageController getInstance() {
        if (myself == null) {
            myself = new ImageController();
        }
        return myself;
    }

    public ImageController() {
        imageViewer = ImageViewerView.getInstance();
        imageModel = ImageModel.getInstance();
    }
}
