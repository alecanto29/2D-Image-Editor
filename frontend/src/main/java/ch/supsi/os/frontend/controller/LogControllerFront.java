package ch.supsi.os.frontend.controller;

import ch.supsi.os.frontend.model.LogModel;
import ch.supsi.os.frontend.model.LogModelInterface;
import ch.supsi.os.frontend.view.LogView;
import ch.supsi.os.frontend.view.UncontrolledFxView;

public class LogControllerFront {
    private static LogControllerFront myself;
    private final UncontrolledFxView logView;
    private final LogModelInterface logModel;

    public static LogControllerFront getInstance() {
        if (myself == null) {
            myself = new LogControllerFront();
        }
        return myself;
    }

    public LogControllerFront() {
        logView = LogView.getInstance();
        logModel = LogModel.getInstance();
    }

    public void addMessageToModel(String message){
        logModel.addMessage(message);
        logView.update();
    }
}

