package ch.supsi.os.frontend.view;

import ch.supsi.os.frontend.controller.PipelineController;
import ch.supsi.os.frontend.model.PipelineModel;
import ch.supsi.os.frontend.supportedClasses.EmptySelectionModel;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.HBox;

import java.net.URL;
import java.util.ResourceBundle;

public class PipelineView implements Initializable {
    @FXML
    private ListView<HBox> pipeline_ListView;
    private final PipelineModel pipelineModel = PipelineModel.getInstance();
    private final PipelineController pipelineController = PipelineController.getInstance();

    public PipelineView() {
    }

    @FXML
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        pipeline_ListView.setSelectionModel(new EmptySelectionModel<>());
        // Informa il controller che questa view è stata creata
        PipelineController.getInstance().setPipelineView(this);
    }

    public void updatePipeline(){
        pipeline_ListView.getItems().clear();
        for (String transformation : pipelineModel.getTransformations()) {
            HBox hbox = new HBox(new Label(transformation));
            hbox.getStyleClass().add("with-divider");
            pipeline_ListView.getItems().add(hbox);
        }
    }

    public void removeLastItem(){
        pipeline_ListView.getItems().remove(pipeline_ListView.getItems().size() - 1);
    }

    public void runAction() {
        pipelineController.runAction();
    }

    public void handleUndo() {
        pipelineController.handleUndo();
    }
}
