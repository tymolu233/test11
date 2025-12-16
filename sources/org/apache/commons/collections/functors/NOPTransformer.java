package org.apache.commons.collections.functors;

import java.io.Serializable;
import org.apache.commons.collections.Transformer;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/functors/NOPTransformer.class */
public class NOPTransformer implements Transformer, Serializable {
    private static final long serialVersionUID = 2133891748318574490L;
    public static final Transformer INSTANCE = new NOPTransformer();

    public static Transformer getInstance() {
        return INSTANCE;
    }

    private NOPTransformer() {
    }

    @Override // org.apache.commons.collections.Transformer
    public Object transform(Object input) {
        return input;
    }
}
