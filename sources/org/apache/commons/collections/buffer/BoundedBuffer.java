package org.apache.commons.collections.buffer;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Collection;
import java.util.Iterator;
import org.apache.commons.collections.BoundedCollection;
import org.apache.commons.collections.Buffer;
import org.apache.commons.collections.BufferOverflowException;
import org.apache.commons.collections.BufferUnderflowException;
import org.apache.commons.collections.iterators.AbstractIteratorDecorator;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/buffer/BoundedBuffer.class */
public class BoundedBuffer extends SynchronizedBuffer implements BoundedCollection {
    private static final long serialVersionUID = 1536432911093974264L;
    private final int maximumSize;
    private final long timeout;

    public static BoundedBuffer decorate(Buffer buffer, int maximumSize) {
        return new BoundedBuffer(buffer, maximumSize, 0L);
    }

    public static BoundedBuffer decorate(Buffer buffer, int maximumSize, long timeout) {
        return new BoundedBuffer(buffer, maximumSize, timeout);
    }

    protected BoundedBuffer(Buffer buffer, int maximumSize, long timeout) {
        super(buffer);
        if (maximumSize < 1) {
            throw new IllegalArgumentException();
        }
        this.maximumSize = maximumSize;
        this.timeout = timeout;
    }

    @Override // org.apache.commons.collections.buffer.SynchronizedBuffer, org.apache.commons.collections.Buffer
    public Object remove() {
        Object returnValue;
        synchronized (this.lock) {
            returnValue = getBuffer().remove();
            this.lock.notifyAll();
        }
        return returnValue;
    }

    @Override // org.apache.commons.collections.collection.SynchronizedCollection, java.util.Collection
    public boolean add(Object o) {
        boolean zAdd;
        synchronized (this.lock) {
            timeoutWait(1);
            zAdd = getBuffer().add(o);
        }
        return zAdd;
    }

    @Override // org.apache.commons.collections.collection.SynchronizedCollection, java.util.Collection
    public boolean addAll(Collection c) {
        boolean zAddAll;
        synchronized (this.lock) {
            timeoutWait(c.size());
            zAddAll = getBuffer().addAll(c);
        }
        return zAddAll;
    }

    @Override // org.apache.commons.collections.collection.SynchronizedCollection, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return new NotifyingIterator(this, this.collection.iterator());
    }

    private void timeoutWait(int nAdditions) throws InterruptedException {
        if (nAdditions > this.maximumSize) {
            throw new BufferOverflowException(new StringBuffer().append("Buffer size cannot exceed ").append(this.maximumSize).toString());
        }
        if (this.timeout <= 0) {
            if (getBuffer().size() + nAdditions > this.maximumSize) {
                throw new BufferOverflowException(new StringBuffer().append("Buffer size cannot exceed ").append(this.maximumSize).toString());
            }
            return;
        }
        long expiration = System.currentTimeMillis() + this.timeout;
        for (long timeLeft = expiration - System.currentTimeMillis(); timeLeft > 0 && getBuffer().size() + nAdditions > this.maximumSize; timeLeft = expiration - System.currentTimeMillis()) {
            try {
                this.lock.wait(timeLeft);
            } catch (InterruptedException ex) {
                PrintWriter out = new PrintWriter(new StringWriter());
                ex.printStackTrace(out);
                throw new BufferUnderflowException(new StringBuffer().append("Caused by InterruptedException: ").append(out.toString()).toString());
            }
        }
        if (getBuffer().size() + nAdditions > this.maximumSize) {
            throw new BufferOverflowException("Timeout expired");
        }
    }

    @Override // org.apache.commons.collections.BoundedCollection
    public boolean isFull() {
        return size() == maxSize();
    }

    @Override // org.apache.commons.collections.BoundedCollection
    public int maxSize() {
        return this.maximumSize;
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/buffer/BoundedBuffer$NotifyingIterator.class */
    private class NotifyingIterator extends AbstractIteratorDecorator {
        private final BoundedBuffer this$0;

        public NotifyingIterator(BoundedBuffer boundedBuffer, Iterator it) {
            super(it);
            this.this$0 = boundedBuffer;
        }

        @Override // org.apache.commons.collections.iterators.AbstractIteratorDecorator, java.util.Iterator
        public void remove() {
            synchronized (this.this$0.lock) {
                this.iterator.remove();
                this.this$0.lock.notifyAll();
            }
        }
    }
}
