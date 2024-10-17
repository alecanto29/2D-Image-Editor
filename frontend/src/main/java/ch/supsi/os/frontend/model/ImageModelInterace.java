package ch.supsi.os.frontend.model;

import java.io.IOException;
import java.util.Scanner;

public interface ImageModelInterace {
    PixelModel[][] getPixelMatrix();
    String getImagePath();

    void loadPNM(String imagePath);
    void reconstructAndSaveImage(PixelModel[][] pixelMatrix, String outputFilePath, String format) throws IOException;
    public void setPixelMatrix(PixelModel[][] pixelMatrix);
}
