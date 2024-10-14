package ch.supsi.os.frontend.model;

public class PixelModel extends AbstractModel{
    private int red;
    private int green;
    private int blue;
    private int grayscale; // Valore per PGM/PBM

    // Costruttore per immagini PPM (RGB)
    public PixelModel(int red, int green, int blue) {
        this.red = clamp(red, 0, 255);
        this.green = clamp(green, 0, 255);
        this.blue = clamp(blue, 0, 255);
        this.grayscale = -1; // Indica che non è un'immagine in scala di grigi
    }

    // Costruttore per immagini PGM/PBM (scala di grigi)
    public PixelModel(int grayscale) {
        this.grayscale = clamp(grayscale, 0, 255);
        this.red = -1;
        this.green = -1;
        this.blue = -1;
    }

    public boolean isGrayscale() {
        return this.grayscale != -1;
    }

    public int getR() {
        return red;
    }

    public int getG() {
        return green;
    }

    public int getB() {
        return blue;
    }

    public int getGrayscale() {
        return grayscale;
    }

    // Funzione di supporto per evitare che i valori escano dal range [0, 255]
    private int clamp(int value, int min, int max) {
        return Math.max(min, Math.min(max, value));
    }

    @Override
    public String toString() {
        if (isGrayscale()) {
            return Integer.toString(grayscale);
        } else {
            return "R: " + red + " G: " + green + " B: " + blue;
        }
    }
}
