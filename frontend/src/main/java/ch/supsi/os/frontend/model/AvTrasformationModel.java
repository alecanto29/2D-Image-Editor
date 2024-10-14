package ch.supsi.os.frontend.model;

public class AvTrasformationModel extends AbstractModel {
    private String[] transformationsItems = {"Flip-Flop", "Rotate", "Negative"};
    private static AvTrasformationModel myself;

    private AvTrasformationModel() {
    }

    public static AvTrasformationModel getInstance() {
        if (myself == null) {
            myself = new AvTrasformationModel();
        }
        return myself;
    }

    public String[] getTransformationsItems() {
        return transformationsItems;
    }
}

