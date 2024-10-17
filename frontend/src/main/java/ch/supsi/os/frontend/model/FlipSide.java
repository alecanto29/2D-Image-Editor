package ch.supsi.os.frontend.model;

public class FlipSide extends AbstractTransformation{

    public FlipSide() {
        this.name = "Flip side-to-side";
    }

    @Override
    public PixelModel[][] apply(PixelModel[][] matrix) {
        return flipSideToSide(matrix);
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
