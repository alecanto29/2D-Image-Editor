package ch.supsi.os.frontend.controller;

import ch.supsi.os.frontend.model.*;
import ch.supsi.os.frontend.view.ControlledFxView;
import ch.supsi.os.frontend.view.ImageViewerView;
import ch.supsi.os.frontend.view.PipelineView;
import ch.supsi.os.frontend.view.UncontrolledFxView;

public class PipelineController implements PipelineEventHandler {
    
    private static PipelineController myself;
    private final PipelineModelFrontInterface pipelineModel;
    private final ControlledFxView pipelineView;
    private final UncontrolledFxView imageViewer;
    private final LogControllerFront logControllerFront;
    private final TranslationService translationService;

    public static PipelineController getInstance() {
        if (myself == null) {
            myself = new PipelineController();
        }
        return myself;
    }

    public PipelineController() {
        this.pipelineModel = PipelineModelFront.getInstance();
        this.pipelineView = PipelineView.getInstance();
        this.imageViewer = ImageViewerView.getInstance();
        this.logControllerFront = LogControllerFront.getInstance();
        this.translationService = TranslationService.getInstance();

    }

    
    public void addPipelineLine(String transformation) {
        pipelineModel.addTransformation(transformation);
        if (pipelineView != null) {
            pipelineView.update();
        } else {
            System.err.println("pipelineView è null");
        }
    }

    @Override
    public void cancelPipeline() {
        pipelineModel.clearPipeline();
        pipelineView.update();
        logControllerFront.addMessageToModel(translationService.translate("log.cancel"));
    }

    @Override
    public void run() {
        pipelineModel.runPipeline();
        imageViewer.update();
        logControllerFront.addMessageToModel(translationService.translate("log.run"));
    }
}
