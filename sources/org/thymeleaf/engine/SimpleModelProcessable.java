package org.thymeleaf.engine;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/thymeleaf-3.0.15.RELEASE.jar:org/thymeleaf/engine/SimpleModelProcessable.class */
final class SimpleModelProcessable implements IEngineProcessable {
    private final Model model;
    private final ITemplateHandler modelHandler;
    private final TemplateFlowController flowController;
    private int offset = 0;

    SimpleModelProcessable(Model model, ITemplateHandler modelHandler, TemplateFlowController flowController) {
        this.model = model;
        this.modelHandler = modelHandler;
        this.flowController = flowController;
    }

    @Override // org.thymeleaf.engine.IEngineProcessable
    public boolean process() {
        if (this.flowController.stopProcessing) {
            return false;
        }
        this.offset += this.model.process(this.modelHandler, this.offset, this.flowController);
        return this.offset == this.model.queueSize && !this.flowController.stopProcessing;
    }

    ITemplateHandler getModelHandler() {
        return this.modelHandler;
    }

    Model getModel() {
        return this.model;
    }
}
