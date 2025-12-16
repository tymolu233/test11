package org.apache.commons.collections;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import org.apache.commons.collections.CursorableLinkedList;

/* compiled from: CursorableLinkedList.java */
/* renamed from: org.apache.commons.collections.CursorableSubList, reason: use source file name */
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/CursorableSubList.class */
class CursorableLinkedList2 extends CursorableLinkedList implements List {
    protected CursorableLinkedList _list;
    protected CursorableLinkedList.Listable _pre;
    protected CursorableLinkedList.Listable _post;

    CursorableLinkedList2(CursorableLinkedList list, int from, int to) {
        this._list = null;
        this._pre = null;
        this._post = null;
        if (0 > from || list.size() < to) {
            throw new IndexOutOfBoundsException();
        }
        if (from > to) {
            throw new IllegalArgumentException();
        }
        this._list = list;
        if (from < list.size()) {
            this._head.setNext(this._list.getListableAt(from));
            this._pre = null == this._head.next() ? null : this._head.next().prev();
        } else {
            this._pre = this._list.getListableAt(from - 1);
        }
        if (from == to) {
            this._head.setNext(null);
            this._head.setPrev(null);
            if (to < list.size()) {
                this._post = this._list.getListableAt(to);
            } else {
                this._post = null;
            }
        } else {
            this._head.setPrev(this._list.getListableAt(to - 1));
            this._post = this._head.prev().next();
        }
        this._size = to - from;
        this._modCount = this._list._modCount;
    }

    @Override // org.apache.commons.collections.CursorableLinkedList, java.util.List, java.util.Collection
    public void clear() throws ConcurrentModificationException {
        checkForComod();
        Iterator it = iterator();
        while (it.hasNext()) {
            it.next();
            it.remove();
        }
    }

    @Override // org.apache.commons.collections.CursorableLinkedList, java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator iterator() throws ConcurrentModificationException {
        checkForComod();
        return super.iterator();
    }

    @Override // org.apache.commons.collections.CursorableLinkedList, java.util.List, java.util.Collection
    public int size() throws ConcurrentModificationException {
        checkForComod();
        return super.size();
    }

    @Override // org.apache.commons.collections.CursorableLinkedList, java.util.List, java.util.Collection
    public boolean isEmpty() throws ConcurrentModificationException {
        checkForComod();
        return super.isEmpty();
    }

    @Override // org.apache.commons.collections.CursorableLinkedList, java.util.List, java.util.Collection
    public Object[] toArray() throws ConcurrentModificationException {
        checkForComod();
        return super.toArray();
    }

    @Override // org.apache.commons.collections.CursorableLinkedList, java.util.List, java.util.Collection
    public Object[] toArray(Object[] a) throws ConcurrentModificationException {
        checkForComod();
        return super.toArray(a);
    }

    @Override // org.apache.commons.collections.CursorableLinkedList, java.util.List, java.util.Collection
    public boolean contains(Object o) throws ConcurrentModificationException {
        checkForComod();
        return super.contains(o);
    }

    @Override // org.apache.commons.collections.CursorableLinkedList, java.util.List, java.util.Collection
    public boolean remove(Object o) throws ConcurrentModificationException {
        checkForComod();
        return super.remove(o);
    }

    @Override // org.apache.commons.collections.CursorableLinkedList
    public Object removeFirst() throws ConcurrentModificationException {
        checkForComod();
        return super.removeFirst();
    }

    @Override // org.apache.commons.collections.CursorableLinkedList
    public Object removeLast() throws ConcurrentModificationException {
        checkForComod();
        return super.removeLast();
    }

    @Override // org.apache.commons.collections.CursorableLinkedList, java.util.List, java.util.Collection
    public boolean addAll(Collection c) throws ConcurrentModificationException {
        checkForComod();
        return super.addAll(c);
    }

    @Override // org.apache.commons.collections.CursorableLinkedList, java.util.List, java.util.Collection
    public boolean add(Object o) throws ConcurrentModificationException {
        checkForComod();
        return super.add(o);
    }

    @Override // org.apache.commons.collections.CursorableLinkedList
    public boolean addFirst(Object o) throws ConcurrentModificationException {
        checkForComod();
        return super.addFirst(o);
    }

    @Override // org.apache.commons.collections.CursorableLinkedList
    public boolean addLast(Object o) throws ConcurrentModificationException {
        checkForComod();
        return super.addLast(o);
    }

    @Override // org.apache.commons.collections.CursorableLinkedList, java.util.List, java.util.Collection
    public boolean removeAll(Collection c) throws ConcurrentModificationException {
        checkForComod();
        return super.removeAll(c);
    }

    @Override // org.apache.commons.collections.CursorableLinkedList, java.util.List, java.util.Collection
    public boolean containsAll(Collection c) throws ConcurrentModificationException {
        checkForComod();
        return super.containsAll(c);
    }

    @Override // org.apache.commons.collections.CursorableLinkedList, java.util.List
    public boolean addAll(int index, Collection c) throws ConcurrentModificationException {
        checkForComod();
        return super.addAll(index, c);
    }

    @Override // org.apache.commons.collections.CursorableLinkedList, java.util.List, java.util.Collection
    public int hashCode() throws ConcurrentModificationException {
        checkForComod();
        return super.hashCode();
    }

    @Override // org.apache.commons.collections.CursorableLinkedList, java.util.List, java.util.Collection
    public boolean retainAll(Collection c) throws ConcurrentModificationException {
        checkForComod();
        return super.retainAll(c);
    }

    @Override // org.apache.commons.collections.CursorableLinkedList, java.util.List
    public Object set(int index, Object element) throws ConcurrentModificationException {
        checkForComod();
        return super.set(index, element);
    }

    @Override // org.apache.commons.collections.CursorableLinkedList, java.util.List, java.util.Collection
    public boolean equals(Object o) throws ConcurrentModificationException {
        checkForComod();
        return super.equals(o);
    }

    @Override // org.apache.commons.collections.CursorableLinkedList, java.util.List
    public Object get(int index) throws ConcurrentModificationException {
        checkForComod();
        return super.get(index);
    }

    @Override // org.apache.commons.collections.CursorableLinkedList
    public Object getFirst() throws ConcurrentModificationException {
        checkForComod();
        return super.getFirst();
    }

    @Override // org.apache.commons.collections.CursorableLinkedList
    public Object getLast() throws ConcurrentModificationException {
        checkForComod();
        return super.getLast();
    }

    @Override // org.apache.commons.collections.CursorableLinkedList, java.util.List
    public void add(int index, Object element) throws ConcurrentModificationException {
        checkForComod();
        super.add(index, element);
    }

    @Override // org.apache.commons.collections.CursorableLinkedList, java.util.List
    public ListIterator listIterator(int index) throws ConcurrentModificationException {
        checkForComod();
        return super.listIterator(index);
    }

    @Override // org.apache.commons.collections.CursorableLinkedList, java.util.List
    public Object remove(int index) throws ConcurrentModificationException {
        checkForComod();
        return super.remove(index);
    }

    @Override // org.apache.commons.collections.CursorableLinkedList, java.util.List
    public int indexOf(Object o) throws ConcurrentModificationException {
        checkForComod();
        return super.indexOf(o);
    }

    @Override // org.apache.commons.collections.CursorableLinkedList, java.util.List
    public int lastIndexOf(Object o) throws ConcurrentModificationException {
        checkForComod();
        return super.lastIndexOf(o);
    }

    @Override // org.apache.commons.collections.CursorableLinkedList, java.util.List
    public ListIterator listIterator() throws ConcurrentModificationException {
        checkForComod();
        return super.listIterator();
    }

    @Override // org.apache.commons.collections.CursorableLinkedList, java.util.List
    public List subList(int fromIndex, int toIndex) throws ConcurrentModificationException {
        checkForComod();
        return super.subList(fromIndex, toIndex);
    }

    @Override // org.apache.commons.collections.CursorableLinkedList
    protected CursorableLinkedList.Listable insertListable(CursorableLinkedList.Listable before, CursorableLinkedList.Listable after, Object value) {
        this._modCount++;
        this._size++;
        CursorableLinkedList.Listable elt = this._list.insertListable(null == before ? this._pre : before, null == after ? this._post : after, value);
        if (null == this._head.next()) {
            this._head.setNext(elt);
            this._head.setPrev(elt);
        }
        if (before == this._head.prev()) {
            this._head.setPrev(elt);
        }
        if (after == this._head.next()) {
            this._head.setNext(elt);
        }
        broadcastListableInserted(elt);
        return elt;
    }

    @Override // org.apache.commons.collections.CursorableLinkedList
    protected void removeListable(CursorableLinkedList.Listable elt) {
        this._modCount++;
        this._size--;
        if (this._head.next() == elt && this._head.prev() == elt) {
            this._head.setNext(null);
            this._head.setPrev(null);
        }
        if (this._head.next() == elt) {
            this._head.setNext(elt.next());
        }
        if (this._head.prev() == elt) {
            this._head.setPrev(elt.prev());
        }
        this._list.removeListable(elt);
        broadcastListableRemoved(elt);
    }

    protected void checkForComod() throws ConcurrentModificationException {
        if (this._modCount != this._list._modCount) {
            throw new ConcurrentModificationException();
        }
    }
}
