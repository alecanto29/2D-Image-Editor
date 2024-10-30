package ch.supsi.os.frontend.controller;

public interface MenuBarEventHandler  extends EventHandler {
    void open();
    void save();
    void saveAs();
    void quit();

    void preference();

    void about();
}
