package org.apache.commons.collections.list;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import org.apache.commons.collections.OrderedIterator;
import org.apache.pdfbox.contentstream.operator.OperatorName;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/list/AbstractLinkedList.class */
public abstract class AbstractLinkedList implements List {
    protected transient Node header;
    protected transient int size;
    protected transient int modCount;

    protected AbstractLinkedList() {
    }

    protected AbstractLinkedList(Collection coll) {
        init();
        addAll(coll);
    }

    protected void init() {
        this.header = createHeaderNode();
    }

    @Override // java.util.List, java.util.Collection
    public int size() {
        return this.size;
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.List
    public Object get(int index) throws IndexOutOfBoundsException {
        Node node = getNode(index, false);
        return node.getValue();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public ListIterator listIterator() {
        return new LinkedListIterator(this, 0);
    }

    @Override // java.util.List
    public ListIterator listIterator(int fromIndex) {
        return new LinkedListIterator(this, fromIndex);
    }

    @Override // java.util.List
    public int indexOf(Object value) {
        int i = 0;
        Node node = this.header.next;
        while (true) {
            Node node2 = node;
            if (node2 != this.header) {
                if (isEqualValue(node2.getValue(), value)) {
                    return i;
                }
                i++;
                node = node2.next;
            } else {
                return -1;
            }
        }
    }

    @Override // java.util.List
    public int lastIndexOf(Object value) {
        int i = this.size - 1;
        Node node = this.header.previous;
        while (true) {
            Node node2 = node;
            if (node2 != this.header) {
                if (isEqualValue(node2.getValue(), value)) {
                    return i;
                }
                i--;
                node = node2.previous;
            } else {
                return -1;
            }
        }
    }

    @Override // java.util.List, java.util.Collection
    public boolean contains(Object value) {
        return indexOf(value) != -1;
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(Collection coll) {
        Iterator it = coll.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return toArray(new Object[this.size]);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray(Object[] array) {
        if (array.length < this.size) {
            Class componentType = array.getClass().getComponentType();
            array = (Object[]) Array.newInstance((Class<?>) componentType, this.size);
        }
        int i = 0;
        Node node = this.header.next;
        while (node != this.header) {
            array[i] = node.getValue();
            node = node.next;
            i++;
        }
        if (array.length > this.size) {
            array[this.size] = null;
        }
        return array;
    }

    @Override // java.util.List
    public List subList(int fromIndexInclusive, int toIndexExclusive) {
        return new LinkedSubList(this, fromIndexInclusive, toIndexExclusive);
    }

    @Override // java.util.List, java.util.Collection
    public boolean add(Object value) {
        addLast(value);
        return true;
    }

    @Override // java.util.List
    public void add(int index, Object value) throws IndexOutOfBoundsException {
        Node node = getNode(index, true);
        addNodeBefore(node, value);
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection coll) {
        return addAll(this.size, coll);
    }

    @Override // java.util.List
    public boolean addAll(int index, Collection coll) throws IndexOutOfBoundsException {
        Node node = getNode(index, true);
        for (Object value : coll) {
            addNodeBefore(node, value);
        }
        return true;
    }

    @Override // java.util.List
    public Object remove(int index) throws IndexOutOfBoundsException {
        Node node = getNode(index, false);
        Object oldValue = node.getValue();
        removeNode(node);
        return oldValue;
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object value) {
        Node node = this.header.next;
        while (true) {
            Node node2 = node;
            if (node2 != this.header) {
                if (!isEqualValue(node2.getValue(), value)) {
                    node = node2.next;
                } else {
                    removeNode(node2);
                    return true;
                }
            } else {
                return false;
            }
        }
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection coll) {
        boolean modified = false;
        Iterator it = iterator();
        while (it.hasNext()) {
            if (coll.contains(it.next())) {
                it.remove();
                modified = true;
            }
        }
        return modified;
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(Collection coll) {
        boolean modified = false;
        Iterator it = iterator();
        while (it.hasNext()) {
            if (!coll.contains(it.next())) {
                it.remove();
                modified = true;
            }
        }
        return modified;
    }

    @Override // java.util.List
    public Object set(int index, Object value) throws IndexOutOfBoundsException {
        Node node = getNode(index, false);
        Object oldValue = node.getValue();
        updateNode(node, value);
        return oldValue;
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        removeAllNodes();
    }

    public Object getFirst() {
        Node node = this.header.next;
        if (node == this.header) {
            throw new NoSuchElementException();
        }
        return node.getValue();
    }

    public Object getLast() {
        Node node = this.header.previous;
        if (node == this.header) {
            throw new NoSuchElementException();
        }
        return node.getValue();
    }

    public boolean addFirst(Object o) {
        addNodeAfter(this.header, o);
        return true;
    }

    public boolean addLast(Object o) {
        addNodeBefore(this.header, o);
        return true;
    }

    public Object removeFirst() {
        Node node = this.header.next;
        if (node == this.header) {
            throw new NoSuchElementException();
        }
        Object oldValue = node.getValue();
        removeNode(node);
        return oldValue;
    }

    public Object removeLast() {
        Node node = this.header.previous;
        if (node == this.header) {
            throw new NoSuchElementException();
        }
        Object oldValue = node.getValue();
        removeNode(node);
        return oldValue;
    }

    @Override // java.util.List, java.util.Collection
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        List other = (List) obj;
        if (other.size() != size()) {
            return false;
        }
        ListIterator it1 = listIterator();
        ListIterator it2 = other.listIterator();
        while (it1.hasNext() && it2.hasNext()) {
            Object o1 = it1.next();
            Object o2 = it2.next();
            if (o1 == null) {
                if (o2 != null) {
                    return false;
                }
            } else if (!o1.equals(o2)) {
                return false;
            }
        }
        return (it1.hasNext() || it2.hasNext()) ? false : true;
    }

    @Override // java.util.List, java.util.Collection
    public int hashCode() {
        int hashCode = 1;
        Iterator it = iterator();
        while (it.hasNext()) {
            Object obj = it.next();
            hashCode = (31 * hashCode) + (obj == null ? 0 : obj.hashCode());
        }
        return hashCode;
    }

    public String toString() {
        if (size() == 0) {
            return "[]";
        }
        StringBuffer buf = new StringBuffer(16 * size());
        buf.append("[");
        Iterator it = iterator();
        boolean hasNext = it.hasNext();
        while (hasNext) {
            Object value = it.next();
            buf.append(value == this ? "(this Collection)" : value);
            hasNext = it.hasNext();
            if (hasNext) {
                buf.append(", ");
            }
        }
        buf.append("]");
        return buf.toString();
    }

    protected boolean isEqualValue(Object value1, Object value2) {
        return value1 == value2 || (value1 != null && value1.equals(value2));
    }

    protected void updateNode(Node node, Object value) {
        node.setValue(value);
    }

    protected Node createHeaderNode() {
        return new Node();
    }

    protected Node createNode(Object value) {
        return new Node(value);
    }

    protected void addNodeBefore(Node node, Object value) {
        Node newNode = createNode(value);
        addNode(newNode, node);
    }

    protected void addNodeAfter(Node node, Object value) {
        Node newNode = createNode(value);
        addNode(newNode, node.next);
    }

    protected void addNode(Node nodeToInsert, Node insertBeforeNode) {
        nodeToInsert.next = insertBeforeNode;
        nodeToInsert.previous = insertBeforeNode.previous;
        insertBeforeNode.previous.next = nodeToInsert;
        insertBeforeNode.previous = nodeToInsert;
        this.size++;
        this.modCount++;
    }

    protected void removeNode(Node node) {
        node.previous.next = node.next;
        node.next.previous = node.previous;
        this.size--;
        this.modCount++;
    }

    protected void removeAllNodes() {
        this.header.next = this.header;
        this.header.previous = this.header;
        this.size = 0;
        this.modCount++;
    }

    protected Node getNode(int index, boolean endMarkerAllowed) throws IndexOutOfBoundsException {
        Node node;
        if (index < 0) {
            throw new IndexOutOfBoundsException(new StringBuffer().append("Couldn't get the node: index (").append(index).append(") less than zero.").toString());
        }
        if (!endMarkerAllowed && index == this.size) {
            throw new IndexOutOfBoundsException(new StringBuffer().append("Couldn't get the node: index (").append(index).append(") is the size of the list.").toString());
        }
        if (index > this.size) {
            throw new IndexOutOfBoundsException(new StringBuffer().append("Couldn't get the node: index (").append(index).append(") greater than the size of the ").append("list (").append(this.size).append(").").toString());
        }
        if (index < this.size / 2) {
            node = this.header.next;
            for (int currentIndex = 0; currentIndex < index; currentIndex++) {
                node = node.next;
            }
        } else {
            node = this.header;
            for (int currentIndex2 = this.size; currentIndex2 > index; currentIndex2--) {
                node = node.previous;
            }
        }
        return node;
    }

    protected Iterator createSubListIterator(LinkedSubList subList) {
        return createSubListListIterator(subList, 0);
    }

    protected ListIterator createSubListListIterator(LinkedSubList subList, int fromIndex) {
        return new LinkedSubListIterator(subList, fromIndex);
    }

    protected void doWriteObject(ObjectOutputStream outputStream) throws IOException {
        outputStream.writeInt(size());
        Iterator itr = iterator();
        while (itr.hasNext()) {
            outputStream.writeObject(itr.next());
        }
    }

    protected void doReadObject(ObjectInputStream inputStream) throws IOException, ClassNotFoundException {
        init();
        int size = inputStream.readInt();
        for (int i = 0; i < size; i++) {
            add(inputStream.readObject());
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/list/AbstractLinkedList$Node.class */
    protected static class Node {
        protected Node previous;
        protected Node next;
        protected Object value;

        protected Node() {
            this.previous = this;
            this.next = this;
        }

        protected Node(Object value) {
            this.value = value;
        }

        protected Node(Node previous, Node next, Object value) {
            this.previous = previous;
            this.next = next;
            this.value = value;
        }

        protected Object getValue() {
            return this.value;
        }

        protected void setValue(Object value) {
            this.value = value;
        }

        protected Node getPreviousNode() {
            return this.previous;
        }

        protected void setPreviousNode(Node previous) {
            this.previous = previous;
        }

        protected Node getNextNode() {
            return this.next;
        }

        protected void setNextNode(Node next) {
            this.next = next;
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/list/AbstractLinkedList$LinkedListIterator.class */
    protected static class LinkedListIterator implements ListIterator, OrderedIterator {
        protected final AbstractLinkedList parent;
        protected Node next;
        protected int nextIndex;
        protected Node current;
        protected int expectedModCount;

        protected LinkedListIterator(AbstractLinkedList parent, int fromIndex) throws IndexOutOfBoundsException {
            this.parent = parent;
            this.expectedModCount = parent.modCount;
            this.next = parent.getNode(fromIndex, true);
            this.nextIndex = fromIndex;
        }

        protected void checkModCount() {
            if (this.parent.modCount != this.expectedModCount) {
                throw new ConcurrentModificationException();
            }
        }

        protected Node getLastNodeReturned() throws IllegalStateException {
            if (this.current == null) {
                throw new IllegalStateException();
            }
            return this.current;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.next != this.parent.header;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public Object next() {
            checkModCount();
            if (!hasNext()) {
                throw new NoSuchElementException(new StringBuffer().append("No element at index ").append(this.nextIndex).append(".").toString());
            }
            Object value = this.next.getValue();
            this.current = this.next;
            this.next = this.next.next;
            this.nextIndex++;
            return value;
        }

        @Override // java.util.ListIterator, org.apache.commons.collections.OrderedIterator
        public boolean hasPrevious() {
            return this.next.previous != this.parent.header;
        }

        @Override // java.util.ListIterator, org.apache.commons.collections.OrderedIterator
        public Object previous() {
            checkModCount();
            if (!hasPrevious()) {
                throw new NoSuchElementException("Already at start of list.");
            }
            this.next = this.next.previous;
            Object value = this.next.getValue();
            this.current = this.next;
            this.nextIndex--;
            return value;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.nextIndex;
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return nextIndex() - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            checkModCount();
            if (this.current == this.next) {
                this.next = this.next.next;
                this.parent.removeNode(getLastNodeReturned());
            } else {
                this.parent.removeNode(getLastNodeReturned());
                this.nextIndex--;
            }
            this.current = null;
            this.expectedModCount++;
        }

        @Override // java.util.ListIterator
        public void set(Object obj) {
            checkModCount();
            getLastNodeReturned().setValue(obj);
        }

        @Override // java.util.ListIterator
        public void add(Object obj) {
            checkModCount();
            this.parent.addNodeBefore(this.next, obj);
            this.current = null;
            this.nextIndex++;
            this.expectedModCount++;
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/list/AbstractLinkedList$LinkedSubListIterator.class */
    protected static class LinkedSubListIterator extends LinkedListIterator {
        protected final LinkedSubList sub;

        protected LinkedSubListIterator(LinkedSubList sub, int startIndex) {
            super(sub.parent, startIndex + sub.offset);
            this.sub = sub;
        }

        @Override // org.apache.commons.collections.list.AbstractLinkedList.LinkedListIterator, java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return nextIndex() < this.sub.size;
        }

        @Override // org.apache.commons.collections.list.AbstractLinkedList.LinkedListIterator, java.util.ListIterator, org.apache.commons.collections.OrderedIterator
        public boolean hasPrevious() {
            return previousIndex() >= 0;
        }

        @Override // org.apache.commons.collections.list.AbstractLinkedList.LinkedListIterator, java.util.ListIterator
        public int nextIndex() {
            return super.nextIndex() - this.sub.offset;
        }

        @Override // org.apache.commons.collections.list.AbstractLinkedList.LinkedListIterator, java.util.ListIterator
        public void add(Object obj) {
            super.add(obj);
            this.sub.expectedModCount = this.parent.modCount;
            this.sub.size++;
        }

        @Override // org.apache.commons.collections.list.AbstractLinkedList.LinkedListIterator, java.util.ListIterator, java.util.Iterator
        public void remove() {
            super.remove();
            this.sub.expectedModCount = this.parent.modCount;
            this.sub.size--;
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/list/AbstractLinkedList$LinkedSubList.class */
    protected static class LinkedSubList extends AbstractList {
        AbstractLinkedList parent;
        int offset;
        int size;
        int expectedModCount;

        protected LinkedSubList(AbstractLinkedList parent, int fromIndex, int toIndex) {
            if (fromIndex < 0) {
                throw new IndexOutOfBoundsException(new StringBuffer().append("fromIndex = ").append(fromIndex).toString());
            }
            if (toIndex > parent.size()) {
                throw new IndexOutOfBoundsException(new StringBuffer().append("toIndex = ").append(toIndex).toString());
            }
            if (fromIndex > toIndex) {
                throw new IllegalArgumentException(new StringBuffer().append("fromIndex(").append(fromIndex).append(") > toIndex(").append(toIndex).append(")").toString());
            }
            this.parent = parent;
            this.offset = fromIndex;
            this.size = toIndex - fromIndex;
            this.expectedModCount = parent.modCount;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            checkModCount();
            return this.size;
        }

        @Override // java.util.AbstractList, java.util.List
        public Object get(int index) {
            rangeCheck(index, this.size);
            checkModCount();
            return this.parent.get(index + this.offset);
        }

        @Override // java.util.AbstractList, java.util.List
        public void add(int index, Object obj) throws IndexOutOfBoundsException {
            rangeCheck(index, this.size + 1);
            checkModCount();
            this.parent.add(index + this.offset, obj);
            this.expectedModCount = this.parent.modCount;
            this.size++;
            this.modCount++;
        }

        @Override // java.util.AbstractList, java.util.List
        public Object remove(int index) throws IndexOutOfBoundsException {
            rangeCheck(index, this.size);
            checkModCount();
            Object result = this.parent.remove(index + this.offset);
            this.expectedModCount = this.parent.modCount;
            this.size--;
            this.modCount++;
            return result;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean addAll(Collection coll) {
            return addAll(this.size, coll);
        }

        @Override // java.util.AbstractList, java.util.List
        public boolean addAll(int index, Collection coll) throws IndexOutOfBoundsException {
            rangeCheck(index, this.size + 1);
            int cSize = coll.size();
            if (cSize == 0) {
                return false;
            }
            checkModCount();
            this.parent.addAll(this.offset + index, coll);
            this.expectedModCount = this.parent.modCount;
            this.size += cSize;
            this.modCount++;
            return true;
        }

        @Override // java.util.AbstractList, java.util.List
        public Object set(int index, Object obj) {
            rangeCheck(index, this.size);
            checkModCount();
            return this.parent.set(index + this.offset, obj);
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public void clear() {
            checkModCount();
            Iterator it = iterator();
            while (it.hasNext()) {
                it.next();
                it.remove();
            }
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public Iterator iterator() {
            checkModCount();
            return this.parent.createSubListIterator(this);
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator listIterator(int index) {
            rangeCheck(index, this.size + 1);
            checkModCount();
            return this.parent.createSubListListIterator(this, index);
        }

        @Override // java.util.AbstractList, java.util.List
        public List subList(int fromIndexInclusive, int toIndexExclusive) {
            return new LinkedSubList(this.parent, fromIndexInclusive + this.offset, toIndexExclusive + this.offset);
        }

        protected void rangeCheck(int index, int beyond) {
            if (index < 0 || index >= beyond) {
                throw new IndexOutOfBoundsException(new StringBuffer().append("Index '").append(index).append("' out of bounds for size '").append(this.size).append(OperatorName.SHOW_TEXT_LINE).toString());
            }
        }

        protected void checkModCount() {
            if (this.parent.modCount != this.expectedModCount) {
                throw new ConcurrentModificationException();
            }
        }
    }
}
