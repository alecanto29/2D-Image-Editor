package ch.supsi.backend.application;

import ch.supsi.backend.domain.PipelineModel;
import ch.supsi.backend.domain.PipelineModelBackInterface;
import ch.supsi.backend.domain.PixelModel;
import ch.supsi.backend.service.transformation.AvTransformationInterface;

import java.util.List;
import java.util.Map;

public class PipelineControllerBack implements ListInterface{
    private final PipelineModelBackInterface pipelineModel;
    private final AvTransformationControllerBack avTransformationControllerBack;
    private final ImageControllerBack imageControllerBack;

    private static PipelineControllerBack myself;

    public static PipelineControllerBack getInstance() {
        if (myself == null) {
            myself = new PipelineControllerBack();
        }
        return myself;
    }

    public PipelineControllerBack() {
        pipelineModel = PipelineModel.getInstance();
        avTransformationControllerBack = AvTransformationControllerBack.getInstance();
        imageControllerBack = ImageControllerBack.getInstance();
    }

    @Override
    public List<String> getTransformationNames() {
        return pipelineModel.getTransformationsNames();
    }


    public void addTransformation(String id) {
        List<AvTransformationInterface> avTransformations = avTransformationControllerBack.getTransformations();

        for (AvTransformationInterface avTransformation : avTransformations) {
            if (avTransformation.getId().equals(id)) {
                pipelineModel.addTransformation(avTransformation);
                break;
            }
        }
    }

    public void clearPipeline(){
        pipelineModel.clearPipeline();
    }

    public void runPipeline(){
        PixelModel[][] newImage = pipelineModel.runPipeline(imageControllerBack.getImage());
        imageControllerBack.setNewMatrix(newImage);
    }

}
