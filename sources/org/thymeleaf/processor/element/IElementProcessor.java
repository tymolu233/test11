package org.thymeleaf.processor.element;

import org.thymeleaf.processor.IProcessor;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/thymeleaf-3.0.15.RELEASE.jar:org/thymeleaf/processor/element/IElementProcessor.class */
public interface IElementProcessor extends IProcessor {
    MatchingElementName getMatchingElementName();

    MatchingAttributeName getMatchingAttributeName();
}
