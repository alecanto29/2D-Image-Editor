package ch.supsi.os.frontend.controller;


public class AvTransformationController implements AvTrasformationEventHandler{

    private static AvTransformationController myself;
    private final PipelineController pipelineController;

    public static AvTransformationController getInstance() {
        if (myself == null) {
            myself = new AvTransformationController();
        }
        return myself;
    }

    public AvTransformationController() {
        this.pipelineController = PipelineController.getInstance();
    }

    @Override
    public void addTrasformation(String trasformation){
        pipelineController.addPipelineLine(trasformation);
    }
}
