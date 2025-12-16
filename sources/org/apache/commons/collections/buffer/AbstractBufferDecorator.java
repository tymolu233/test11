package org.apache.commons.collections.buffer;

import org.apache.commons.collections.Buffer;
import org.apache.commons.collections.collection.AbstractCollectionDecorator;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/buffer/AbstractBufferDecorator.class */
public abstract class AbstractBufferDecorator extends AbstractCollectionDecorator implements Buffer {
    protected AbstractBufferDecorator() {
    }

    protected AbstractBufferDecorator(Buffer buffer) {
        super(buffer);
    }

    protected Buffer getBuffer() {
        return (Buffer) getCollection();
    }

    @Override // org.apache.commons.collections.Buffer
    public Object get() {
        return getBuffer().get();
    }

    @Override // org.apache.commons.collections.Buffer
    public Object remove() {
        return getBuffer().remove();
    }
}
