package ch.supsi.backend.application;

import ch.supsi.backend.domain.AvTransformationModelBack;
import ch.supsi.backend.domain.AvTransformationModelBackInterface;
import ch.supsi.backend.service.transformation.AvTransformationInterface;

import java.util.List;
import java.util.Map;

public class AvTransformationControllerBack implements ListInterface{
    AvTransformationModelBackInterface avTransformationModelBack;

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
    public List<String> getTransformationNames() {
        return avTransformationModelBack.getTransformationsNames();
    }

    public Map<String, String> getNamesId() {
        return avTransformationModelBack.getTransformationsNamesId();
    }

    protected List<AvTransformationInterface> getTransformations() {
        return avTransformationModelBack.getTransformationsItems();
    }
}
