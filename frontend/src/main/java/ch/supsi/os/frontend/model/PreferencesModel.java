package ch.supsi.os.frontend.model;

import ch.supsi.backend.application.PipelineControllerBack;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Properties;
import java.util.prefs.Preferences;

public class PreferencesModel extends AbstractModel implements PreferencesModelInterface {
    private static PreferencesModel myself;

    private static final String PREF_FILE_PATH = "/resources/preferences.properties";

    public static PreferencesModel getInstance() {
        if (myself == null) {
            myself = new PreferencesModel();
        }
        return myself;
    }

    @Override
    public void savePreferences(String theme, String language) {
        Properties props = new Properties();
        props.setProperty("theme", theme); //se la stringa è light, si salva direttamente la path del css light così quando si caricano le preferenze si ha già l'accesso al css
        props.setProperty("language", language); //switch per salvare sigle lingue

        try (OutputStream out = new FileOutputStream(PREF_FILE_PATH)) {
            props.store(out, "User Preferences");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
