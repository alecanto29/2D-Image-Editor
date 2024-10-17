package ch.supsi.os.frontend.model;

public class FlipUp extends AbstractTransformation{

    public FlipUp() {
        this.name = "Flip upside-down";
    }

    @Override
    public PixelModel[][] apply(PixelModel[][] matrix) {
        return flipUpsideDown(matrix);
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

}
