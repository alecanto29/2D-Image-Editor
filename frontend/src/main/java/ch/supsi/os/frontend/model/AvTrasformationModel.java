package ch.supsi.os.frontend.model;

public class AvTrasformationModel {
    private String[] transformationsItems = {"Flip-Flop", "Rotate", "Negative"};
    private static AvTrasformationModel instance;

    private AvTrasformationModel() {
    }

    public static AvTrasformationModel getInstance() {
        if (instance == null) {
            instance = new AvTrasformationModel();
        }
        return instance;
    }

    public String[] getTransformationsItems() {
        return transformationsItems;
    }
}

