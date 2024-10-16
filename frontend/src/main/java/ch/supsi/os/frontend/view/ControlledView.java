package ch.supsi.os.frontend.view;

import ch.supsi.os.frontend.controller.EventHandler;
import ch.supsi.os.frontend.model.AbstractModel;
import org.w3c.dom.views.AbstractView;

public interface ControlledView extends DataView{
    void initialize(EventHandler eventHandler, AbstractModel model);
}
