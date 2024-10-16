package ch.supsi.os.frontend.model;

public class AppModel extends AbstractModel {
    private static AppModel myself;

    public static AppModel getInstance() {
        if (myself == null) {
            myself = new AppModel();
        }
        return myself;
    }
}
