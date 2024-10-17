package ch.supsi.os.frontend.model;

import java.awt.image.BufferedImage;
import java.io.*;
import java.util.Scanner;

public class ImageModel extends AbstractModel implements ImageModelInterace {

    private PixelModel [][] pixelMatrix;

    private String imagePath;

    private static ImageModel myself;

    public static ImageModel getInstance() {
        if (myself == null) {
            myself = new ImageModel();
        }
        return myself;
    }

    public ImageModel() {super(); }

    public ImageModel(PixelModel[][] pixelMatrix, String imagePath) {
        this.pixelMatrix = pixelMatrix;
        this.imagePath = imagePath;
    }

    public void setPixelMatrix(PixelModel[][] pixelMatrix) {
        this.pixelMatrix = pixelMatrix;
    }

    public PixelModel[][] getPixelMatrix() {
        return pixelMatrix;
    }

    public String getImagePath() {
        return imagePath;
    }

    //metodo per estrarre i pixel da un'immagine
    public void loadPNM(String imagePath) {
        File file = new File(imagePath);

        try (InputStream inputStream = new FileInputStream(file)) {
            Scanner scanner = new Scanner(inputStream);
            String magicNumber = scanner.nextLine();
            if (!magicNumber.startsWith("P")) {
                throw new IOException("Formato non supportato");
            }

            //salta commenti
            while (scanner.hasNext("#")) {
                scanner.nextLine();
            }

            // Legge altezza e larghezza immagine
            int width = scanner.nextInt();
            int height = scanner.nextInt();

            // For P2, P3, P5, and P6 formats, the maxVal must also be read
            int maxVal = 255; // Default maxVal
            if (magicNumber.equals("P2") || magicNumber.equals("P3") ||
                    magicNumber.equals("P5") || magicNumber.equals("P6")) {
                maxVal = scanner.nextInt(); // Read the max grayscale or color value
            }

            pixelMatrix = new PixelModel[height][width];

            switch (magicNumber) {
                case "P1" -> readPBM(scanner, width, height);
                case "P2" -> readPGM(scanner, width, height, maxVal);
                case "P3" -> readPPM(scanner, width, height);
                case "P4" -> pixelMatrix = parsePBMBinary(imagePath);
                case "P5" -> pixelMatrix = parsePGMBinary(imagePath);
                case "P6" -> pixelMatrix = parsePPMBinary(imagePath);

                default -> throw new IOException("Formato PNM non supportato");
            };
        }catch (IOException e){
            e.printStackTrace();
        }
    }

    //metodo per costruire un'immagine dalla sua matrice di pixel e salvarla nel formato di upload
    public void reconstructAndSaveImage(PixelModel[][] pixelMatrix, String outputFilePath, String format) throws IOException {
        int height = pixelMatrix.length;
        int width = pixelMatrix[0].length;

        // Controlla il formato e crea l'immagine di conseguenza
        switch (format.toUpperCase()) {
            case "PPM":  // Formato RGB (PPM)
                // Crea un'immagine RGB
                File newFilePPM = new File(outputFilePath + ".ppm");  //path file con aggiunta formato
                BufferedImage rgbImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);  //classe che rappresenta un'immagine composta da pixel memorizzati in memoria.
                for (int i = 0; i < height; i++) {
                    for (int j = 0; j < width; j++) {
                        PixelModel pixel = pixelMatrix[i][j]; //Recupero il pixel dalla matrice di pixel in corrispondenza della posizione (i, j)
                        int red = clamp(pixel.getR(), 0, 255);  //clamp è usata per assicurarsi che i valori siano limitati nel range compreso tra 0 e 255
                        int green = clamp(pixel.getG(), 0, 255);
                        int blue = clamp(pixel.getB(), 0, 255);
                        int rgb = (red << 16) | (green << 8) | blue;
                        /*
                        Questa istruzione combina i tre valori di rosso, verde e blu in un singolo numero intero a 24 bit:
                        red << 16: Sposta i bit del valore rosso a sinistra di 16 posizioni, così che occupi i primi 8 bit del numero.
                        green << 8: Sposta i bit del valore verde a sinistra di 8 posizioni, così che occupi i bit centrali.
                        blue: Il valore blu occupa i bit meno significativi.
                         */
                        rgbImage.setRGB(j, i, rgb);
                    }
                }
                // Salva l'immagine PPM in formato ASCII
                try (BufferedWriter writer = new BufferedWriter(new FileWriter(newFilePPM))) {
                    writer.write("P3\n"); // PPM formato ASCII scrivo il magic number
                    writer.write(width + " " + height + "\n"); //scrivo la seconda riga: dimensione immagine
                    writer.write("255\n"); // Massimo valore di colore: terza riga
                    for (int i = 0; i < height; i++) {
                        for (int j = 0; j < width; j++) {
                            writer.write(clamp(pixelMatrix[i][j].getR(), 0, 255) + " "); //scrivo il valore R
                            writer.write(clamp(pixelMatrix[i][j].getG(), 0, 255) + " "); //scrivo il valore G
                            writer.write(clamp(pixelMatrix[i][j].getB(), 0, 255) + " "); //scrivo il valore B
                        }
                        writer.newLine();
                    }
                }
                System.out.println("Immagine PPM salvata: " + outputFilePath);
                break;

            case "PGM":  // Formato in scala di grigi (PGM)
                File newFilePGM = new File(outputFilePath + ".pgm");
                try (BufferedWriter writer = new BufferedWriter(new FileWriter(newFilePGM))) {
                    writer.write("P2\n");  // PGM formato ASCII
                    writer.write(width + " " + height + "\n");
                    writer.write("255\n");  // Massimo valore di grigio

                    // Scrivi i valori di grigio per ogni pixel
                    for (int i = 0; i < height; i++) {
                        for (int j = 0; j < width; j++) {
                            PixelModel pixel = pixelMatrix[i][j];
                            int grayscale = pixel.getGrayscale();  // Converti a scala di grigi
                            writer.write(clamp(grayscale, 0, 255) + " ");
                        }
                        writer.newLine();  // Aggiungi newline alla fine di ogni riga
                    }
                }
                System.out.println("Immagine PGM salvata: " + outputFilePath);
                break;

            case "PBM":  // Formato binario (PBM)
                File newFilePBM = new File(outputFilePath + ".pbm");
                try (BufferedWriter writer = new BufferedWriter(new FileWriter(newFilePBM))) {
                    writer.write("P1\n");  // PBM formato ASCII
                    writer.write(width + " " + height + "\n");

                    // Scrivi i valori binari (bianco e nero) per ogni pixel
                    for (int i = 0; i < height; i++) {
                        for (int j = 0; j < width; j++) {
                            PixelModel pixel = pixelMatrix[i][j];
                            int grayscale = pixel.getGrayscale();
                            int binaryValue = grayscale > 127 ? 1 : 0;  // Converti a bianco e nero
                            writer.write(binaryValue + " ");
                        }
                        writer.newLine();  // Aggiungi newline alla fine di ogni riga
                    }
                }
                System.out.println("Immagine PBM salvata: " + outputFilePath);
                break;

            default:
                throw new IllegalArgumentException("Formato non supportato: " + format);
        }
    }

    // Metodo per leggere PBM (bianco e nero) in ASCII
    private PixelModel[][] readPBM(Scanner scanner, int width, int height) {
        PixelModel[][] imageMatrix = new PixelModel[height][width];

        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                int pixelValue = scanner.nextInt();
                int colorValue = pixelValue * 255; // 0 for white, 255 for black
                imageMatrix[i][j] = new PixelModel(colorValue);
            }
        }
        return imageMatrix;
    }


    //metodo per estrarre i pixel da pbm binario
    private PixelModel[][] parsePBMBinary(String filePath) throws IOException {
        FileInputStream fis = new FileInputStream(filePath);
        BufferedInputStream pbis = new BufferedInputStream(fis);

        String [] dimension = readHeaderInfo(pbis, false);
        // Leggere larghezza e altezza
        int width = Integer.parseInt(dimension[0]);
        int height = Integer.parseInt(dimension[1]);

        // Creare la matrice di Pixel
        PixelModel[][] image = new PixelModel[height][width];

        // Calcolare il numero di byte necessari per rappresentare i pixel
        int bytesPerRow = (width + 7) / 8; // 1 byte per 8 pixel
        byte[] pixelData = new byte[bytesPerRow * height];

        // Leggere i dati dei pixel
        pbis.read(pixelData);

        // Estrai i valori e popola la matrice di Pixel
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                int byteIndex = (i * ((width + 7) / 8)) + (j / 8);  //si salta di byte in byte quindi di 8 bit
                int bitIndex = 7 - (j % 8); //indice bit singolo
                int bitValue = (pixelData[byteIndex] >> bitIndex) & 1;
                image[i][j] = new PixelModel(bitValue == 1 ? 255 : 0); // 1 è bianco (255), 0 è nero (0)
            }
        }

        pbis.close();
        return image;
    }


    // Metodo per leggere PGM (scala di grigi) in ASCII
    private PixelModel[][] readPGM(Scanner scanner, int width, int height, int maxVal) {

        PixelModel[][] imageMatrix = new PixelModel[height][width];

        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                int gray = (scanner.nextInt() * 255) / maxVal;
                imageMatrix[i][j] = new PixelModel(gray);
            }
        }
        return imageMatrix;
    }


    //metodo per estarre i pixel da pgm binario
    private PixelModel[][] parsePGMBinary(String filePath) throws IOException {
        FileInputStream fis = new FileInputStream(filePath);
        BufferedInputStream pbis = new BufferedInputStream(fis);

        String [] dimension = readHeaderInfo(pbis, true);

        // Leggere larghezza, altezza e massimo valore
        int width = Integer.parseInt(dimension[0]);
        int height = Integer.parseInt(dimension[1]);

        // Creare la matrice di Pixel
        PixelModel[][] image = new PixelModel[height][width];

        byte[] pixelData = new byte[width * height];  //array di byte che andrà a contenere i dati dei pixel dell'immagine (w*h) per il singolo valore di intensità di grigio
        int bytesRead = pbis.read(pixelData);

        if (bytesRead != pixelData.length) {
            throw new IOException("Errore nella lettura dei dati dei pixel.");
        }

        // Popola la matrice di Pixel
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                int grayscale = pixelData[i * width + j] & 0xFF; //AND logico bit a bit tra byte GrayScale e byte FF: 11111111 per eliminare il segno
                image[i][j] = new PixelModel(grayscale); // Crea un nuovo oggetto Pixel in scala di grigi
            }
        }

        pbis.close();
        return image;
    }

    // Metodo per leggere PPM (a colori) in ASCII
    private PixelModel[][] readPPM(Scanner scanner, int width, int height) {
        PixelModel[][] imageMatrix = new PixelModel[height][width];

        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                int r = scanner.nextInt();
                int g = scanner.nextInt();
                int b = scanner.nextInt();
                imageMatrix[i][j] = new PixelModel(r, g, b);
            }
        }
        return imageMatrix;
    }


    // Funzione per leggere un'immagine PPM binaria (P6)
    private PixelModel[][] parsePPMBinary(String filePath) throws IOException {
        FileInputStream fis = new FileInputStream(filePath); //crea un oggetto per leggere byte (i dati) da un file in modo sequenziale.
        BufferedInputStream bis = new BufferedInputStream(fis); //buffer per migliorare l'efficienza della lettura dei byte. Legge dati in blocchi (buffer) piuttosto che byte per byte

        String[] dimArray = readHeaderInfo(bis, true); //array di stringhe che splitta lo string builder dove c'è lo spazio
        int width = Integer.parseInt(dimArray[0]);  //la prima posizione (prima di spazio) ottiene la larghezza
        int height = Integer.parseInt(dimArray[1]); //la seconda posizione (dopo spazio) ottiene l'altezza

        // Crea la matrice di Pixel
        PixelModel[][] pixelMatrix = new PixelModel[height][width];  //array 2D con le dimensioni di larghezza e altezza immagine

        // Leggi i dati dei pixel (valori RGB binari)
        byte[] pixelData = new byte[width * height * 3]; //array di byte che andrà a contenere i dati dei pixel dell'immagine (w*h) per i tre valori di RGB (*3)
        int bytesRead = bis.read(pixelData); //variabile che contiene il numero di byte letti nel flusso

        //verifica per accertarsi che il numero di byte letti (bytesRead) sia esattamente uguale alla dimensione prevista dell'array pixelData (width * height * 3).
        if (bytesRead != width * height * 3) {
            throw new IOException("Errore nella lettura dei dati dei pixel.");
        }

        // Estrai i valori RGB e popola la matrice di Pixel
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                int index = (i * width + j) * 3;
                int red = pixelData[index] & 0xFF;
                int green = pixelData[index + 1] & 0xFF;
                int blue = pixelData[index + 2] & 0xFF;
                pixelMatrix[i][j] = new PixelModel(red, green, blue); // Crea un nuovo oggetto Pixel
            }
        }

        bis.close(); // Chiudi il BufferedInputStream
        return pixelMatrix;
    }

    //METODI DI SUPPORTO

    // Funzione di supporto per evitare che i valori dei colori escano dal range [0, 255]
    private int clamp(int value, int min, int max) {
        return Math.max(min, Math.min(max, value));
    }

    //funzione per estrarre le dimensioni dell'immagine, ignorare il magic number e il max value del colore
    private String[] readHeaderInfo(BufferedInputStream bis, boolean hasMaxColorValue) throws IOException {
        // Ignora il magic number
        while (bis.read() != '\n');  // Leggi fino a newline

        // Leggi le dimensioni dell'immagine
        StringBuilder dimensions = new StringBuilder();
        int ch;
        while ((ch = bis.read()) != '\n') {  // leggi la seconda riga per ottenere la stringa con le dimensioni
            dimensions.append((char) ch);
        }

        // Splitta la stringa del builder dove c'è lo spazio, prima di spazio larghezza, dopo spazio altezza
        String[] dimArray = dimensions.toString().trim().split(" ");

        // Ignora il valore massimo del colore se applicabile (solo per PPM e PGM)
        if (hasMaxColorValue) {
            while (bis.read() != '\n');  // Leggi fino a newline per ignorare il valore massimo del colore
        }

        return dimArray;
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















