package ch.supsi.os.frontend.controller;

import ch.supsi.os.frontend.model.AbstractTransformation;
import ch.supsi.os.frontend.model.AvTrasformationEventHandler;
import ch.supsi.os.frontend.model.AvTrasformationModel;

public class AvTrasformationController implements AvTrasformationEventHandler {

    private final AvTrasformationModel avTrasformationModel;
    private static AvTrasformationController myself;
    private final PipelineController pipelineController = PipelineController.getInstance();

    public static AvTrasformationController getInstance() {
        if (myself == null) {
            myself = new AvTrasformationController();
        }
        return myself;
    }

    public AvTrasformationController() {
        this.avTrasformationModel = AvTrasformationModel.getInstance();
    }

    @Override
    public void addTrasformation(AbstractTransformation transformation) {
        pipelineController.addPipelineLine(transformation);
    }
}
