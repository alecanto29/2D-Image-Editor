package ch.supsi.os.frontend.controller;

import ch.supsi.os.frontend.model.PipelineModelFrontInterface;
import ch.supsi.os.frontend.view.AboutView;
import ch.supsi.os.frontend.view.AdditionalStageInterface;
import ch.supsi.os.frontend.view.ControlledFxView;
import javafx.stage.Stage;

public class AboutController implements AboutEventHandler {

    private static AboutController myself;
    private AdditionalStageInterface aboutView;

    public static AboutController getInstance() {
        if (myself == null) {
            myself = new AboutController();
        }
        return myself;
    }

    public AboutController() {
        aboutView = AboutView.getInstance();
    }

    @Override
    public void closeStage(Stage stage) {
        stage.close();
    }

    @Override
    public void about() {
        aboutView.getStage().show();
    }

    public AdditionalStageInterface getAboutView() {
        return aboutView;
    }
}
