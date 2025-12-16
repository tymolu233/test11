package org.apache.commons.collections.buffer;

import org.apache.commons.collections.Buffer;
import org.apache.commons.collections.functors.InstanceofPredicate;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/buffer/TypedBuffer.class */
public class TypedBuffer {
    public static Buffer decorate(Buffer buffer, Class type) {
        return new PredicatedBuffer(buffer, InstanceofPredicate.getInstance(type));
    }

    protected TypedBuffer() {
    }
}
