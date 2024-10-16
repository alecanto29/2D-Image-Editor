package ch.supsi.os.frontend.model;

import ch.supsi.os.frontend.controller.EventHandler;

public interface MenuBarEventHandler  extends EventHandler {
    void open();
    void save();
    void saveAs();
    void quit();

    void preference();

    void about();
}
