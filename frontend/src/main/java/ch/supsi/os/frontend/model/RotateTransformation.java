package ch.supsi.os.frontend.model;

public class RotateTransformation extends AbstractTransformation{

    public RotateTransformation() {
        this.name = "Rotate90";
    }

    @Override
    public PixelModel[][] apply(PixelModel[][] matrix) {
        return rotate90(matrix);
    }

    public static PixelModel[][] rotate90(PixelModel[][] imageMatrix) {
        int height = imageMatrix.length;
        int width = imageMatrix[0].length;
        PixelModel[][] rotatedMatrix = new PixelModel[width][height]; // Note the swapped dimensions

        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                rotatedMatrix[j][height - 1 - i] = imageMatrix[i][j]; // Rotate 90 degrees clockwise
            }
        }
        return rotatedMatrix;
    }

}
