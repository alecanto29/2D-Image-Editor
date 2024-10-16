package ch.supsi.os.frontend;

import ch.supsi.os.frontend.controller.AvTrasformationController;
import ch.supsi.os.frontend.controller.AppController;
import ch.supsi.os.frontend.controller.PipelineController;
import ch.supsi.os.frontend.model.*;
import ch.supsi.os.frontend.view.*;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.util.List;

public class MainFX extends Application {

    public static final String APP_TITLE = "2D image editor";

    private final AbstractModel pipelineModel;
    private final AbstractModel avTrasformationModel;
    private final AbstractModel imageModel;
    private final AbstractModel logModel;
    private final AbstractModel appModel;

    private final ControlledFxView avTransformationView;
    private final ControlledFxView pipelineView;
    private final ControlledFxView menuBarView;
    private final UncontrolledFxView imageViewerView;
    private final UncontrolledFxView logView;

    private final PipelineEventHandler pipelineEventHandler;
    private final AvTrasformationEventHandler avTrasformationEventHandler;
    private final AppController menuBarEventHandler;

    public MainFX() {
        pipelineModel = PipelineModel.getInstance();
        avTrasformationModel = AvTrasformationModel.getInstance();
        imageModel = ImageModel.getInstance();
        logModel = LogModel.getInstance();
        appModel = AppModel.getInstance();

        //VIEW
        this.avTransformationView = AvTrasformationView.getInstance();
        this.pipelineView = PipelineView.getInstance();
        this.imageViewerView = ImageViewerView.getInstance();
        this.logView = LogView.getInstance();
        this.menuBarView = MenuBarView.getInstance();

        //CONTROLLERS
        this.pipelineEventHandler = PipelineController.getInstance();
        this.avTrasformationEventHandler = AvTrasformationController.getInstance();
        this.menuBarEventHandler = AppController.getInstance();

        //SCAFFOLDING of M-V-C
        this.pipelineView.initialize(this.pipelineEventHandler, this.pipelineModel);
        this.avTransformationView.initialize(this.avTrasformationEventHandler, this.avTrasformationModel);
        this.imageViewerView.initialize(this.imageModel);
        this.logView.initialize(this.logModel);
        this.menuBarView.initialize(menuBarEventHandler, appModel);
        AppController.getInstance().initialize(List.of(this.pipelineView, this.avTransformationView, this.imageViewerView, this.logView, this.menuBarView));
    }


    @Override
    public void start(Stage stage){

        stage.setOnCloseRequest(
                windowEvent -> {
                    windowEvent.consume();
                    stage.close();
                }
        );

        //SCAFFOLDING of MAIN PANE
        BorderPane root = new BorderPane();
        root.setTop(this.menuBarView.getNode());
        root.setCenter(this.imageViewerView.getNode());
        root.setBottom(this.logView.getNode());
        root.setLeft(this.avTransformationView.getNode());
        root.setRight(this.pipelineView.getNode());

        Scene scene = new Scene(root);

        //scene.getStylesheets().add(getClass().getResource("/themes/moonlight.css").toExternalForm());

        stage.setTitle(APP_TITLE);
        stage.setResizable(false);
        stage.setScene(scene);
        stage.toFront();
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }

}
