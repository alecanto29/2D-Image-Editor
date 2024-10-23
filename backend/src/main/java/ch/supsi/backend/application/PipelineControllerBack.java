package ch.supsi.backend.application;

import ch.supsi.backend.domain.PipelineModel;
import ch.supsi.backend.domain.PipelineModelBackInterface;
import ch.supsi.backend.domain.PixelModel;
import ch.supsi.backend.service.transformation.AvTransformationInterface;

import java.util.List;

public class PipelineControllerBack implements ListInterface{
    private PipelineModelBackInterface pipelineModel;
    private AvTransformationControllerBack avTransformationControllerBack;
    private ImageControllerBack imageControllerBack;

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
    public List<String> getList() {
        return pipelineModel.getTransformationsNames();
    }

    public void addTransformation(String transformationName) {
        List<AvTransformationInterface> avTransformations = avTransformationControllerBack.getTransformations();

        for (AvTransformationInterface avTransformation : avTransformations) {
            if (avTransformation.getName().equals(transformationName)) {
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
