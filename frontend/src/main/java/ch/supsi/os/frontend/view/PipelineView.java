package ch.supsi.os.frontend.view;

import ch.supsi.os.frontend.controller.EventHandler;
import ch.supsi.os.frontend.model.AbstractModel;
import ch.supsi.os.frontend.model.PipelineEventHandler;
import ch.supsi.os.frontend.model.PipelineModel;
import ch.supsi.os.frontend.supportedClasses.EmptySelectionModel;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;

import java.io.IOException;
import java.net.URL;

public class PipelineView implements ControlledFxView {
    PipelineEventHandler eventHandler;
    @FXML
    private ListView<HBox> pipeline_ListView;
    @FXML
    private Button undoButton;
    @FXML
    private Button runButton;
    @FXML
    private AnchorPane anchorPane;

    private final PipelineModel pipelineModel = PipelineModel.getInstance();
    private PipelineEventHandler pipelineEventHandler;
    private static PipelineView myself;

    public static PipelineView getInstance() {
        if (myself == null) {
            myself = new PipelineView();

            try {
                URL fxmlUrl = PipelineView.class.getResource("/fxml/Pipeline.fxml");
                if (fxmlUrl != null) {
                    FXMLLoader fxmlLoader = new FXMLLoader(fxmlUrl);
                    fxmlLoader.setController(myself);
                    fxmlLoader.load();
                }

            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        return myself;
    }

    public PipelineView() {
    }

    @Override
    public void initialize(EventHandler eventHandler, AbstractModel model) {
        createBehaviour();
        pipeline_ListView.setSelectionModel(new EmptySelectionModel<>());
        this.pipelineEventHandler = (PipelineEventHandler) eventHandler;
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

    private void createBehaviour() {
        this.undoButton.setOnAction(event -> this.pipelineEventHandler.undo());
        this.runButton.setOnAction(event -> this.pipelineEventHandler.run());
    }

    @Override
    public Node getNode() {
        return this.anchorPane;
    }
}
