package ch.supsi.backend.domain;

public interface ImageModelBackInterface {
    PixelModel[][] getPixelMatrix();
    void setPixelMatrix(String path);
    void updatePixelMatrix(PixelModel[][] newPixelMatrix);
}
