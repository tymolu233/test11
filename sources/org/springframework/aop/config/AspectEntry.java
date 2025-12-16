package org.springframework.aop.config;

import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.springframework.beans.factory.parsing.ParseState;
import org.springframework.util.StringUtils;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-aop-5.3.23.jar:org/springframework/aop/config/AspectEntry.class */
public class AspectEntry implements ParseState.Entry {

    /* renamed from: id */
    private final String f643id;
    private final String ref;

    public AspectEntry(String id, String ref) {
        this.f643id = id;
        this.ref = ref;
    }

    public String toString() {
        return "Aspect: " + (StringUtils.hasLength(this.f643id) ? "id='" + this.f643id + OperatorName.SHOW_TEXT_LINE : "ref='" + this.ref + OperatorName.SHOW_TEXT_LINE);
    }
}
