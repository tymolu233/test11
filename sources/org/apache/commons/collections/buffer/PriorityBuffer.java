package org.apache.commons.collections.buffer;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import org.apache.commons.collections.Buffer;
import org.apache.commons.collections.BufferUnderflowException;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/buffer/PriorityBuffer.class */
public class PriorityBuffer extends AbstractCollection implements Buffer, Serializable {
    private static final long serialVersionUID = 6891186490470027896L;
    private static final int DEFAULT_CAPACITY = 13;
    protected Object[] elements;
    protected int size;
    protected boolean ascendingOrder;
    protected Comparator comparator;

    public PriorityBuffer() {
        this(13, true, null);
    }

    public PriorityBuffer(Comparator comparator) {
        this(13, true, comparator);
    }

    public PriorityBuffer(boolean ascendingOrder) {
        this(13, ascendingOrder, null);
    }

    public PriorityBuffer(boolean ascendingOrder, Comparator comparator) {
        this(13, ascendingOrder, comparator);
    }

    public PriorityBuffer(int capacity) {
        this(capacity, true, null);
    }

    public PriorityBuffer(int capacity, Comparator comparator) {
        this(capacity, true, comparator);
    }

    public PriorityBuffer(int capacity, boolean ascendingOrder) {
        this(capacity, ascendingOrder, null);
    }

    public PriorityBuffer(int capacity, boolean ascendingOrder, Comparator comparator) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("invalid capacity");
        }
        this.ascendingOrder = ascendingOrder;
        this.elements = new Object[capacity + 1];
        this.comparator = comparator;
    }

    public boolean isAscendingOrder() {
        return this.ascendingOrder;
    }

    public Comparator comparator() {
        return this.comparator;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        return this.size;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        this.elements = new Object[this.elements.length];
        this.size = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean add(Object element) {
        if (isAtCapacity()) {
            grow();
        }
        if (this.ascendingOrder) {
            percolateUpMinHeap(element);
            return true;
        }
        percolateUpMaxHeap(element);
        return true;
    }

    @Override // org.apache.commons.collections.Buffer
    public Object get() {
        if (isEmpty()) {
            throw new BufferUnderflowException();
        }
        return this.elements[1];
    }

    @Override // org.apache.commons.collections.Buffer
    public Object remove() {
        Object result = get();
        Object[] objArr = this.elements;
        Object[] objArr2 = this.elements;
        int i = this.size;
        this.size = i - 1;
        objArr[1] = objArr2[i];
        this.elements[this.size + 1] = null;
        if (this.size != 0) {
            if (this.ascendingOrder) {
                percolateDownMinHeap(1);
            } else {
                percolateDownMaxHeap(1);
            }
        }
        return result;
    }

    protected boolean isAtCapacity() {
        return this.elements.length == this.size + 1;
    }

    protected void percolateDownMinHeap(int index) {
        int hole;
        Object element = this.elements[index];
        int i = index;
        while (true) {
            hole = i;
            if (hole * 2 > this.size) {
                break;
            }
            int child = hole * 2;
            if (child != this.size && compare(this.elements[child + 1], this.elements[child]) < 0) {
                child++;
            }
            if (compare(this.elements[child], element) >= 0) {
                break;
            }
            this.elements[hole] = this.elements[child];
            i = child;
        }
        this.elements[hole] = element;
    }

    protected void percolateDownMaxHeap(int index) {
        int hole;
        Object element = this.elements[index];
        int i = index;
        while (true) {
            hole = i;
            if (hole * 2 > this.size) {
                break;
            }
            int child = hole * 2;
            if (child != this.size && compare(this.elements[child + 1], this.elements[child]) > 0) {
                child++;
            }
            if (compare(this.elements[child], element) <= 0) {
                break;
            }
            this.elements[hole] = this.elements[child];
            i = child;
        }
        this.elements[hole] = element;
    }

    protected void percolateUpMinHeap(int index) {
        int hole = index;
        Object element = this.elements[hole];
        while (hole > 1 && compare(element, this.elements[hole / 2]) < 0) {
            int next = hole / 2;
            this.elements[hole] = this.elements[next];
            hole = next;
        }
        this.elements[hole] = element;
    }

    protected void percolateUpMinHeap(Object element) {
        Object[] objArr = this.elements;
        int i = this.size + 1;
        this.size = i;
        objArr[i] = element;
        percolateUpMinHeap(this.size);
    }

    protected void percolateUpMaxHeap(int index) {
        int hole = index;
        Object element = this.elements[hole];
        while (hole > 1 && compare(element, this.elements[hole / 2]) > 0) {
            int next = hole / 2;
            this.elements[hole] = this.elements[next];
            hole = next;
        }
        this.elements[hole] = element;
    }

    protected void percolateUpMaxHeap(Object element) {
        Object[] objArr = this.elements;
        int i = this.size + 1;
        this.size = i;
        objArr[i] = element;
        percolateUpMaxHeap(this.size);
    }

    protected int compare(Object a, Object b) {
        if (this.comparator != null) {
            return this.comparator.compare(a, b);
        }
        return ((Comparable) a).compareTo(b);
    }

    protected void grow() {
        Object[] array = new Object[this.elements.length * 2];
        System.arraycopy(this.elements, 0, array, 0, this.elements.length);
        this.elements = array;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return new Iterator(this) { // from class: org.apache.commons.collections.buffer.PriorityBuffer.1
            private int index = 1;
            private int lastReturnedIndex = -1;
            private final PriorityBuffer this$0;

            {
                this.this$0 = this;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.index <= this.this$0.size;
            }

            @Override // java.util.Iterator
            public Object next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                this.lastReturnedIndex = this.index;
                this.index++;
                return this.this$0.elements[this.lastReturnedIndex];
            }

            @Override // java.util.Iterator
            public void remove() {
                if (this.lastReturnedIndex == -1) {
                    throw new IllegalStateException();
                }
                this.this$0.elements[this.lastReturnedIndex] = this.this$0.elements[this.this$0.size];
                this.this$0.elements[this.this$0.size] = null;
                this.this$0.size--;
                if (this.this$0.size != 0 && this.lastReturnedIndex <= this.this$0.size) {
                    int compareToParent = 0;
                    if (this.lastReturnedIndex > 1) {
                        compareToParent = this.this$0.compare(this.this$0.elements[this.lastReturnedIndex], this.this$0.elements[this.lastReturnedIndex / 2]);
                    }
                    if (this.this$0.ascendingOrder) {
                        if (this.lastReturnedIndex > 1 && compareToParent < 0) {
                            this.this$0.percolateUpMinHeap(this.lastReturnedIndex);
                        } else {
                            this.this$0.percolateDownMinHeap(this.lastReturnedIndex);
                        }
                    } else if (this.lastReturnedIndex > 1 && compareToParent > 0) {
                        this.this$0.percolateUpMaxHeap(this.lastReturnedIndex);
                    } else {
                        this.this$0.percolateDownMaxHeap(this.lastReturnedIndex);
                    }
                }
                this.index--;
                this.lastReturnedIndex = -1;
            }
        };
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        StringBuffer sb = new StringBuffer();
        sb.append("[ ");
        for (int i = 1; i < this.size + 1; i++) {
            if (i != 1) {
                sb.append(", ");
            }
            sb.append(this.elements[i]);
        }
        sb.append(" ]");
        return sb.toString();
    }
}
