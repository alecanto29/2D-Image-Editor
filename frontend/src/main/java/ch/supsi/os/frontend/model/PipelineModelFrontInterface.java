package ch.supsi.os.frontend.model;

import ch.supsi.backend.domain.PixelModel;

public interface PipelineModelFrontInterface {
     void addTransformation(String transformation);
     void clearPipeline();
     void runPipeline();
}
