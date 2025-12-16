package org.apache.commons.collections.buffer;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import org.apache.commons.collections.BoundedCollection;
import org.apache.commons.collections.Buffer;
import org.apache.commons.collections.BufferOverflowException;
import org.apache.commons.collections.BufferUnderflowException;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/buffer/BoundedFifoBuffer.class */
public class BoundedFifoBuffer extends AbstractCollection implements Buffer, BoundedCollection, Serializable {
    private static final long serialVersionUID = 5603722811189451017L;
    private transient Object[] elements;
    private transient int start;
    private transient int end;
    private transient boolean full;
    private final int maxElements;

    public BoundedFifoBuffer() {
        this(32);
    }

    public BoundedFifoBuffer(int size) {
        this.start = 0;
        this.end = 0;
        this.full = false;
        if (size <= 0) {
            throw new IllegalArgumentException("The size must be greater than 0");
        }
        this.elements = new Object[size];
        this.maxElements = this.elements.length;
    }

    public BoundedFifoBuffer(Collection coll) {
        this(coll.size());
        addAll(coll);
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
        this.elements = new Object[this.maxElements];
        int size = in.readInt();
        for (int i = 0; i < size; i++) {
            this.elements[i] = in.readObject();
        }
        this.start = 0;
        this.full = size == this.maxElements;
        if (this.full) {
            this.end = 0;
        } else {
            this.end = size;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        int size;
        if (this.end < this.start) {
            size = (this.maxElements - this.start) + this.end;
        } else if (this.end == this.start) {
            size = this.full ? this.maxElements : 0;
        } else {
            size = this.end - this.start;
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
        this.full = false;
        this.start = 0;
        this.end = 0;
        Arrays.fill(this.elements, (Object) null);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean add(Object element) {
        if (null == element) {
            throw new NullPointerException("Attempted to add null object to buffer");
        }
        if (this.full) {
            throw new BufferOverflowException(new StringBuffer().append("The buffer cannot hold more than ").append(this.maxElements).append(" objects.").toString());
        }
        Object[] objArr = this.elements;
        int i = this.end;
        this.end = i + 1;
        objArr[i] = element;
        if (this.end >= this.maxElements) {
            this.end = 0;
        }
        if (this.end == this.start) {
            this.full = true;
            return true;
        }
        return true;
    }

    @Override // org.apache.commons.collections.Buffer
    public Object get() {
        if (isEmpty()) {
            throw new BufferUnderflowException("The buffer is already empty");
        }
        return this.elements[this.start];
    }

    @Override // org.apache.commons.collections.Buffer
    public Object remove() {
        if (isEmpty()) {
            throw new BufferUnderflowException("The buffer is already empty");
        }
        Object element = this.elements[this.start];
        if (null != element) {
            Object[] objArr = this.elements;
            int i = this.start;
            this.start = i + 1;
            objArr[i] = null;
            if (this.start >= this.maxElements) {
                this.start = 0;
            }
            this.full = false;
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
        return new Iterator(this) { // from class: org.apache.commons.collections.buffer.BoundedFifoBuffer.1
            private int index;
            private int lastReturnedIndex = -1;
            private boolean isFirst;
            private final BoundedFifoBuffer this$0;

            {
                this.this$0 = this;
                this.index = this.this$0.start;
                this.isFirst = this.this$0.full;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.isFirst || this.index != this.this$0.end;
            }

            @Override // java.util.Iterator
            public Object next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                this.isFirst = false;
                this.lastReturnedIndex = this.index;
                this.index = this.this$0.increment(this.index);
                return this.this$0.elements[this.lastReturnedIndex];
            }

            @Override // java.util.Iterator
            public void remove() {
                if (this.lastReturnedIndex != -1) {
                    if (this.lastReturnedIndex == this.this$0.start) {
                        this.this$0.remove();
                        this.lastReturnedIndex = -1;
                        return;
                    }
                    int pos = this.lastReturnedIndex + 1;
                    if (this.this$0.start >= this.lastReturnedIndex || pos >= this.this$0.end) {
                        while (pos != this.this$0.end) {
                            if (pos >= this.this$0.maxElements) {
                                this.this$0.elements[pos - 1] = this.this$0.elements[0];
                                pos = 0;
                            } else {
                                this.this$0.elements[this.this$0.decrement(pos)] = this.this$0.elements[pos];
                                pos = this.this$0.increment(pos);
                            }
                        }
                    } else {
                        System.arraycopy(this.this$0.elements, pos, this.this$0.elements, this.lastReturnedIndex, this.this$0.end - pos);
                    }
                    this.lastReturnedIndex = -1;
                    this.this$0.end = this.this$0.decrement(this.this$0.end);
                    this.this$0.elements[this.this$0.end] = null;
                    this.this$0.full = false;
                    this.index = this.this$0.decrement(this.index);
                    return;
                }
                throw new IllegalStateException();
            }
        };
    }
}
