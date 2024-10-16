package ch.supsi.os.frontend.view;

import ch.supsi.os.frontend.model.AbstractModel;
import javafx.scene.Node;

public interface UncontrolledView extends DataView{
    void initialize(AbstractModel model);

}
