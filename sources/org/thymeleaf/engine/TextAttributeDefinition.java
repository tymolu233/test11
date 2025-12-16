package org.thymeleaf.engine;

import java.util.Set;
import org.thymeleaf.processor.element.IElementProcessor;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/thymeleaf-3.0.15.RELEASE.jar:org/thymeleaf/engine/TextAttributeDefinition.class */
public final class TextAttributeDefinition extends AttributeDefinition {
    TextAttributeDefinition(TextAttributeName name, Set<IElementProcessor> associatedProcessors) {
        super(name, associatedProcessors);
    }
}
