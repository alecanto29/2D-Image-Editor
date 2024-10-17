package ch.supsi.os.frontend.view;

import ch.supsi.os.frontend.controller.EventHandler;
import ch.supsi.os.frontend.model.*;
import ch.supsi.os.frontend.supportedClasses.EmptySelectionModel;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.*;

import java.io.IOException;
import java.net.URL;
import java.util.List;

public class AvTrasformationView implements ControlledFxView {

    @FXML
    private ListView<HBox> transformations_ListView;
    @FXML
    private VBox vbox;

    private final AvTrasformationModel avTrasformationModel = AvTrasformationModel.getInstance();
    private AvTrasformationEventHandler avTrasformationEventHandler;

    private static AvTrasformationView myself;

    public static AvTrasformationView getInstance() {
        if (myself == null) {
            myself = new AvTrasformationView();

            try {
                URL fxmlUrl = AvTrasformationView.class.getResource("/fxml/AvTransformation.fxml");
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

    @Override
    public void initialize(EventHandler eventHandler, AbstractModel model) {
        transformations_ListView.setSelectionModel(new EmptySelectionModel<>());
        avTrasformationEventHandler = (AvTrasformationEventHandler) eventHandler;
        update();
    }

    private HBox createTransformationHBox(AbstractTransformation transformation) {
        HBox hbox = new HBox();
        Label label = new Label(transformation.getName());
        Button addButton = new Button("+");
        addButton.getStyleClass().add("plus-button");

        addButton.setOnAction(event -> this.avTrasformationEventHandler.addTrasformation(transformation));

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        hbox.getChildren().addAll(label, spacer, addButton);

        hbox.setStyle("-fx-alignment: CENTER_LEFT;"); // Allinea la label a sinistra
        return hbox;
    }

    @Override
    public Node getNode() {
        return this.vbox;
    }

    @Override
    public void update() {
        transformations_ListView.getItems().clear();
        List<AbstractTransformation> transformations = avTrasformationModel.getTransformationsItems();
        for (AbstractTransformation transformation : transformations) {
            HBox hbox = createTransformationHBox(transformation);
            hbox.getStyleClass().add("with-divider"); // Visualizza il divisore
            transformations_ListView.getItems().add(hbox);
        }
    }
}
