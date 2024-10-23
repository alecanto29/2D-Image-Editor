package ch.supsi.os.frontend.controller;


import ch.supsi.os.frontend.model.PipelineModelFront;
import ch.supsi.os.frontend.view.PipelineView;

public class AvTransformationController implements AvTrasformationEventHandler{

    private static AvTransformationController myself;
    private final PipelineModelFront pipeline;

    private final PipelineView pipelineView;

    public static AvTransformationController getInstance() {
        if (myself == null) {
            myself = new AvTransformationController();
        }
        return myself;
    }

    public AvTransformationController() {
        this.pipeline = PipelineModelFront.getInstance();
        this.pipelineView = PipelineView.getInstance();
    }

    @Override
    public void addTrasformation(String trasformation){
        pipeline.addTransformation(trasformation);
        pipelineView.update();
    }
}
