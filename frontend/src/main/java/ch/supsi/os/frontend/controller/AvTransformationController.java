package ch.supsi.os.frontend.controller;


import ch.supsi.os.frontend.model.PipelineModelFront;
import ch.supsi.os.frontend.model.PipelineModelFrontInterface;
import ch.supsi.os.frontend.model.TranslationService;
import ch.supsi.os.frontend.view.ControlledFxView;
import ch.supsi.os.frontend.view.PipelineView;
import ch.supsi.os.frontend.view.UncontrolledFxView;

public class AvTransformationController implements AvTrasformationEventHandler{

    private static AvTransformationController myself;
    private final PipelineModelFrontInterface pipeline;
    private final LogControllerFront logController;

    //SERVICE
    private final TranslationService translationService;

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
        this.logController = LogControllerFront.getInstance();
        this.translationService = TranslationService.getInstance();
    }

    @Override
    public void addTrasformation(String transformation){
        logController.addMessageToModel(translationService.translate("log.transformation") + transformation);
        pipeline.addTransformation(transformation);
        pipelineView.update();
    }
}
