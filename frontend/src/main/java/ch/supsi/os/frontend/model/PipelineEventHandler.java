package ch.supsi.os.frontend.model;

import ch.supsi.os.frontend.controller.EventHandler;

public interface PipelineEventHandler extends EventHandler {
    void undo();
    void run();
}
