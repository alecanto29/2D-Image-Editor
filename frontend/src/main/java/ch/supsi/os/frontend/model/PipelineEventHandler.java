package ch.supsi.os.frontend.model;

import ch.supsi.os.frontend.controller.EventHandler;

import java.io.IOException;

public interface PipelineEventHandler extends EventHandler {
    void cancelPipeline();
    void run();
}
