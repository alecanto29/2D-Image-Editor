package ch.supsi.os.frontend.controller;

import ch.supsi.os.frontend.model.ImageModel;
import ch.supsi.os.frontend.model.MenuBarEventHandler;
import ch.supsi.os.frontend.view.DataView;
import ch.supsi.os.frontend.view.ImageViewerView;

import java.util.List;

public class AppController implements MenuBarEventHandler {
    private static AppController myself;
    private List<DataView> views;
    private ImageModel imageModel;

    public static AppController getInstance() {
        if (myself == null) {
            myself = new AppController();
        }
        return myself;
    }

    public void initialize(List<DataView> views) {
        this.views = views;
        imageModel = ImageModel.getInstance();
    }
    @Override
    public void open() {

        try {
            imageModel.loadPNM("C:\\Users\\matti\\OneDrive - SUPSI\\SUPSI\\CORSI\\terzo anno\\ingegneria del software II\\project\\os\\frontend\\src\\main\\resources\\sample_640×426.ppm");
        }catch(Exception e){
            e.printStackTrace();
        }

        // Aggiorna solo la vista specifica passando dalla lista
        this.views.forEach(view -> {
            if (view instanceof ImageViewerView) {
                view.update();  // Aggiorna solo ImageViewerView
            }
        });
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
