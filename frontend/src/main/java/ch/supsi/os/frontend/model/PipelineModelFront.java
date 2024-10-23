package ch.supsi.os.frontend.model;

import ch.supsi.backend.application.PipelineControllerBack;
import ch.supsi.backend.domain.PixelModel;


public class PipelineModelFront extends AbstractModel implements PipelineModelFrontInterface{
    private static PipelineModelFront myself;
    private PipelineControllerBack pipelineControllerBack;

    public static PipelineModelFront getInstance() {
        if (myself == null) {
            myself = new PipelineModelFront();
        }
        return myself;
    }

    @Override
    public void addTransformation(String transformation) {
        pipelineControllerBack.addTransformation(transformation);
    }

    @Override
    public void clearPipeline(){
        pipelineControllerBack.clearPipeline();
    }

    public void runPipeline(){
        pipelineControllerBack.runPipeline();
    }
}
