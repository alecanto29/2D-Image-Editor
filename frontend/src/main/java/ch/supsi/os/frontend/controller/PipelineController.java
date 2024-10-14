package ch.supsi.os.frontend.controller;

import ch.supsi.os.frontend.model.AvTrasformationModel;
import ch.supsi.os.frontend.model.PipelineEventHandler;
import ch.supsi.os.frontend.model.PipelineModel;
import ch.supsi.os.frontend.view.PipelineView;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ListView;
import javafx.scene.layout.HBox;
import javafx.scene.control.Label;

import java.net.URL;
import java.util.ResourceBundle;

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
    }

    public void setPipelineView(PipelineView pipelineView) {
        this.pipelineView = pipelineView; // Assegna la view
    }

    public void runAction() {
        // Logica di esecuzione della pipeline
    }

    public void handleUndo() {
        // Verifica se ci sono elementi nella pipeline_ListView
        if (!pipelineModel.getTransformations().isEmpty()) {
            pipelineModel.getTransformations().remove(pipelineModel.getTransformations().size() -1);
            pipelineView.removeLastItem();
        }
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
    public void undo() {

    }

    @Override
    public void run() {

    }
}
