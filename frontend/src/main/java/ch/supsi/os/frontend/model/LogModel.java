package ch.supsi.os.frontend.model;

public class LogModel extends AbstractModel{
    private static LogModel myself;

    public static LogModel getInstance() {
        if (myself == null) {
            myself = new LogModel();
        }
        return myself;
    }
}
