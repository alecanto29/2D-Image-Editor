package ch.supsi.backend.service.transformation;

import ch.supsi.backend.application.TranslationController;
import ch.supsi.backend.domain.PixelModel;

public class FlipUp implements AvTransformationInterface{

    private final static String NAME = "transformation.flipUp";
    TranslationController controller = TranslationController.getInstance();

    public FlipUp() {

    }

    @Override
    public PixelModel[][] apply(PixelModel[][] matrix) {
        int height = matrix.length;
        int width = matrix[0].length;
        PixelModel[][] flippedMatrix = new PixelModel[height][width];

        for (int i = 0; i < height; i++) {
            flippedMatrix[i] = matrix[height - 1 - i]; // Reverse the rows
        }

        return flippedMatrix;
    }

    @Override
    public String getName() {
        return controller.translate(NAME);
    }


}
