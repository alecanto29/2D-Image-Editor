package ch.supsi.os.frontend.controller;

import ch.supsi.os.frontend.model.AvTrasformationModel;

public class AvTrasformationController{

    private final AvTrasformationModel avTrasformationModel;
    private static AvTrasformationController instance;

    public static AvTrasformationController getInstance() {
        if (instance == null) {
            instance = new AvTrasformationController();
        }
        return instance;
    }

    public AvTrasformationController() {
        this.avTrasformationModel = AvTrasformationModel.getInstance();
    }

}
