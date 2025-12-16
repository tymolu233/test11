package org.attoparser;

import org.thymeleaf.standard.processor.StandardRemoveTagProcessor;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/attoparser-2.0.5.RELEASE.jar:org/attoparser/HtmlBodyAutoCloseElement.class */
final class HtmlBodyAutoCloseElement extends HtmlAutoOpenCloseElement {
    private static final String[] ARRAY_HTML_BODY = {"html", StandardRemoveTagProcessor.VALUE_BODY};

    HtmlBodyAutoCloseElement(String name, String[] autoCloseElements, String[] autoCloseLimits) {
        super(name, ARRAY_HTML_BODY, null, autoCloseElements, autoCloseLimits);
    }
}
