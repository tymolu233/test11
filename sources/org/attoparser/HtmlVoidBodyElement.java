package org.attoparser;

import org.apache.fontbox.ttf.HeaderTable;
import org.thymeleaf.standard.processor.StandardRemoveTagProcessor;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/attoparser-2.0.5.RELEASE.jar:org/attoparser/HtmlVoidBodyElement.class */
final class HtmlVoidBodyElement extends HtmlVoidAutoOpenCloseElement {
    private static final String[] ARRAY_HTML_BODY = {"html", StandardRemoveTagProcessor.VALUE_BODY};
    private static final String[] ARRAY_HEAD = {HeaderTable.TAG};
    private static final String[] AUTO_CLOSE_LIMITS = {"script", "template", "element", "decorator", "content", "shadow"};

    HtmlVoidBodyElement(String name) {
        super(name, ARRAY_HTML_BODY, null, ARRAY_HEAD, AUTO_CLOSE_LIMITS);
    }
}
