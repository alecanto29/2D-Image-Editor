package ch.supsi.os.frontend.model;

import ch.supsi.backend.application.ImageControllerBack;
import ch.supsi.backend.domain.PixelModel;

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
    public void ImageAbstraction(String filePath){
        imageControllerBack.ImageAbstraction(filePath);
    }

    @Override
    public PixelModel[][] getImage(){
        return imageControllerBack.getImage();
    }

}
