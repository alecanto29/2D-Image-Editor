package ch.supsi.os.frontend.view;

import ch.supsi.os.frontend.controller.AvTrasformationController;
import ch.supsi.os.frontend.controller.PipelineController;
import ch.supsi.os.frontend.model.AvTrasformationModel;
import ch.supsi.os.frontend.model.PipelineModel;
import ch.supsi.os.frontend.supportedClasses.EmptySelectionModel;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;

import java.net.URL;
import java.util.ResourceBundle;

public class AvTrasformationView implements Initializable {

    @FXML
    private ListView<HBox> transformations_ListView;
    AvTrasformationModel avTrasformationModel = AvTrasformationModel.getInstance();
    PipelineController pipelineController = PipelineController.getInstance();

    @FXML
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        transformations_ListView.setSelectionModel(new EmptySelectionModel<>());

        for (String transformation : avTrasformationModel.getTransformationsItems()) {
            HBox hbox = createTransformationHBox(transformation);
            hbox.getStyleClass().add("with-divider"); // visualizza il divisore
            transformations_ListView.getItems().add(hbox);
        }

    }

    private HBox createTransformationHBox(String transformation) {
        HBox hbox = new HBox();
        Label label = new Label(transformation);
        Button addButton = new Button("+");
        addButton.getStyleClass().add("plus-button");

        addButton.setOnAction(event -> pipelineController.addPipelineLine(transformation));

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        hbox.getChildren().addAll(label, spacer, addButton);

        hbox.setStyle("-fx-alignment: CENTER_LEFT;"); // Allinea la label a sinistra
        return hbox;
    }
}
