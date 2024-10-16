package ch.supsi.os.frontend.view;

import ch.supsi.os.frontend.controller.EventHandler;
import ch.supsi.os.frontend.model.AbstractModel;
import ch.supsi.os.frontend.model.MenuBarEventHandler;
import ch.supsi.os.frontend.model.PipelineEventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;
import java.net.URL;

public class MenuBarView implements ControlledFxView{

    @FXML
    private MenuBar menuBar;

    @FXML
    private Menu fileMenu;
    @FXML
    private Menu editMenu;
    @FXML
    private Menu helpMenu;

    @FXML
    private MenuItem openMenuItem;
    @FXML
    private MenuItem saveMenuItem;
    @FXML
    private MenuItem saveAsMenuItem;
    @FXML
    private MenuItem quitMenuItem;
    @FXML
    private MenuItem preferencesMenuItem;
    @FXML
    private MenuItem aboutMenuItem;
    @FXML
    private MenuItem helpMenuItem;

    private MenuBarEventHandler menuBarEventHandler;
    private static MenuBarView myself;

    public static MenuBarView getInstance() {
        if (myself == null) {
            myself = new MenuBarView();

            try {
                URL fxmlUrl = PipelineView.class.getResource("/fxml/MenuBar.fxml");
                if (fxmlUrl != null) {
                    FXMLLoader fxmlLoader = new FXMLLoader(fxmlUrl);
                    fxmlLoader.setController(myself);
                    fxmlLoader.load();
                }

            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        return myself;
    }
    @Override
    public Node getNode() {
        return this.menuBar;
    }

    @Override
    public void initialize(EventHandler eventHandler, AbstractModel model) {
        this.createBehaviour();
        this.menuBarEventHandler = (MenuBarEventHandler) eventHandler;
    }

    private void createBehaviour() {
        this.saveMenuItem.setOnAction(event -> this.menuBarEventHandler.save());
        this.saveAsMenuItem.setOnAction(event -> this.menuBarEventHandler.saveAs());
        this.openMenuItem.setOnAction(event -> this.menuBarEventHandler.open());
        this.quitMenuItem.setOnAction(event -> this.menuBarEventHandler.quit());

        this.preferencesMenuItem.setOnAction(event -> this.menuBarEventHandler.preference());

        this.aboutMenuItem.setOnAction(event -> this.menuBarEventHandler.about());
    }

    @Override
    public void update() {
        // get your data from the model, if needed
        // then update this view here
        System.out.println(this.getClass().getSimpleName() + " updated..." + System.currentTimeMillis());
    }
}
