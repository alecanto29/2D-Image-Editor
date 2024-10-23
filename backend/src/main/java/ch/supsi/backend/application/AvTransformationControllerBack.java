package ch.supsi.backend.application;

import ch.supsi.backend.domain.AvTransformationModelBackInterface;
import ch.supsi.backend.service.transformation.AvTransformationInterface;

import java.util.List;

public class AvTransformationControllerBack implements ListInterface{
    AvTransformationModelBackInterface avTransformationModelBack;

    private static AvTransformationControllerBack myself;

    public static AvTransformationControllerBack getInstance() {
        if (myself == null) {
            myself = new AvTransformationControllerBack();
        }
        return myself;
    }


    @Override
    public List<String> getList() {
        return avTransformationModelBack.getTransformationsNames();
    }

    protected List<AvTransformationInterface> getTransformations() {
        return avTransformationModelBack.getTransformationsItems();
    }
}
