package ch.supsi.os.frontend.model;

import ch.supsi.backend.application.ImageControllerBack;
import ch.supsi.backend.domain.PixelModel;

import java.util.List;

public class ImageModelFront extends AbstractModel implements ImageModelFrontInterface{
    private final ImageControllerBack imageControllerBack;
    private static ImageModelFront myself;

    public static ImageModelFront getInstance() {
        if (myself == null) {
            myself = new ImageModelFront();
        }
        return myself;
    }

    public ImageModelFront() {
        imageControllerBack = ImageControllerBack.getInstance();
    }

    @Override
    public boolean ImageAbstraction(String filePath){
        return imageControllerBack.ImageAbstraction(filePath);
    }

    @Override
    public PixelModel[][] getImage(){
        return imageControllerBack.getImage();
    }

    @Override
    public List<String> getExtensions(){
        return imageControllerBack.getExtensions();
    }

    @Override
    public String getImagePath(){
        return imageControllerBack.getImagePath();
    }

    @Override
    public void saveImage(String exportPath){
        imageControllerBack.saveImage(exportPath);
    }

}
