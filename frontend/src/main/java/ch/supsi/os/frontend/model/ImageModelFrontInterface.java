package ch.supsi.os.frontend.model;

import ch.supsi.backend.domain.PixelModel;

public interface ImageModelFrontInterface {
    void ImageAbstraction(String filePath);
    PixelModel[][] getImage();
}
