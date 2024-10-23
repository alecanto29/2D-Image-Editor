package ch.supsi.os.frontend.controller;

import ch.supsi.backend.domain.ImageModelBack;
import ch.supsi.backend.domain.ImageModelBackInterface;
import ch.supsi.backend.domain.PipelineModel;
import ch.supsi.backend.domain.PixelModel;
import ch.supsi.backend.service.transformation.AvTransformationInterface;
import ch.supsi.os.frontend.model.*;
import ch.supsi.os.frontend.view.PipelineView;

public class PipelineController implements PipelineEventHandler {
    
    private static PipelineController myself;
    private final ImageModelFrontInterface imageModel;
    private final PipelineModelFrontInterface pipelineModel;
    private final PipelineView pipelineView;

    public static PipelineController getInstance() {
        if (myself == null) {
            myself = new PipelineController();
        }
        return myself;
    }

    public PipelineController() {
        this.pipelineModel = PipelineModelFront.getInstance();
        this.imageModel = ImageModelFront.getInstance();
        this.pipelineView = PipelineView.getInstance();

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
    }

    @Override
    public void run() {
        pipelineModel.runPipeline();
        pipelineView.update();

    }
}
