package ch.supsi.backend.dataAccess;

import ch.supsi.backend.dataAccess.ExstensionsIO.IOinterface;
import ch.supsi.backend.domain.PixelModel;
import org.reflections.Reflections;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class ImageIO implements ImageIOInterface{

    private static ImageIO instance;
    private Set<Class<? extends IOinterface>> ioClasses;

    // Singleton: costruttore privato
    private ImageIO() {
        ioClasses = new HashSet<>();
        populateIOClasses();
    }

    // Metodo per ottenere l'istanza singleton
    public static ImageIO getInstance() {
        if (instance == null) {
            instance = new ImageIO();
        }
        return instance;
    }

    // Usa Reflections per trovare automaticamente tutte le classi che implementano IOinterface
    private void populateIOClasses() {
        Reflections reflections = new Reflections("ch.supsi.backend.dataAccess.ExstensionsIO");

        // Trova tutte le classi che implementano IOinterface
        Set<Class<? extends IOinterface>> classes = reflections.getSubTypesOf(IOinterface.class);
        ioClasses.addAll(classes); // Aggiungi tutte le classi trovate al set
    }

    //metodo per leggere il magic number
    @Override
    public String readMagicNumber(String imagePath){
        File file = new File(imagePath);

        try (InputStream inputStream = new FileInputStream(file)) {
            Scanner scanner = new Scanner(inputStream);
            String magicNumber = scanner.nextLine();

            //###CONTROLLO MAGIC NUMBER###
            if (!magicNumber.startsWith("P")) {
                throw new IOException("Formato non supportato");
            }

            return magicNumber;
        }catch (IOException e){
            e.printStackTrace();
        }

        return null;
    }

    //metodo per estrarre i pixel da un'immagine
    @Override
    public PixelModel[][] load(String imagePath) {
        File file = new File(imagePath);

        try (InputStream inputStream = new FileInputStream(file)) {
            Scanner scanner = new Scanner(inputStream);
            String magicNumber = scanner.nextLine();
            
            //###CONTROLLO MAGIC NUMBER###
            if (!magicNumber.startsWith("P")) {
                throw new IOException("Formato non supportato");
            }
            
            IOinterface identifiedClass = getInstanceByMagicNumber(magicNumber);
            
            //###CONTROLLO CLASSE IDENTIFICATA###
            if(identifiedClass == null) {
                throw new IOException("Formato non supportato");
            }
            
            // Legge altezza e larghezza immagine
            int width = scanner.nextInt();
            int height = scanner.nextInt();

            //ritorna la matrice costruita
            return identifiedClass.getMatrix(scanner, width, height);
            
        }catch (IOException e){
            e.printStackTrace();
        }

        return null;
    }

    public void saveImageWithMagicNumber(String exportPath, String magicNumber, PixelModel[][] pixelMatrix) {
        IOinterface formatInstance = getInstanceByMagicNumber(magicNumber);

        if (formatInstance != null) {
            formatInstance.save(exportPath, pixelMatrix);
        } else {
            throw new IllegalArgumentException("Formato non supportato: " + magicNumber);
        }
    }

    // Metodo privato che controlla il magic number
    public IOinterface getInstanceByMagicNumber(String magicNumber) {
        for (Class<? extends IOinterface> ioClass : ioClasses) {
            try {
                // Creiamo una nuova istanza della classe
                IOinterface ioInstance = ioClass.getDeclaredConstructor().newInstance();

                // Controlliamo il magic number
                if (ioInstance.getMagicNumber().equals(magicNumber)) {


                    //### esci da questo ciclo, prendi l'estensione di ioInstance, ricicla le classi per popolare una mappa con le estensioni delle classi compatibili.
                    //il file chooser accede a quella mappa per visualizzare le estensioni disponibili, quando l'utente seleziona l'estensione giusta si riciclano le classi per trovare la classe specificata dall'utente e invocare il metodo save.



                    return ioInstance; // Restituisce l'istanza se il magic number corrisponde
                }

            } catch (InstantiationException | IllegalAccessException | NoSuchMethodException |
                     InvocationTargetException e) {
                e.printStackTrace(); // Gestione eccezioni se la classe non può essere istanziata
            }
        }

        return null; // Se nessuna classe corrisponde al magic number
    }

    public IOinterface getInstanceByFormat(String format) {
        for (Class<? extends IOinterface> ioClass : ioClasses) {
            try {
                // Crea una nuova istanza della classe
                IOinterface ioInstance = ioClass.getDeclaredConstructor().newInstance();

                // Controlla se il formato corrisponde a quello desiderato
                if (ioInstance.getFormat().equalsIgnoreCase(format)) {
                    return ioInstance; // Restituisce l'istanza se il formato corrisponde
                }

            } catch (InstantiationException | IllegalAccessException | NoSuchMethodException |
                     InvocationTargetException e) {
                e.printStackTrace(); // Gestione delle eccezioni se la classe non può essere istanziata
            }
        }

        return null; // Se nessuna classe corrisponde al formato specificato
    }



}
