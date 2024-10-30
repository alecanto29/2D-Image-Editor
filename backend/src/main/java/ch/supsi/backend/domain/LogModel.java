package ch.supsi.backend.domain;

public class LogModel{
    private static LogModel myself;

    public static LogModel getInstance() {
        if (myself == null) {
            myself = new LogModel();
        }
        return myself;
    }
}
