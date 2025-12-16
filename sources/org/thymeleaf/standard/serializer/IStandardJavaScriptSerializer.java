package org.thymeleaf.standard.serializer;

import java.io.Writer;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/thymeleaf-3.0.15.RELEASE.jar:org/thymeleaf/standard/serializer/IStandardJavaScriptSerializer.class */
public interface IStandardJavaScriptSerializer {
    void serializeValue(Object obj, Writer writer);
}
