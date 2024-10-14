package ch.supsi.os.frontend.model;

public class TrasformationModel extends AbstractModel{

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

    public static PixelModel[][] flipUpsideDown(PixelModel[][] matrix) {
        int height = matrix.length;
        int width = matrix[0].length;
        PixelModel[][] flippedMatrix = new PixelModel[height][width];

        for (int i = 0; i < height; i++) {
            flippedMatrix[i] = matrix[height - 1 - i]; // Reverse the rows
        }

        return flippedMatrix;
    }

    public static PixelModel[][] flipSideToSide(PixelModel[][] matrix) {
        int height = matrix.length;
        int width = matrix[0].length;
        PixelModel[][] flippedMatrix = new PixelModel[height][width];

        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                flippedMatrix[i][j] = matrix[i][width - 1 - j]; // Reverse the columns within each row
            }
        }

        return flippedMatrix;
    }

}
