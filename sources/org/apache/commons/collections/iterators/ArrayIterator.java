package org.apache.commons.collections.iterators;

import java.lang.reflect.Array;
import java.util.NoSuchElementException;
import org.apache.catalina.Lifecycle;
import org.apache.commons.collections.ResettableIterator;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/iterators/ArrayIterator.class */
public class ArrayIterator implements ResettableIterator {
    protected Object array;
    protected int startIndex;
    protected int endIndex;
    protected int index;

    public ArrayIterator() {
        this.startIndex = 0;
        this.endIndex = 0;
        this.index = 0;
    }

    public ArrayIterator(Object array) {
        this.startIndex = 0;
        this.endIndex = 0;
        this.index = 0;
        setArray(array);
    }

    public ArrayIterator(Object array, int startIndex) {
        this.startIndex = 0;
        this.endIndex = 0;
        this.index = 0;
        setArray(array);
        checkBound(startIndex, Lifecycle.START_EVENT);
        this.startIndex = startIndex;
        this.index = startIndex;
    }

    public ArrayIterator(Object array, int startIndex, int endIndex) {
        this.startIndex = 0;
        this.endIndex = 0;
        this.index = 0;
        setArray(array);
        checkBound(startIndex, Lifecycle.START_EVENT);
        checkBound(endIndex, "end");
        if (endIndex < startIndex) {
            throw new IllegalArgumentException("End index must not be less than start index.");
        }
        this.startIndex = startIndex;
        this.endIndex = endIndex;
        this.index = startIndex;
    }

    protected void checkBound(int bound, String type) {
        if (bound > this.endIndex) {
            throw new ArrayIndexOutOfBoundsException(new StringBuffer().append("Attempt to make an ArrayIterator that ").append(type).append("s beyond the end of the array. ").toString());
        }
        if (bound < 0) {
            throw new ArrayIndexOutOfBoundsException(new StringBuffer().append("Attempt to make an ArrayIterator that ").append(type).append("s before the start of the array. ").toString());
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.index < this.endIndex;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object obj = this.array;
        int i = this.index;
        this.index = i + 1;
        return Array.get(obj, i);
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("remove() method is not supported");
    }

    public Object getArray() {
        return this.array;
    }

    public void setArray(Object array) {
        this.endIndex = Array.getLength(array);
        this.startIndex = 0;
        this.array = array;
        this.index = 0;
    }

    @Override // org.apache.commons.collections.ResettableIterator
    public void reset() {
        this.index = this.startIndex;
    }
}
