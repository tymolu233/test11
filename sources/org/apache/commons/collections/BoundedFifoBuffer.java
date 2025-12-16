package org.apache.commons.collections;

import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/BoundedFifoBuffer.class */
public class BoundedFifoBuffer extends AbstractCollection implements Buffer, BoundedCollection {
    private final Object[] m_elements;
    private int m_start;
    private int m_end;
    private boolean m_full;
    private final int maxElements;

    public BoundedFifoBuffer() {
        this(32);
    }

    public BoundedFifoBuffer(int size) {
        this.m_start = 0;
        this.m_end = 0;
        this.m_full = false;
        if (size <= 0) {
            throw new IllegalArgumentException("The size must be greater than 0");
        }
        this.m_elements = new Object[size];
        this.maxElements = this.m_elements.length;
    }

    public BoundedFifoBuffer(Collection coll) {
        this(coll.size());
        addAll(coll);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        int size;
        if (this.m_end < this.m_start) {
            size = (this.maxElements - this.m_start) + this.m_end;
        } else if (this.m_end == this.m_start) {
            size = this.m_full ? this.maxElements : 0;
        } else {
            size = this.m_end - this.m_start;
        }
        return size;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // org.apache.commons.collections.BoundedCollection
    public boolean isFull() {
        return size() == this.maxElements;
    }

    @Override // org.apache.commons.collections.BoundedCollection
    public int maxSize() {
        return this.maxElements;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        this.m_full = false;
        this.m_start = 0;
        this.m_end = 0;
        Arrays.fill(this.m_elements, (Object) null);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean add(Object element) {
        if (null == element) {
            throw new NullPointerException("Attempted to add null object to buffer");
        }
        if (this.m_full) {
            throw new BufferOverflowException(new StringBuffer().append("The buffer cannot hold more than ").append(this.maxElements).append(" objects.").toString());
        }
        Object[] objArr = this.m_elements;
        int i = this.m_end;
        this.m_end = i + 1;
        objArr[i] = element;
        if (this.m_end >= this.maxElements) {
            this.m_end = 0;
        }
        if (this.m_end == this.m_start) {
            this.m_full = true;
            return true;
        }
        return true;
    }

    @Override // org.apache.commons.collections.Buffer
    public Object get() {
        if (isEmpty()) {
            throw new BufferUnderflowException("The buffer is already empty");
        }
        return this.m_elements[this.m_start];
    }

    @Override // org.apache.commons.collections.Buffer
    public Object remove() {
        if (isEmpty()) {
            throw new BufferUnderflowException("The buffer is already empty");
        }
        Object element = this.m_elements[this.m_start];
        if (null != element) {
            Object[] objArr = this.m_elements;
            int i = this.m_start;
            this.m_start = i + 1;
            objArr[i] = null;
            if (this.m_start >= this.maxElements) {
                this.m_start = 0;
            }
            this.m_full = false;
        }
        return element;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int increment(int index) {
        int index2 = index + 1;
        if (index2 >= this.maxElements) {
            index2 = 0;
        }
        return index2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int decrement(int index) {
        int index2 = index - 1;
        if (index2 < 0) {
            index2 = this.maxElements - 1;
        }
        return index2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return new Iterator(this) { // from class: org.apache.commons.collections.BoundedFifoBuffer.1
            private int index;
            private int lastReturnedIndex = -1;
            private boolean isFirst;
            private final BoundedFifoBuffer this$0;

            {
                this.this$0 = this;
                this.index = this.this$0.m_start;
                this.isFirst = this.this$0.m_full;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.isFirst || this.index != this.this$0.m_end;
            }

            @Override // java.util.Iterator
            public Object next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                this.isFirst = false;
                this.lastReturnedIndex = this.index;
                this.index = this.this$0.increment(this.index);
                return this.this$0.m_elements[this.lastReturnedIndex];
            }

            @Override // java.util.Iterator
            public void remove() {
                if (this.lastReturnedIndex == -1) {
                    throw new IllegalStateException();
                }
                if (this.lastReturnedIndex == this.this$0.m_start) {
                    this.this$0.remove();
                    this.lastReturnedIndex = -1;
                    return;
                }
                int i = this.lastReturnedIndex + 1;
                while (i != this.this$0.m_end) {
                    if (i >= this.this$0.maxElements) {
                        this.this$0.m_elements[i - 1] = this.this$0.m_elements[0];
                        i = 0;
                    } else {
                        this.this$0.m_elements[i - 1] = this.this$0.m_elements[i];
                        i++;
                    }
                }
                this.lastReturnedIndex = -1;
                this.this$0.m_end = this.this$0.decrement(this.this$0.m_end);
                this.this$0.m_elements[this.this$0.m_end] = null;
                this.this$0.m_full = false;
                this.index = this.this$0.decrement(this.index);
            }
        };
    }
}
