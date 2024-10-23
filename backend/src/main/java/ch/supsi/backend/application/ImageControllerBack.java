package ch.supsi.backend.application;

import ch.supsi.backend.domain.ImageModelBack;
import ch.supsi.backend.domain.ImageModelBackInterface;
import ch.supsi.backend.domain.PixelModel;

public class ImageControllerBack {
    private final ImageModelBackInterface imageModelBack;
    private static ImageControllerBack myself;

    public static ImageControllerBack getInstance() {
        if (myself == null) {
            myself = new ImageControllerBack();
        }
        return myself;
    }

    public ImageControllerBack() {
        imageModelBack = ImageModelBack.getInstance();
    }

    public PixelModel[][] getImage(){
        return imageModelBack.getPixelMatrix();

    }

    public void ImageAbstraction(String path){
        imageModelBack.setPixelMatrix(path);
    }

    protected void setNewMatrix(PixelModel[][] newMatrix){
        imageModelBack.updatePixelMatrix(newMatrix);
    }
}
