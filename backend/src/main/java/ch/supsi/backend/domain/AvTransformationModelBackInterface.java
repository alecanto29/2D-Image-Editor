package ch.supsi.backend.domain;

import ch.supsi.backend.service.transformation.AvTransformationInterface;

import java.util.List;

public interface AvTransformationModelBackInterface {
    List<String> getTransformationsNames();
    List<AvTransformationInterface> getTransformationsItems();
}
