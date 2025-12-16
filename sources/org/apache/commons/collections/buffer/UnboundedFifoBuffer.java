package org.apache.commons.collections.buffer;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import org.apache.commons.collections.Buffer;
import org.apache.commons.collections.BufferUnderflowException;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/buffer/UnboundedFifoBuffer.class */
public class UnboundedFifoBuffer extends AbstractCollection implements Buffer, Serializable {
    private static final long serialVersionUID = -3482960336579541419L;
    protected transient Object[] buffer;
    protected transient int head;
    protected transient int tail;

    public UnboundedFifoBuffer() {
        this(32);
    }

    public UnboundedFifoBuffer(int initialSize) {
        if (initialSize <= 0) {
            throw new IllegalArgumentException("The size must be greater than 0");
        }
        this.buffer = new Object[initialSize + 1];
        this.head = 0;
        this.tail = 0;
    }

    private void writeObject(ObjectOutputStream out) throws IOException {
        out.defaultWriteObject();
        out.writeInt(size());
        Iterator it = iterator();
        while (it.hasNext()) {
            out.writeObject(it.next());
        }
    }

    private void readObject(ObjectInputStream in) throws ClassNotFoundException, IOException {
        in.defaultReadObject();
        int size = in.readInt();
        this.buffer = new Object[size + 1];
        for (int i = 0; i < size; i++) {
            this.buffer[i] = in.readObject();
        }
        this.head = 0;
        this.tail = size;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        int size;
        if (this.tail < this.head) {
            size = (this.buffer.length - this.head) + this.tail;
        } else {
            size = this.tail - this.head;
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
        if (size() + 1 >= this.buffer.length) {
            Object[] tmp = new Object[((this.buffer.length - 1) * 2) + 1];
            int j = 0;
            int iIncrement = this.head;
            while (true) {
                int i = iIncrement;
                if (i == this.tail) {
                    break;
                }
                tmp[j] = this.buffer[i];
                this.buffer[i] = null;
                j++;
                iIncrement = increment(i);
            }
            this.buffer = tmp;
            this.head = 0;
            this.tail = j;
        }
        this.buffer[this.tail] = obj;
        this.tail = increment(this.tail);
        return true;
    }

    @Override // org.apache.commons.collections.Buffer
    public Object get() {
        if (isEmpty()) {
            throw new BufferUnderflowException("The buffer is already empty");
        }
        return this.buffer[this.head];
    }

    @Override // org.apache.commons.collections.Buffer
    public Object remove() {
        if (isEmpty()) {
            throw new BufferUnderflowException("The buffer is already empty");
        }
        Object element = this.buffer[this.head];
        if (element != null) {
            this.buffer[this.head] = null;
            this.head = increment(this.head);
        }
        return element;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int increment(int index) {
        int index2 = index + 1;
        if (index2 >= this.buffer.length) {
            index2 = 0;
        }
        return index2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int decrement(int index) {
        int index2 = index - 1;
        if (index2 < 0) {
            index2 = this.buffer.length - 1;
        }
        return index2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return new Iterator(this) { // from class: org.apache.commons.collections.buffer.UnboundedFifoBuffer.1
            private int index;
            private int lastReturnedIndex = -1;
            private final UnboundedFifoBuffer this$0;

            {
                this.this$0 = this;
                this.index = this.this$0.head;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.index != this.this$0.tail;
            }

            @Override // java.util.Iterator
            public Object next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                this.lastReturnedIndex = this.index;
                this.index = this.this$0.increment(this.index);
                return this.this$0.buffer[this.lastReturnedIndex];
            }

            @Override // java.util.Iterator
            public void remove() {
                if (this.lastReturnedIndex == -1) {
                    throw new IllegalStateException();
                }
                if (this.lastReturnedIndex != this.this$0.head) {
                    int iIncrement = this.this$0.increment(this.lastReturnedIndex);
                    while (true) {
                        int i = iIncrement;
                        if (i != this.this$0.tail) {
                            this.this$0.buffer[this.this$0.decrement(i)] = this.this$0.buffer[i];
                            iIncrement = this.this$0.increment(i);
                        } else {
                            this.lastReturnedIndex = -1;
                            this.this$0.tail = this.this$0.decrement(this.this$0.tail);
                            this.this$0.buffer[this.this$0.tail] = null;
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
