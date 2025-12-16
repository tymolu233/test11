package org.apache.commons.collections;

import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/UnboundedFifoBuffer.class */
public class UnboundedFifoBuffer extends AbstractCollection implements Buffer {
    protected Object[] m_buffer;
    protected int m_head;
    protected int m_tail;

    public UnboundedFifoBuffer() {
        this(32);
    }

    public UnboundedFifoBuffer(int initialSize) {
        if (initialSize <= 0) {
            throw new IllegalArgumentException("The size must be greater than 0");
        }
        this.m_buffer = new Object[initialSize + 1];
        this.m_head = 0;
        this.m_tail = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        int size;
        if (this.m_tail < this.m_head) {
            size = (this.m_buffer.length - this.m_head) + this.m_tail;
        } else {
            size = this.m_tail - this.m_head;
        }
        return size;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean add(Object obj) {
        if (obj == null) {
            throw new NullPointerException("Attempted to add null object to buffer");
        }
        if (size() + 1 >= this.m_buffer.length) {
            Object[] tmp = new Object[((this.m_buffer.length - 1) * 2) + 1];
            int j = 0;
            int i = this.m_head;
            while (i != this.m_tail) {
                tmp[j] = this.m_buffer[i];
                this.m_buffer[i] = null;
                j++;
                i++;
                if (i == this.m_buffer.length) {
                    i = 0;
                }
            }
            this.m_buffer = tmp;
            this.m_head = 0;
            this.m_tail = j;
        }
        this.m_buffer[this.m_tail] = obj;
        this.m_tail++;
        if (this.m_tail >= this.m_buffer.length) {
            this.m_tail = 0;
            return true;
        }
        return true;
    }

    @Override // org.apache.commons.collections.Buffer
    public Object get() {
        if (isEmpty()) {
            throw new BufferUnderflowException("The buffer is already empty");
        }
        return this.m_buffer[this.m_head];
    }

    @Override // org.apache.commons.collections.Buffer
    public Object remove() {
        if (isEmpty()) {
            throw new BufferUnderflowException("The buffer is already empty");
        }
        Object element = this.m_buffer[this.m_head];
        if (null != element) {
            this.m_buffer[this.m_head] = null;
            this.m_head++;
            if (this.m_head >= this.m_buffer.length) {
                this.m_head = 0;
            }
        }
        return element;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int increment(int index) {
        int index2 = index + 1;
        if (index2 >= this.m_buffer.length) {
            index2 = 0;
        }
        return index2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int decrement(int index) {
        int index2 = index - 1;
        if (index2 < 0) {
            index2 = this.m_buffer.length - 1;
        }
        return index2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return new Iterator(this) { // from class: org.apache.commons.collections.UnboundedFifoBuffer.1
            private int index;
            private int lastReturnedIndex = -1;
            private final UnboundedFifoBuffer this$0;

            {
                this.this$0 = this;
                this.index = this.this$0.m_head;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.index != this.this$0.m_tail;
            }

            @Override // java.util.Iterator
            public Object next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                this.lastReturnedIndex = this.index;
                this.index = this.this$0.increment(this.index);
                return this.this$0.m_buffer[this.lastReturnedIndex];
            }

            @Override // java.util.Iterator
            public void remove() {
                if (this.lastReturnedIndex == -1) {
                    throw new IllegalStateException();
                }
                if (this.lastReturnedIndex != this.this$0.m_head) {
                    int iIncrement = this.this$0.increment(this.lastReturnedIndex);
                    while (true) {
                        int i = iIncrement;
                        if (i != this.this$0.m_tail) {
                            this.this$0.m_buffer[this.this$0.decrement(i)] = this.this$0.m_buffer[i];
                            iIncrement = this.this$0.increment(i);
                        } else {
                            this.lastReturnedIndex = -1;
                            this.this$0.m_tail = this.this$0.decrement(this.this$0.m_tail);
                            this.this$0.m_buffer[this.this$0.m_tail] = null;
                            this.index = this.this$0.decrement(this.index);
                            return;
                        }
                    }
                } else {
                    this.this$0.remove();
                    this.lastReturnedIndex = -1;
                }
            }
        };
    }
}
