package ch.supsi.backend.service.transformation;

import ch.supsi.backend.application.TranslationController;
import ch.supsi.backend.domain.PixelModel;

public class RotateTransformation implements AvTransformationInterface{

    private final static String NAME = "transformation.rotate";
    TranslationController controller = TranslationController.getInstance();

    public RotateTransformation() {
    }

    @Override
    public PixelModel[][] apply(PixelModel[][] matrix) {
        int height = matrix.length;
        int width = matrix[0].length;
        PixelModel[][] rotatedMatrix = new PixelModel[width][height]; // Note the swapped dimensions

        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                rotatedMatrix[j][height - 1 - i] = matrix[i][j]; // Rotate 90 degrees clockwise
            }
        }
        return rotatedMatrix;
    }

    @Override
    public String getName() {
        return controller.translate(NAME);
    }


}
