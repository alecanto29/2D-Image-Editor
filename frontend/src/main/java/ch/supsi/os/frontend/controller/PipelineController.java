package ch.supsi.os.frontend.controller;

import ch.supsi.os.frontend.model.*;
import ch.supsi.os.frontend.view.ControlledFxView;
import ch.supsi.os.frontend.view.ImageViewerView;
import ch.supsi.os.frontend.view.PipelineView;
import ch.supsi.os.frontend.view.UncontrolledFxView;

import java.io.IOException;

public class PipelineController implements PipelineEventHandler {

    private final PipelineModel pipelineModel;
    private ControlledFxView pipelineView;
    private static PipelineController instance;
    private final ImageModelInterace imageModel;
    private final UncontrolledFxView imageView;

    public static PipelineController getInstance() {
        if (instance == null) {
            instance = new PipelineController();
        }
        return instance;
    }

    public PipelineController() {
        this.pipelineModel = PipelineModel.getInstance();
        this.pipelineView = PipelineView.getInstance();
        this.imageModel = ImageModel.getInstance();
        this.imageView = ImageViewerView.getInstance();
    }

    public void setPipelineView(PipelineView pipelineView) {
        this.pipelineView = pipelineView; // Assegna la view
    }

    public void addPipelineLine(AbstractTransformation transformation) {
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
    public void run(){
        PixelModel[][] imageMatrix = imageModel.getPixelMatrix();

        imageMatrix = pipelineModel.runPipeline(imageMatrix);

        imageModel.setPixelMatrix(imageMatrix);

        imageView.update();
    }
}
