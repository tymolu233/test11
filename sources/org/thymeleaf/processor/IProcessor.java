package org.thymeleaf.processor;

import org.thymeleaf.templatemode.TemplateMode;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/thymeleaf-3.0.15.RELEASE.jar:org/thymeleaf/processor/IProcessor.class */
public interface IProcessor {
    TemplateMode getTemplateMode();

    int getPrecedence();
}
