package org.thymeleaf.engine;

import java.util.Set;
import org.thymeleaf.processor.element.IElementProcessor;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/thymeleaf-3.0.15.RELEASE.jar:org/thymeleaf/engine/XMLAttributeDefinition.class */
public final class XMLAttributeDefinition extends AttributeDefinition {
    XMLAttributeDefinition(XMLAttributeName name, Set<IElementProcessor> associatedProcessors) {
        super(name, associatedProcessors);
    }
}
