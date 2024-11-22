package ch.supsi.backend.domain;

import ch.supsi.backend.dataAccess.ImageIO;

import java.util.ArrayList;
import java.util.List;

public class LogModelBack {
    private static LogModelBack myself;
    private final ArrayList<String> messagesList;
    private final List<LogObserver> observers = new ArrayList<>();

    public static LogModelBack getInstance() {
        if (myself == null) {
            myself = new LogModelBack();
        }
        return myself;
    }

    public LogModelBack() {
        messagesList = new ArrayList<>();
    }

    public void addMessage(String message) {
        messagesList.add(message);
        notifyObservers(message);
    }

    public ArrayList<String> getMessagesList() {
        return messagesList;
    }

    public void addObserver(LogObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(LogObserver observer) {
        observers.remove(observer);
    }

    private void notifyObservers(String message) {
        for (LogObserver observer : observers) {
            observer.onLogUpdate(message);
        }
    }

    //metodi per test
    public static void setInstance(LogModelBack mockInstance) {
        myself = mockInstance;
    }
}
