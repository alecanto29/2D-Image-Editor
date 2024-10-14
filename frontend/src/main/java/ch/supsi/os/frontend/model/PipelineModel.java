package ch.supsi.os.frontend.model;

import java.util.ArrayList;
import java.util.List;

public class PipelineModel extends AbstractModel{
    private List<String> transformations = new ArrayList<>();
    private static PipelineModel myself;

    private PipelineModel() {}

    public static PipelineModel getInstance() {
        if (myself == null) {
            myself = new PipelineModel();
        }
        return myself;
    }

    public void addTransformation(String transformation) {
        transformations.add(transformation);
    }

    public List<String> getTransformations() {
        return transformations;
    }

    public void clearPipeline() {
        transformations.clear();
    }
}
