package ch.supsi.backend.domain;

import java.util.List;

public interface ImageModelBackInterface {
    PixelModel[][] getPixelMatrix();
    String getImagePath();
    void setPixelMatrix(String path);
    void updatePixelMatrix(PixelModel[][] newPixelMatrix);
    List<String> getExtensions();
    void saveImage(String exportPath);
}
