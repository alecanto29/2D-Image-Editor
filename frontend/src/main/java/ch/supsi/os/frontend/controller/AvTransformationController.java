package ch.supsi.os.frontend.controller;


import ch.supsi.os.frontend.model.PipelineModelFront;
import ch.supsi.os.frontend.model.PipelineModelFrontInterface;
import ch.supsi.os.frontend.view.ControlledFxView;
import ch.supsi.os.frontend.view.PipelineView;
import ch.supsi.os.frontend.view.UncontrolledFxView;

public class AvTransformationController implements AvTrasformationEventHandler{

    private static AvTransformationController myself;
    private final PipelineModelFrontInterface pipeline;

    private final ControlledFxView pipelineView;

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
