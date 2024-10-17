package ch.supsi.os.frontend.model;

import java.util.Arrays;
import java.util.List;

public class AvTrasformationModel extends AbstractModel {
    private List<AbstractTransformation> transformationsItems;
    private static AvTrasformationModel myself;

    private AvTrasformationModel() {
        transformationsItems = Arrays.asList(new FlipSide(), new FlipUp(), new RotateTransformation(), new NegativeTransformation());
    }

    public static AvTrasformationModel getInstance() {
        if (myself == null) {
            myself = new AvTrasformationModel();
        }
        return myself;
    }

    public List<AbstractTransformation> getTransformationsItems() {
        return transformationsItems;
    }
}

