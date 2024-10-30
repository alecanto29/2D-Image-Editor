package ch.supsi.os.frontend.controller;

import ch.supsi.os.frontend.model.PipelineModelFrontInterface;
import ch.supsi.os.frontend.view.ControlledFxView;
import javafx.stage.Stage;

public class AboutController implements AboutEventHandler {

    private static AboutController myself;
    public static AboutController getInstance() {
        if (myself == null) {
            myself = new AboutController();
        }
        return myself;
    }

    public AboutController() {
    }

    @Override
    public void closeStage(Stage stage) {
        stage.close();
    }
}
