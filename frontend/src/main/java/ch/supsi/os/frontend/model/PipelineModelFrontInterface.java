package ch.supsi.os.frontend.model;

import ch.supsi.backend.domain.PixelModel;

import java.util.List;

public interface PipelineModelFrontInterface {
     void addTransformation(String transformation);
     void clearPipeline();
     void runPipeline();
     List<String> transformationsInPipeline();
}
