package ch.supsi.backend.application;

import ch.supsi.backend.domain.AvTransformationModelBack;
import ch.supsi.backend.domain.AvTransformationModelBackInterface;
import ch.supsi.backend.service.transformation.AvTransformationInterface;

import java.util.List;

public class AvTransformationControllerBack implements ListInterface{
    public AvTransformationModelBackInterface avTransformationModelBack;

    private static AvTransformationControllerBack myself;

    public static AvTransformationControllerBack getInstance() {
        if (myself == null) {
            myself = new AvTransformationControllerBack();
        }
        return myself;
    }

    public AvTransformationControllerBack() {
        avTransformationModelBack = AvTransformationModelBack.getInstance();
    }

    @Override
    public List<String> getNames() {
        return avTransformationModelBack.getTransformationsNames();
    }

    public List<AvTransformationInterface> getTransformations() {
        return avTransformationModelBack.getTransformationsItems();
    }
}
