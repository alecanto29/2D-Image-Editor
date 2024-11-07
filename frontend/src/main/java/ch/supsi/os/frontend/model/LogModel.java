package ch.supsi.os.frontend.model;

import ch.supsi.backend.application.LogControllerBack;

import java.util.ArrayList;

public class LogModel extends AbstractModel implements LogModelInterface{
    private static LogModel myself;
    private LogControllerBack logControllerBack;

    public static LogModel getInstance() {
        if (myself == null) {
            myself = new LogModel();
        }
        return myself;
    }

    public LogModel() {
        logControllerBack = LogControllerBack.getInstance();
    }

    @Override
    public void addMessage(String message) {
        logControllerBack.addMessage(message);
    }

    @Override
    public ArrayList<String> getMessagesList() {
        return logControllerBack.getMessagesList();
    }
}
