package ch.supsi.backend.dataAccess;

import ch.supsi.backend.dataAccess.ExstensionsIO.IOinterface;
import ch.supsi.backend.domain.PixelModel;

public interface ImageIOInterface {
    PixelModel[][] load(String imagePath);
    String readMagicNumber(String imagePath);
    IOinterface getInstanceByFormat(String format);
    IOinterface getInstanceByMagicNumber(String magicNumber);
}
