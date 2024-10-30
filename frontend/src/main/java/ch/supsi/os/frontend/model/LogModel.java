package ch.supsi.os.frontend.model;

import ch.supsi.backend.application.LogController;

import java.util.ArrayList;

public class LogModel extends AbstractModel implements LogModelInterface{
    private static LogModel myself;
    private static LogController logController;
    private final ArrayList<String> messagesList;

    public static LogModel getInstance() {
        if (myself == null) {
            myself = new LogModel();
        }
        return myself;
    }

    public LogModel() {
        messagesList = new ArrayList<>();
    }

    public void addMessage(String message) {
        messagesList.add(message);
    }

    public ArrayList<String> getMessagesList() {
        return messagesList;
    }
}
