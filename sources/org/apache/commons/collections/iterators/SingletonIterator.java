package org.apache.commons.collections.iterators;

import java.util.Iterator;
import java.util.NoSuchElementException;
import org.apache.commons.collections.ResettableIterator;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/iterators/SingletonIterator.class */
public class SingletonIterator implements Iterator, ResettableIterator {
    private final boolean removeAllowed;
    private boolean beforeFirst;
    private boolean removed;
    private Object object;

    public SingletonIterator(Object object) {
        this(object, true);
    }

    public SingletonIterator(Object object, boolean removeAllowed) {
        this.beforeFirst = true;
        this.removed = false;
        this.object = object;
        this.removeAllowed = removeAllowed;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.beforeFirst && !this.removed;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!this.beforeFirst || this.removed) {
            throw new NoSuchElementException();
        }
        this.beforeFirst = false;
        return this.object;
    }

    @Override // java.util.Iterator
    public void remove() {
        if (this.removeAllowed) {
            if (this.removed || this.beforeFirst) {
                throw new IllegalStateException();
            }
            this.object = null;
            this.removed = true;
            return;
        }
        throw new UnsupportedOperationException();
    }

    @Override // org.apache.commons.collections.ResettableIterator
    public void reset() {
        this.beforeFirst = true;
    }
}
