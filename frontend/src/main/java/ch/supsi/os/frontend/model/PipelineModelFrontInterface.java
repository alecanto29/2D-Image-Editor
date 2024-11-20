package ch.supsi.os.frontend.model;

import java.util.List;

public interface PipelineModelFrontInterface {
     void addTransformation(String transformation);
     void clearPipeline();
     void runPipeline();
     List<String> transformationsInPipeline();
}
