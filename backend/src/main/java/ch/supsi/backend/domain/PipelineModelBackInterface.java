package ch.supsi.backend.domain;

import ch.supsi.backend.service.transformation.AvTransformationInterface;

import java.util.List;

public interface PipelineModelBackInterface {
    List<String> getTransformationsNames();
    void addTransformation(AvTransformationInterface transformation);
    void clearPipeline();
    PixelModel[][] runPipeline(PixelModel[][] imageMatrix);
}
