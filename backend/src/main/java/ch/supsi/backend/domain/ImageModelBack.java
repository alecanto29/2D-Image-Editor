package ch.supsi.backend.domain;

import ch.supsi.backend.dataAccess.ImageIO;

public class ImageModelBack implements ImageModelBackInterface {

    private PixelModel [][] pixelMatrix;
    private final ImageIO imageIO;
    private static ImageModelBack myself;

    public static ImageModelBack getInstance() {
        if (myself == null) {
            myself = new ImageModelBack();
        }
        return myself;
    }

    public ImageModelBack() {
        imageIO = ImageIO.getInstance();
    }

    @Override
    public void setPixelMatrix(String path) {
        this.pixelMatrix = imageIO.load(path);
    }

    public PixelModel[][] getPixelMatrix() {
        return pixelMatrix;
    }

    public void updatePixelMatrix(PixelModel[][] newPixelMatrix) {
        this.pixelMatrix = newPixelMatrix;
    }

    public void printMatrix(PixelModel[][] matrix) {
        for (PixelModel[] row : matrix) {
            for (PixelModel pixel : row) {
                System.out.print(pixel.toString() + " ");
            }
            System.out.println();
        }
    }

}















