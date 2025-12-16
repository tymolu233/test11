package org.attoparser;

import org.apache.fontbox.ttf.HeaderTable;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/attoparser-2.0.5.RELEASE.jar:org/attoparser/HtmlHeadElement.class */
final class HtmlHeadElement extends HtmlAutoOpenElement {
    private static final String[] ARRAY_HTML_HEAD = {"html", HeaderTable.TAG};

    HtmlHeadElement(String name) {
        super(name, ARRAY_HTML_HEAD, null);
    }
}
