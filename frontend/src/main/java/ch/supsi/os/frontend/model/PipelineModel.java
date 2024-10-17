package ch.supsi.os.frontend.model;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class PipelineModel extends AbstractModel{
    private List<AbstractTransformation> transformations = new ArrayList<>();
    private static PipelineModel myself;

    private PipelineModel() {}

    public static PipelineModel getInstance() {
        if (myself == null) {
            myself = new PipelineModel();
        }
        return myself;
    }

    public void addTransformation(AbstractTransformation transformation) {
        transformations.add(transformation);
    }

    public List<AbstractTransformation> getTransformations() {
        return transformations;
    }

    public void clearPipeline() {
        transformations.clear();
    }

    public PixelModel[][] runPipeline(PixelModel[][] imageMatrix) {
        for (AbstractTransformation transformation : transformations) {
            imageMatrix = transformation.apply(imageMatrix);
            System.out.println(transformation.name);
        }
        return imageMatrix;
    }
}
