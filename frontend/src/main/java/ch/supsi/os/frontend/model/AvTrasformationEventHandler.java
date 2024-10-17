package ch.supsi.os.frontend.model;

import ch.supsi.os.frontend.controller.EventHandler;

public interface AvTrasformationEventHandler extends EventHandler {
    void addTrasformation(AbstractTransformation trasformation);
}
