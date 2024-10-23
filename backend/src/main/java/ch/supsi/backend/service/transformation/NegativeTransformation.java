package ch.supsi.backend.service.transformation;

import ch.supsi.backend.domain.PixelModel;

public class NegativeTransformation implements AvTransformationInterface{

    private final static String NAME = "Negative";

    public NegativeTransformation() {
    }

    @Override
    public PixelModel[][] apply(PixelModel[][] matrix) {
        PixelModel[][] negativeMatrix = new PixelModel[matrix.length][matrix[0].length];

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                PixelModel currentPixel = matrix[i][j];

                if (currentPixel.isGrayscale()) {
                    // For grayscale, invert the grayscale value
                    int invertedGrayscale = 255 - currentPixel.getGrayscale();
                    negativeMatrix[i][j] = new PixelModel(invertedGrayscale);
                } else {
                    // For RGB, invert the R, G, B values
                    int r = currentPixel.getR();
                    int g = currentPixel.getG();
                    int b = currentPixel.getB();

                    int newR = 255 - r;
                    int newG = 255 - g;
                    int newB = 255 - b;

                    // Create a new PixelModel with the negative RGB values
                    negativeMatrix[i][j] = new PixelModel(newR, newG, newB);
                }
            }
        }
        return negativeMatrix;
    }

    @Override
    public String getName() {
        return NAME;
    }


}
