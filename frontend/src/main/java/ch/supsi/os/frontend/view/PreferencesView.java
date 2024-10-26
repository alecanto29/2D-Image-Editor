package ch.supsi.os.frontend.view;

import ch.supsi.os.frontend.controller.AboutEventHandler;
import ch.supsi.os.frontend.controller.EventHandler;
import ch.supsi.os.frontend.controller.PreferencesEventHandler;
import ch.supsi.os.frontend.model.AboutModelInterface;
import ch.supsi.os.frontend.model.AbstractModel;
import ch.supsi.os.frontend.model.PreferencesModelInterface;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class PreferencesView implements AdditionalStageInterface{
    @FXML
    private BorderPane pane;
    @FXML
    private RadioButton lightThemeRadio;
    @FXML
    private RadioButton darkThemeRadio;
    private ToggleGroup themeToggleGroup;
    @FXML
    private ComboBox<String> languageComboBox;
    @FXML
    private Button saveButton;

    private Stage stage;

    private PreferencesModelInterface preferencesModel;
    private PreferencesEventHandler preferencesEventHandler;

    private static PreferencesView myself;

    public static PreferencesView getInstance() {
        if (myself == null) {
            myself = new PreferencesView();

            try {
                URL fxmlUrl = AboutView.class.getResource("/fxml/Preferences.fxml");
                if (fxmlUrl != null) {
                    FXMLLoader fxmlLoader = new FXMLLoader(fxmlUrl);
                    fxmlLoader.setController(myself);
                    fxmlLoader.load();

                    // Creazione dello Stage dopo il caricamento del file FXML
                    myself.stage = new Stage();
                    myself.stage.setScene(new Scene(myself.pane));
                    myself.stage.setTitle("Preferences");
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        return myself;
    }

    private PreferencesView() {
    }

    @Override
    public Stage getStage() {
        return this.stage;
    }

    @Override
    public void initialize(EventHandler eventHandler, AbstractModel model) {
        preferencesEventHandler = (PreferencesEventHandler) eventHandler;
        preferencesModel = (PreferencesModelInterface) model;

        // Configura il ToggleGroup per i RadioButton del tema
        themeToggleGroup = new ToggleGroup();
        lightThemeRadio.setToggleGroup(themeToggleGroup);
        darkThemeRadio.setToggleGroup(themeToggleGroup);

        // Imposta il valore predefinito del ComboBox per la lingua
        languageComboBox.setValue("Italiano");

        this.createBehaviour();
        update();
    }

    private void createBehaviour() {
        // Gestione del pulsante "Chiudi"
        this.saveButton.setOnAction(event -> this.preferencesEventHandler.savePreferences(lightThemeRadio.isSelected() ? "light" : "dark",
                languageComboBox.getValue(), stage));
    }

    @Override
    public void update() {
    }
}
