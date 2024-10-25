package ch.supsi.backend.domain;

import ch.supsi.backend.dataAccess.ExstensionsIO.Compatibility;
import ch.supsi.backend.dataAccess.ExstensionsIO.IOinterface;
import ch.supsi.backend.dataAccess.ImageIO;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ImageModelBack implements ImageModelBackInterface {

    private PixelModel [][] pixelMatrix;
    private final ImageIO imageIO;
    private static ImageModelBack myself;
    private String imagePath;

    public static ImageModelBack getInstance() {
        if (myself == null) {
            myself = new ImageModelBack();
        }
        return myself;
    }

    @Override
    public List<String> getCompatibility() {
        List<String> compatibilityExtensions = new ArrayList<>();

        try {
            // Ottieni la classe dell'oggetto che ha processato il formato dell'immagine
            IOinterface identifiedInstance = imageIO.getInstanceByMagicNumber(imageIO.readMagicNumber(imagePath));

            // Recupera le annotazioni di compatibilità della classe identificata
            Compatibility compatibility = identifiedInstance.getClass().getAnnotation(Compatibility.class);

            if (compatibility != null) {
                // Aggiungi tutte le estensioni di compatibilità alla lista
                for (String ext : compatibility.value()) {
                    compatibilityExtensions.add(ext);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return compatibilityExtensions;
    }

    @Override
    public String getImagePath() {
        return imagePath;
    }

    @Override
    public void saveImage(String exportPath, PixelModel[][] pixelMatrix) {
        // Estrai il formato (estensione) dal percorso di esportazione
        String format = exportPath.substring(exportPath.lastIndexOf('.') + 1);

        // Ottieni l'istanza del formato usando l'estensione
        IOinterface formatInstance = imageIO.getInstanceByFormat(format);

        // Verifica se il formato è supportato e salva l'immagine
        if (formatInstance != null) {
            formatInstance.save(exportPath, pixelMatrix);
        } else {
            throw new IllegalArgumentException("Formato non supportato: " + format);
        }
    }

    public ImageModelBack() {
        imageIO = ImageIO.getInstance();
    }

    @Override
    public void setPixelMatrix(String path) {
        this.pixelMatrix = imageIO.load(path);
        this.imagePath = path;
    }


    public PixelModel[][] getPixelMatrix() {
        return pixelMatrix;
    }

    public void updatePixelMatrix(PixelModel[][] newPixelMatrix) {
        this.pixelMatrix = newPixelMatrix;
    }

    public void printMatrix(PixelModel[][] matrix) {
        for (PixelModel[] row : matrix) {
            for (PixelModel pixel : row) {
                System.out.print(pixel.toString() + " ");
            }
            System.out.println();
        }
    }

}















