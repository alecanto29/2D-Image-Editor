package ch.supsi.backend.dataAccess;

import ch.supsi.backend.domain.PixelModel;

public interface ImageIOInterface {
    PixelModel[][] load(String imagePath);
}
