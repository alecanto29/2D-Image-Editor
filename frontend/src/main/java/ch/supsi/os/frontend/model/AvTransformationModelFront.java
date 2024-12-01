package ch.supsi.os.frontend.model;

import ch.supsi.backend.application.AvTransformationControllerBack;

import java.util.List;
import java.util.Map;

public class AvTransformationModelFront extends AbstractModel implements AvTransformationModelFrontInterface{
    private AvTransformationControllerBack controller;
    private static AvTransformationModelFront myself;

    public AvTransformationModelFront() {
        this.controller = AvTransformationControllerBack.getInstance();
    }

    public static AvTransformationModelFront getInstance() {
        if (myself == null) {
            myself = new AvTransformationModelFront();
        }
        return myself;
    }

    public void setController(AvTransformationControllerBack controller) {
        this.controller = controller;
    }

    public Map<String, String> getNamesId(){
        return controller.getNamesId();
    }


}
