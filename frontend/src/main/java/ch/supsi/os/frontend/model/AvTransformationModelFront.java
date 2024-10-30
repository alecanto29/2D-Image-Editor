package ch.supsi.os.frontend.model;

import ch.supsi.backend.application.AvTransformationControllerBack;

import java.util.List;

public class AvTransformationModelFront extends AbstractModel implements AvTransformationModelFrontInterface{
    private final AvTransformationControllerBack controller;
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

    public List<String> getNames(){
        return controller.getNames();
    }


}
