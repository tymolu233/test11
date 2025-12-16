package org.apache.commons.collections.functors;

import java.io.Serializable;
import org.apache.commons.collections.FunctorException;
import org.apache.commons.collections.Transformer;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/functors/ExceptionTransformer.class */
public final class ExceptionTransformer implements Transformer, Serializable {
    private static final long serialVersionUID = 7179106032121985545L;
    public static final Transformer INSTANCE = new ExceptionTransformer();

    public static Transformer getInstance() {
        return INSTANCE;
    }

    private ExceptionTransformer() {
    }

    @Override // org.apache.commons.collections.Transformer
    public Object transform(Object input) {
        throw new FunctorException("ExceptionTransformer invoked");
    }
}
