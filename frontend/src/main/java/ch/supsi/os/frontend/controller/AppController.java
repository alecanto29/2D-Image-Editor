package ch.supsi.os.frontend.controller;

import ch.supsi.os.frontend.model.MenuBarEventHandler;
import ch.supsi.os.frontend.view.DataView;

import java.util.List;

public class AppController implements MenuBarEventHandler {
    private static AppController myself;
    private List<DataView> views;

    public static AppController getInstance() {
        if (myself == null) {
            myself = new AppController();
        }
        return myself;
    }

    public void initialize(List<DataView> views) {
        this.views = views;
    }
    @Override
    public void open() {

    }

    @Override
    public void save() {

    }

    @Override
    public void saveAs() {

    }

    @Override
    public void quit() {

    }

    @Override
    public void preference() {

    }

    @Override
    public void about() {

    }
}
