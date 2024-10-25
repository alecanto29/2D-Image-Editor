package ch.supsi.os.frontend;

import ch.supsi.os.frontend.controller.*;
import ch.supsi.os.frontend.model.*;
import ch.supsi.os.frontend.view.*;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class MainFX extends Application {

    public static final String APP_TITLE = "2D image editor";

    private final AbstractModel pipelineModel;
    private final AbstractModel avTrasformationModel;
    private final AbstractModel imageModel;
    //private final AbstractModel logModel;
    private final AbstractModel aboutModel;

    private final ControlledFxView avTransformationView;
    private final ControlledFxView pipelineView;
    private final ControlledFxView menuBarView;
    private final UncontrolledFxView imageViewerView;
    private final UncontrolledFxView logView;
    private final AdditionalStageInterface aboutView;

    private final PipelineEventHandler pipelineEventHandler;
    private final AvTrasformationEventHandler avTrasformationEventHandler;
    private final MenuBarEventHandler menuBarEventHandler;
    private final AboutEventHandler aboutEventHandler;
    private final TranslationService translationService;

    public MainFX() {
        pipelineModel = PipelineModelFront.getInstance();
        avTrasformationModel = AvTransformationModelFront.getInstance();
        imageModel = ImageModelFront.getInstance();
        //logModel = LogModel.getInstance();
        aboutModel = AboutModel.getInstance();

        //VIEW
        this.avTransformationView = AvTrasformationView.getInstance();
        this.pipelineView = PipelineView.getInstance();
        this.imageViewerView = ImageViewerView.getInstance();
        this.logView = LogView.getInstance();
        this.menuBarView = MenuBarView.getInstance();
        this.aboutView = AboutView.getInstance();

        //CONTROLLERS
        this.pipelineEventHandler = PipelineController.getInstance();
        this.avTrasformationEventHandler = AvTransformationController.getInstance();
        this.menuBarEventHandler = MenuBarController.getInstance();
        this.aboutEventHandler = AboutController.getInstance();
        this.translationService = TranslationService.getInstance();

        //SCAFFOLDING of M-V-C
        this.pipelineView.initialize(this.pipelineEventHandler, this.pipelineModel);
        this.avTransformationView.initialize(this.avTrasformationEventHandler, this.avTrasformationModel);
        this.imageViewerView.initialize(this.imageModel);
        //this.logView.initialize(this.logModel);
        this.menuBarView.initialize(menuBarEventHandler, null);

        translationService.updateMenuBar((MenuBarView) menuBarView);
        translationService.updatePipeLine((PipelineView) pipelineView);

        this.aboutView.initialize(this.aboutEventHandler, aboutModel);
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
