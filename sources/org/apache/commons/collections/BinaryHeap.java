package org.apache.commons.collections;

import java.util.AbstractCollection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/BinaryHeap.class */
public final class BinaryHeap extends AbstractCollection implements PriorityQueue, Buffer {
    private static final int DEFAULT_CAPACITY = 13;
    int m_size;
    Object[] m_elements;
    boolean m_isMinHeap;
    Comparator m_comparator;

    public BinaryHeap() {
        this(13, true);
    }

    public BinaryHeap(Comparator comparator) {
        this();
        this.m_comparator = comparator;
    }

    public BinaryHeap(int capacity) {
        this(capacity, true);
    }

    public BinaryHeap(int capacity, Comparator comparator) {
        this(capacity);
        this.m_comparator = comparator;
    }

    public BinaryHeap(boolean isMinHeap) {
        this(13, isMinHeap);
    }

    public BinaryHeap(boolean isMinHeap, Comparator comparator) {
        this(isMinHeap);
        this.m_comparator = comparator;
    }

    public BinaryHeap(int capacity, boolean isMinHeap) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("invalid capacity");
        }
        this.m_isMinHeap = isMinHeap;
        this.m_elements = new Object[capacity + 1];
    }

    public BinaryHeap(int capacity, boolean isMinHeap, Comparator comparator) {
        this(capacity, isMinHeap);
        this.m_comparator = comparator;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, org.apache.commons.collections.PriorityQueue
    public void clear() {
        this.m_elements = new Object[this.m_elements.length];
        this.m_size = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, org.apache.commons.collections.PriorityQueue
    public boolean isEmpty() {
        return this.m_size == 0;
    }

    public boolean isFull() {
        return this.m_elements.length == this.m_size + 1;
    }

    @Override // org.apache.commons.collections.PriorityQueue
    public void insert(Object element) {
        if (isFull()) {
            grow();
        }
        if (this.m_isMinHeap) {
            percolateUpMinHeap(element);
        } else {
            percolateUpMaxHeap(element);
        }
    }

    @Override // org.apache.commons.collections.PriorityQueue
    public Object peek() throws NoSuchElementException {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return this.m_elements[1];
    }

    @Override // org.apache.commons.collections.PriorityQueue
    public Object pop() throws NoSuchElementException {
        Object result = peek();
        Object[] objArr = this.m_elements;
        Object[] objArr2 = this.m_elements;
        int i = this.m_size;
        this.m_size = i - 1;
        objArr[1] = objArr2[i];
        this.m_elements[this.m_size + 1] = null;
        if (this.m_size != 0) {
            if (this.m_isMinHeap) {
                percolateDownMinHeap(1);
            } else {
                percolateDownMaxHeap(1);
            }
        }
        return result;
    }

    protected void percolateDownMinHeap(int index) {
        int hole;
        Object element = this.m_elements[index];
        int i = index;
        while (true) {
            hole = i;
            if (hole * 2 > this.m_size) {
                break;
            }
            int child = hole * 2;
            if (child != this.m_size && compare(this.m_elements[child + 1], this.m_elements[child]) < 0) {
                child++;
            }
            if (compare(this.m_elements[child], element) >= 0) {
                break;
            }
            this.m_elements[hole] = this.m_elements[child];
            i = child;
        }
        this.m_elements[hole] = element;
    }

    protected void percolateDownMaxHeap(int index) {
        int hole;
        Object element = this.m_elements[index];
        int i = index;
        while (true) {
            hole = i;
            if (hole * 2 > this.m_size) {
                break;
            }
            int child = hole * 2;
            if (child != this.m_size && compare(this.m_elements[child + 1], this.m_elements[child]) > 0) {
                child++;
            }
            if (compare(this.m_elements[child], element) <= 0) {
                break;
            }
            this.m_elements[hole] = this.m_elements[child];
            i = child;
        }
        this.m_elements[hole] = element;
    }

    protected void percolateUpMinHeap(int index) {
        int hole = index;
        Object element = this.m_elements[hole];
        while (hole > 1 && compare(element, this.m_elements[hole / 2]) < 0) {
            int next = hole / 2;
            this.m_elements[hole] = this.m_elements[next];
            hole = next;
        }
        this.m_elements[hole] = element;
    }

    protected void percolateUpMinHeap(Object element) {
        Object[] objArr = this.m_elements;
        int i = this.m_size + 1;
        this.m_size = i;
        objArr[i] = element;
        percolateUpMinHeap(this.m_size);
    }

    protected void percolateUpMaxHeap(int index) {
        int hole = index;
        Object element = this.m_elements[hole];
        while (hole > 1 && compare(element, this.m_elements[hole / 2]) > 0) {
            int next = hole / 2;
            this.m_elements[hole] = this.m_elements[next];
            hole = next;
        }
        this.m_elements[hole] = element;
    }

    protected void percolateUpMaxHeap(Object element) {
        Object[] objArr = this.m_elements;
        int i = this.m_size + 1;
        this.m_size = i;
        objArr[i] = element;
        percolateUpMaxHeap(this.m_size);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int compare(Object a, Object b) {
        if (this.m_comparator != null) {
            return this.m_comparator.compare(a, b);
        }
        return ((Comparable) a).compareTo(b);
    }

    protected void grow() {
        Object[] elements = new Object[this.m_elements.length * 2];
        System.arraycopy(this.m_elements, 0, elements, 0, this.m_elements.length);
        this.m_elements = elements;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        StringBuffer sb = new StringBuffer();
        sb.append("[ ");
        for (int i = 1; i < this.m_size + 1; i++) {
            if (i != 1) {
                sb.append(", ");
            }
            sb.append(this.m_elements[i]);
        }
        sb.append(" ]");
        return sb.toString();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return new Iterator(this) { // from class: org.apache.commons.collections.BinaryHeap.1
            private int index = 1;
            private int lastReturnedIndex = -1;
            private final BinaryHeap this$0;

            {
                this.this$0 = this;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.index <= this.this$0.m_size;
            }

            @Override // java.util.Iterator
            public Object next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                this.lastReturnedIndex = this.index;
                this.index++;
                return this.this$0.m_elements[this.lastReturnedIndex];
            }

            @Override // java.util.Iterator
            public void remove() {
                if (this.lastReturnedIndex == -1) {
                    throw new IllegalStateException();
                }
                this.this$0.m_elements[this.lastReturnedIndex] = this.this$0.m_elements[this.this$0.m_size];
                this.this$0.m_elements[this.this$0.m_size] = null;
                this.this$0.m_size--;
                if (this.this$0.m_size != 0 && this.lastReturnedIndex <= this.this$0.m_size) {
                    int compareToParent = 0;
                    if (this.lastReturnedIndex > 1) {
                        compareToParent = this.this$0.compare(this.this$0.m_elements[this.lastReturnedIndex], this.this$0.m_elements[this.lastReturnedIndex / 2]);
                    }
                    if (this.this$0.m_isMinHeap) {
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

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean add(Object object) {
        insert(object);
        return true;
    }

    @Override // org.apache.commons.collections.Buffer
    public Object get() {
        try {
            return peek();
        } catch (NoSuchElementException e) {
            throw new BufferUnderflowException();
        }
    }

    @Override // org.apache.commons.collections.Buffer
    public Object remove() {
        try {
            return pop();
        } catch (NoSuchElementException e) {
            throw new BufferUnderflowException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        return this.m_size;
    }
}
