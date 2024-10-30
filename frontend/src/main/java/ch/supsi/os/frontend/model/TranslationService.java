package ch.supsi.os.frontend.model;

import ch.supsi.backend.application.TranslationController;
import ch.supsi.os.frontend.view.ControlledFxView;
import ch.supsi.os.frontend.view.MenuBarView;
import ch.supsi.os.frontend.view.PipelineView;
import javafx.scene.Node;

public class TranslationService {
    private static TranslationService myself;
    private final TranslationController translationController;

    public static TranslationService getInstance() {
        if (myself == null) {
            myself = new TranslationService();
        }

        return myself;
    }

    public TranslationService() {
        this.translationController = TranslationController.getInstance();
    }

    public void updateMenuBar(MenuBarView menuBarView) {

        menuBarView.setFileMenuText(translationController.translate("menu.file"));
//        menuBarView.setEditMenuText(translationController.translate("menu.edit"));
//        menuBarView.setHelpMenuText(translationController.translate("menu.help"));
        menuBarView.setOpenMenuItemText(translationController.translate("menu.open"));
        menuBarView.setSaveMenuItemText(translationController.translate("menu.save"));
        menuBarView.setSaveAsMenuItemText(translationController.translate("menu.saveAs"));
        menuBarView.setQuitMenuItemText(translationController.translate("menu.quit"));
        menuBarView.setPreferencesMenuItemText(translationController.translate("menu.preferences"));
        menuBarView.setAboutMenuItemText(translationController.translate("menu.about"));
    }

    public void updatePipeLine(PipelineView pipelineView){
        pipelineView.setCancelButton(translationController.translate("pipeline.cancel"));
        pipelineView.setRunButton(translationController.translate("pipeline.run"));
    }

    public String translateTransformationName(String transformationKey) {
        return translationController.translate(transformationKey);
    }

}
