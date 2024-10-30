package ch.supsi.os.frontend.model;

import ch.supsi.backend.application.PipelineControllerBack;

import java.util.List;


public class PipelineModelFront extends AbstractModel implements PipelineModelFrontInterface{
    private static PipelineModelFront myself;
    private final PipelineControllerBack pipelineControllerBack;

    public static PipelineModelFront getInstance() {
        if (myself == null) {
            myself = new PipelineModelFront();
        }
        return myself;
    }

    public PipelineModelFront() {
        pipelineControllerBack = PipelineControllerBack.getInstance();
    }

    @Override
    public void addTransformation(String transformation) {
        pipelineControllerBack.addTransformation(transformation);
    }

    @Override
    public void clearPipeline(){
        pipelineControllerBack.clearPipeline();
    }

    @Override
    public List<String> transformationsInPipeline(){
        return pipelineControllerBack.getNames();
    }

    public void runPipeline(){
        pipelineControllerBack.runPipeline();
    }
}
