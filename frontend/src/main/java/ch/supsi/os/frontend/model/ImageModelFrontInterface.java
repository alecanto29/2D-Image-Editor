package ch.supsi.os.frontend.model;

import ch.supsi.backend.domain.PixelModel;

import java.util.List;

public interface ImageModelFrontInterface {
    void ImageAbstraction(String filePath);
    PixelModel[][] getImage();
    String getImagePath();
    List<String> getCompatibility();
    void saveImage(String exportPath, PixelModel[][] pixelMatrix);
}
