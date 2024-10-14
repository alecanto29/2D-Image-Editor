package ch.supsi.os.frontend.model;

import java.util.ArrayList;
import java.util.List;

public class PipelineModel {
    private List<String> transformations = new ArrayList<>();
    private static PipelineModel instance;

    private PipelineModel() {}

    public static PipelineModel getInstance() {
        if (instance == null) {
            instance = new PipelineModel();
        }
        return instance;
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
