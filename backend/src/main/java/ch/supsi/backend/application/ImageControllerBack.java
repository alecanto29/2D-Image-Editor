package ch.supsi.backend.application;

import ch.supsi.backend.domain.ImageModelBack;
import ch.supsi.backend.domain.ImageModelBackInterface;
import ch.supsi.backend.domain.PixelModel;

import java.util.List;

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

    public String getImagePath(){
        return imageModelBack.getImagePath();
    }

    public List<String> getExtensions(){
        return imageModelBack.getExtensions();
    }

    public void saveImage(String exportPath){
        imageModelBack.saveImage(exportPath);
    }

    public boolean ImageAbstraction(String path){
        return imageModelBack.setPixelMatrix(path);
    }

    public void setNewMatrix(PixelModel[][] newMatrix){
        imageModelBack.updatePixelMatrix(newMatrix);
    }
}
