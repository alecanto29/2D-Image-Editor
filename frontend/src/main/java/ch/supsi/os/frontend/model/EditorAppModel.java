package ch.supsi.os.frontend.model;

import ch.supsi.backend.application.PreferencesController;

import java.util.HashMap;
import java.util.Map;

public class EditorAppModel extends AbstractModel implements EditorAppModelInterface {
    private static EditorAppModel myself;

    private final PreferencesController preferencesController;

    public static EditorAppModel getInstance() {
        if (myself == null) {
            myself = new EditorAppModel();
        }
        return myself;
    }

    public EditorAppModel() {
        preferencesController = PreferencesController.getInstance();
    }

    @Override
    public void savePreferences(String theme, String language) {
        Map<String, String> preferencesMap = new HashMap<>();

        //se la stringa è light, si salva direttamente la path del css light così quando si caricano le preferenze si ha già l'accesso al css
        //switch per salvare sigle lingue

        switch (language.toLowerCase()) {
            case "inglese":
                preferencesMap.put("language", "en-US");
                break;
            case "italiano":
                preferencesMap.put("language", "it-IT");
                break;
            default:
                break;
        }


        preferencesMap.put("theme", theme);
        preferencesController.savePreferences(preferencesMap);
    }
}
