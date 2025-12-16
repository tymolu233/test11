package org.thymeleaf.exceptions;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/thymeleaf-3.0.15.RELEASE.jar:org/thymeleaf/exceptions/TemplateEngineException.class */
public abstract class TemplateEngineException extends RuntimeException {
    private static final long serialVersionUID = -1080862110715121407L;

    protected TemplateEngineException(String message, Throwable cause) {
        super(message, cause);
    }

    protected TemplateEngineException(String message) {
        super(message);
    }
}
