package org.apache.commons.collections.functors;

import java.io.Serializable;
import org.apache.commons.collections.Closure;
import org.apache.commons.collections.FunctorException;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/functors/ExceptionClosure.class */
public final class ExceptionClosure implements Closure, Serializable {
    private static final long serialVersionUID = 7179106032121985545L;
    public static final Closure INSTANCE = new ExceptionClosure();

    public static Closure getInstance() {
        return INSTANCE;
    }

    private ExceptionClosure() {
    }

    @Override // org.apache.commons.collections.Closure
    public void execute(Object input) {
        throw new FunctorException("ExceptionClosure invoked");
    }
}
