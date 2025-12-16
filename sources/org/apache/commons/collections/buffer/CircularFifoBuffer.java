package org.apache.commons.collections.buffer;

import java.util.Collection;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/buffer/CircularFifoBuffer.class */
public class CircularFifoBuffer extends BoundedFifoBuffer {
    private static final long serialVersionUID = -8423413834657610406L;

    public CircularFifoBuffer() {
        super(32);
    }

    public CircularFifoBuffer(int size) {
        super(size);
    }

    public CircularFifoBuffer(Collection coll) {
        super(coll);
    }

    @Override // org.apache.commons.collections.buffer.BoundedFifoBuffer, java.util.AbstractCollection, java.util.Collection
    public boolean add(Object element) {
        if (isFull()) {
            remove();
        }
        return super.add(element);
    }
}
