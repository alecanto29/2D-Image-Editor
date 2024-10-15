package ch.supsi.os.frontend.controller;

import ch.supsi.os.frontend.model.PipelineEventHandler;
import ch.supsi.os.frontend.model.PipelineModel;
import ch.supsi.os.frontend.view.PipelineView;

public class PipelineController implements PipelineEventHandler {

    private final PipelineModel pipelineModel;
    private PipelineView pipelineView;
    private static PipelineController instance;

    public static PipelineController getInstance() {
        if (instance == null) {
            instance = new PipelineController();
        }
        return instance;
    }

    public PipelineController() {
        this.pipelineModel = PipelineModel.getInstance();
        this.pipelineView = PipelineView.getInstance();
    }

    public void setPipelineView(PipelineView pipelineView) {
        this.pipelineView = pipelineView; // Assegna la view
    }

    public void runAction() {
        // Logica di esecuzione della pipeline
    }



    public void addPipelineLine(String transformation) {
        pipelineModel.addTransformation(transformation);
        if (pipelineView != null) {
            pipelineView.updatePipeline();
        } else {
            System.err.println("pipelineView è null");
        }
    }

    @Override
    public void cancelPipeline() {
        pipelineModel.clearPipeline();
        pipelineView.clearListTransformationView();
    }

    @Override
    public void run() {

    }
}
