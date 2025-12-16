package org.apache.commons.collections;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/CursorableLinkedList.class */
public class CursorableLinkedList implements List, Serializable {
    private static final long serialVersionUID = 8836393098519411393L;
    protected transient int _size = 0;
    protected transient Listable _head = new Listable(null, null, null);
    protected transient int _modCount = 0;
    protected transient List _cursors = new ArrayList();

    @Override // java.util.List, java.util.Collection
    public boolean add(Object o) {
        insertListable(this._head.prev(), null, o);
        return true;
    }

    @Override // java.util.List
    public void add(int index, Object element) {
        if (index == this._size) {
            add(element);
        } else {
            if (index < 0 || index > this._size) {
                throw new IndexOutOfBoundsException(new StringBuffer().append(String.valueOf(index)).append(" < 0 or ").append(String.valueOf(index)).append(" > ").append(this._size).toString());
            }
            Listable succ = isEmpty() ? null : getListableAt(index);
            Listable pred = null == succ ? null : succ.prev();
            insertListable(pred, succ, element);
        }
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection c) {
        if (c.isEmpty()) {
            return false;
        }
        Iterator it = c.iterator();
        while (it.hasNext()) {
            insertListable(this._head.prev(), null, it.next());
        }
        return true;
    }

    @Override // java.util.List
    public boolean addAll(int index, Collection c) {
        if (c.isEmpty()) {
            return false;
        }
        if (this._size == index || this._size == 0) {
            return addAll(c);
        }
        Listable succ = getListableAt(index);
        Listable pred = null == succ ? null : succ.prev();
        Iterator it = c.iterator();
        while (it.hasNext()) {
            pred = insertListable(pred, succ, it.next());
        }
        return true;
    }

    public boolean addFirst(Object o) {
        insertListable(null, this._head.next(), o);
        return true;
    }

    public boolean addLast(Object o) {
        insertListable(this._head.prev(), null, o);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        Iterator it = iterator();
        while (it.hasNext()) {
            it.next();
            it.remove();
        }
    }

    @Override // java.util.List, java.util.Collection
    public boolean contains(Object o) {
        Listable elt = this._head.next();
        Listable past = null;
        while (null != elt && past != this._head.prev()) {
            if (null == o && null == elt.value()) {
                return true;
            }
            if (o == null || !o.equals(elt.value())) {
                Listable listable = elt;
                past = listable;
                elt = listable.next();
            } else {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(Collection c) {
        Iterator it = c.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public Cursor cursor() {
        return new Cursor(this, 0);
    }

    public Cursor cursor(int i) {
        return new Cursor(this, i);
    }

    @Override // java.util.List, java.util.Collection
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof List)) {
            return false;
        }
        Iterator it = ((List) o).listIterator();
        Listable elt = this._head.next();
        Listable past = null;
        while (null != elt && past != this._head.prev()) {
            if (it.hasNext()) {
                if (null == elt.value()) {
                    if (null != it.next()) {
                        return false;
                    }
                } else if (!elt.value().equals(it.next())) {
                    return false;
                }
                Listable listable = elt;
                past = listable;
                elt = listable.next();
            } else {
                return false;
            }
        }
        return !it.hasNext();
    }

    @Override // java.util.List
    public Object get(int index) {
        return getListableAt(index).value();
    }

    public Object getFirst() {
        try {
            return this._head.next().value();
        } catch (NullPointerException e) {
            throw new NoSuchElementException();
        }
    }

    public Object getLast() {
        try {
            return this._head.prev().value();
        } catch (NullPointerException e) {
            throw new NoSuchElementException();
        }
    }

    @Override // java.util.List, java.util.Collection
    public int hashCode() {
        int hash = 1;
        Listable elt = this._head.next();
        Listable past = null;
        while (null != elt && past != this._head.prev()) {
            hash = (31 * hash) + (null == elt.value() ? 0 : elt.value().hashCode());
            Listable listable = elt;
            past = listable;
            elt = listable.next();
        }
        return hash;
    }

    @Override // java.util.List
    public int indexOf(Object o) {
        int ndx = 0;
        if (null == o) {
            Listable elt = this._head.next();
            Listable past = null;
            while (null != elt && past != this._head.prev()) {
                if (null == elt.value()) {
                    return ndx;
                }
                ndx++;
                Listable listable = elt;
                past = listable;
                elt = listable.next();
            }
            return -1;
        }
        Listable elt2 = this._head.next();
        Listable past2 = null;
        while (null != elt2 && past2 != this._head.prev()) {
            if (o.equals(elt2.value())) {
                return ndx;
            }
            ndx++;
            Listable listable2 = elt2;
            past2 = listable2;
            elt2 = listable2.next();
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return 0 == this._size;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public int lastIndexOf(Object o) {
        int ndx = this._size - 1;
        if (null == o) {
            Listable elt = this._head.prev();
            Listable past = null;
            while (null != elt && past != this._head.next()) {
                if (null == elt.value()) {
                    return ndx;
                }
                ndx--;
                Listable listable = elt;
                past = listable;
                elt = listable.prev();
            }
            return -1;
        }
        Listable elt2 = this._head.prev();
        Listable past2 = null;
        while (null != elt2 && past2 != this._head.next()) {
            if (o.equals(elt2.value())) {
                return ndx;
            }
            ndx--;
            Listable listable2 = elt2;
            past2 = listable2;
            elt2 = listable2.prev();
        }
        return -1;
    }

    @Override // java.util.List
    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public ListIterator listIterator(int index) {
        if (index < 0 || index > this._size) {
            throw new IndexOutOfBoundsException(new StringBuffer().append(index).append(" < 0 or > ").append(this._size).toString());
        }
        return new ListIter(this, index);
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object o) {
        Listable elt = this._head.next();
        Listable past = null;
        while (null != elt && past != this._head.prev()) {
            if (null == o && null == elt.value()) {
                removeListable(elt);
                return true;
            }
            if (o == null || !o.equals(elt.value())) {
                Listable listable = elt;
                past = listable;
                elt = listable.next();
            } else {
                removeListable(elt);
                return true;
            }
        }
        return false;
    }

    @Override // java.util.List
    public Object remove(int index) {
        Listable elt = getListableAt(index);
        Object ret = elt.value();
        removeListable(elt);
        return ret;
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection c) {
        if (0 == c.size() || 0 == this._size) {
            return false;
        }
        boolean changed = false;
        Iterator it = iterator();
        while (it.hasNext()) {
            if (c.contains(it.next())) {
                it.remove();
                changed = true;
            }
        }
        return changed;
    }

    public Object removeFirst() {
        if (this._head.next() != null) {
            Object val = this._head.next().value();
            removeListable(this._head.next());
            return val;
        }
        throw new NoSuchElementException();
    }

    public Object removeLast() {
        if (this._head.prev() != null) {
            Object val = this._head.prev().value();
            removeListable(this._head.prev());
            return val;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(Collection c) {
        boolean changed = false;
        Iterator it = iterator();
        while (it.hasNext()) {
            if (!c.contains(it.next())) {
                it.remove();
                changed = true;
            }
        }
        return changed;
    }

    @Override // java.util.List
    public Object set(int index, Object element) {
        Listable elt = getListableAt(index);
        Object val = elt.setValue(element);
        broadcastListableChanged(elt);
        return val;
    }

    @Override // java.util.List, java.util.Collection
    public int size() {
        return this._size;
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        Object[] array = new Object[this._size];
        int i = 0;
        Listable elt = this._head.next();
        Listable past = null;
        while (null != elt && past != this._head.prev()) {
            int i2 = i;
            i++;
            array[i2] = elt.value();
            Listable listable = elt;
            past = listable;
            elt = listable.next();
        }
        return array;
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray(Object[] a) {
        if (a.length < this._size) {
            a = (Object[]) Array.newInstance(a.getClass().getComponentType(), this._size);
        }
        int i = 0;
        Listable elt = this._head.next();
        Listable past = null;
        while (null != elt && past != this._head.prev()) {
            int i2 = i;
            i++;
            a[i2] = elt.value();
            Listable listable = elt;
            past = listable;
            elt = listable.next();
        }
        if (a.length > this._size) {
            a[this._size] = null;
        }
        return a;
    }

    public String toString() {
        StringBuffer buf = new StringBuffer();
        buf.append("[");
        Listable elt = this._head.next();
        Listable past = null;
        while (null != elt && past != this._head.prev()) {
            if (this._head.next() != elt) {
                buf.append(", ");
            }
            buf.append(elt.value());
            Listable listable = elt;
            past = listable;
            elt = listable.next();
        }
        buf.append("]");
        return buf.toString();
    }

    @Override // java.util.List
    public List subList(int i, int j) {
        if (i < 0 || j > this._size || i > j) {
            throw new IndexOutOfBoundsException();
        }
        if (i == 0 && j == this._size) {
            return this;
        }
        return new CursorableLinkedList2(this, i, j);
    }

    protected Listable insertListable(Listable before, Listable after, Object value) {
        this._modCount++;
        this._size++;
        Listable elt = new Listable(before, after, value);
        if (null != before) {
            before.setNext(elt);
        } else {
            this._head.setNext(elt);
        }
        if (null != after) {
            after.setPrev(elt);
        } else {
            this._head.setPrev(elt);
        }
        broadcastListableInserted(elt);
        return elt;
    }

    protected void removeListable(Listable elt) {
        this._modCount++;
        this._size--;
        if (this._head.next() == elt) {
            this._head.setNext(elt.next());
        }
        if (null != elt.next()) {
            elt.next().setPrev(elt.prev());
        }
        if (this._head.prev() == elt) {
            this._head.setPrev(elt.prev());
        }
        if (null != elt.prev()) {
            elt.prev().setNext(elt.next());
        }
        broadcastListableRemoved(elt);
    }

    protected Listable getListableAt(int index) {
        if (index < 0 || index >= this._size) {
            throw new IndexOutOfBoundsException(new StringBuffer().append(String.valueOf(index)).append(" < 0 or ").append(String.valueOf(index)).append(" >= ").append(this._size).toString());
        }
        if (index <= this._size / 2) {
            Listable elt = this._head.next();
            for (int i = 0; i < index; i++) {
                elt = elt.next();
            }
            return elt;
        }
        Listable elt2 = this._head.prev();
        for (int i2 = this._size - 1; i2 > index; i2--) {
            elt2 = elt2.prev();
        }
        return elt2;
    }

    protected void registerCursor(Cursor cur) {
        Iterator it = this._cursors.iterator();
        while (it.hasNext()) {
            WeakReference ref = (WeakReference) it.next();
            if (ref.get() == null) {
                it.remove();
            }
        }
        this._cursors.add(new WeakReference(cur));
    }

    protected void unregisterCursor(Cursor cur) {
        Iterator it = this._cursors.iterator();
        while (it.hasNext()) {
            WeakReference ref = (WeakReference) it.next();
            Cursor cursor = (Cursor) ref.get();
            if (cursor == null) {
                it.remove();
            } else if (cursor == cur) {
                ref.clear();
                it.remove();
                return;
            }
        }
    }

    protected void invalidateCursors() {
        Iterator it = this._cursors.iterator();
        while (it.hasNext()) {
            WeakReference ref = (WeakReference) it.next();
            Cursor cursor = (Cursor) ref.get();
            if (cursor != null) {
                cursor.invalidate();
                ref.clear();
            }
            it.remove();
        }
    }

    protected void broadcastListableChanged(Listable elt) {
        Iterator it = this._cursors.iterator();
        while (it.hasNext()) {
            WeakReference ref = (WeakReference) it.next();
            Cursor cursor = (Cursor) ref.get();
            if (cursor == null) {
                it.remove();
            } else {
                cursor.listableChanged(elt);
            }
        }
    }

    protected void broadcastListableRemoved(Listable elt) {
        Iterator it = this._cursors.iterator();
        while (it.hasNext()) {
            WeakReference ref = (WeakReference) it.next();
            Cursor cursor = (Cursor) ref.get();
            if (cursor == null) {
                it.remove();
            } else {
                cursor.listableRemoved(elt);
            }
        }
    }

    protected void broadcastListableInserted(Listable elt) {
        Iterator it = this._cursors.iterator();
        while (it.hasNext()) {
            WeakReference ref = (WeakReference) it.next();
            Cursor cursor = (Cursor) ref.get();
            if (cursor == null) {
                it.remove();
            } else {
                cursor.listableInserted(elt);
            }
        }
    }

    private void writeObject(ObjectOutputStream out) throws IOException {
        out.defaultWriteObject();
        out.writeInt(this._size);
        Listable next = this._head.next();
        while (true) {
            Listable cur = next;
            if (cur != null) {
                out.writeObject(cur.value());
                next = cur.next();
            } else {
                return;
            }
        }
    }

    private void readObject(ObjectInputStream in) throws ClassNotFoundException, IOException {
        in.defaultReadObject();
        this._size = 0;
        this._modCount = 0;
        this._cursors = new ArrayList();
        this._head = new Listable(null, null, null);
        int size = in.readInt();
        for (int i = 0; i < size; i++) {
            add(in.readObject());
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/CursorableLinkedList$Listable.class */
    static class Listable implements Serializable {
        private Listable _prev;
        private Listable _next;
        private Object _val;

        Listable(Listable prev, Listable next, Object val) {
            this._prev = null;
            this._next = null;
            this._val = null;
            this._prev = prev;
            this._next = next;
            this._val = val;
        }

        Listable next() {
            return this._next;
        }

        Listable prev() {
            return this._prev;
        }

        Object value() {
            return this._val;
        }

        void setNext(Listable next) {
            this._next = next;
        }

        void setPrev(Listable prev) {
            this._prev = prev;
        }

        Object setValue(Object val) {
            Object temp = this._val;
            this._val = val;
            return temp;
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/CursorableLinkedList$ListIter.class */
    class ListIter implements ListIterator {
        Listable _cur;
        Listable _lastReturned = null;
        int _expectedModCount;
        int _nextIndex;
        private final CursorableLinkedList this$0;

        ListIter(CursorableLinkedList cursorableLinkedList, int index) {
            this.this$0 = cursorableLinkedList;
            this._cur = null;
            this._expectedModCount = this.this$0._modCount;
            this._nextIndex = 0;
            if (index == 0) {
                this._cur = new Listable(null, cursorableLinkedList._head.next(), null);
                this._nextIndex = 0;
            } else if (index == cursorableLinkedList._size) {
                this._cur = new Listable(cursorableLinkedList._head.prev(), null, null);
                this._nextIndex = cursorableLinkedList._size;
            } else {
                Listable temp = cursorableLinkedList.getListableAt(index);
                this._cur = new Listable(temp.prev(), temp, null);
                this._nextIndex = index;
            }
        }

        @Override // java.util.ListIterator
        public Object previous() {
            checkForComod();
            if (!hasPrevious()) {
                throw new NoSuchElementException();
            }
            Object ret = this._cur.prev().value();
            this._lastReturned = this._cur.prev();
            this._cur.setNext(this._cur.prev());
            this._cur.setPrev(this._cur.prev().prev());
            this._nextIndex--;
            return ret;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            checkForComod();
            return (null == this._cur.next() || this._cur.prev() == this.this$0._head.prev()) ? false : true;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public Object next() {
            checkForComod();
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            Object ret = this._cur.next().value();
            this._lastReturned = this._cur.next();
            this._cur.setPrev(this._cur.next());
            this._cur.setNext(this._cur.next().next());
            this._nextIndex++;
            return ret;
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            checkForComod();
            if (!hasPrevious()) {
                return -1;
            }
            return this._nextIndex - 1;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            checkForComod();
            return (null == this._cur.prev() || this._cur.next() == this.this$0._head.next()) ? false : true;
        }

        @Override // java.util.ListIterator
        public void set(Object o) {
            checkForComod();
            try {
                this._lastReturned.setValue(o);
            } catch (NullPointerException e) {
                throw new IllegalStateException();
            }
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            checkForComod();
            if (!hasNext()) {
                return this.this$0.size();
            }
            return this._nextIndex;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            checkForComod();
            if (null == this._lastReturned) {
                throw new IllegalStateException();
            }
            this._cur.setNext(this._lastReturned == this.this$0._head.prev() ? null : this._lastReturned.next());
            this._cur.setPrev(this._lastReturned == this.this$0._head.next() ? null : this._lastReturned.prev());
            this.this$0.removeListable(this._lastReturned);
            this._lastReturned = null;
            this._nextIndex--;
            this._expectedModCount++;
        }

        @Override // java.util.ListIterator
        public void add(Object o) {
            checkForComod();
            this._cur.setPrev(this.this$0.insertListable(this._cur.prev(), this._cur.next(), o));
            this._lastReturned = null;
            this._nextIndex++;
            this._expectedModCount++;
        }

        protected void checkForComod() {
            if (this._expectedModCount != this.this$0._modCount) {
                throw new ConcurrentModificationException();
            }
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/CursorableLinkedList$Cursor.class */
    public class Cursor extends ListIter implements ListIterator {
        boolean _valid;
        private final CursorableLinkedList this$0;

        Cursor(CursorableLinkedList cursorableLinkedList, int index) {
            super(cursorableLinkedList, index);
            this.this$0 = cursorableLinkedList;
            this._valid = false;
            this._valid = true;
            cursorableLinkedList.registerCursor(this);
        }

        @Override // org.apache.commons.collections.CursorableLinkedList.ListIter, java.util.ListIterator
        public int previousIndex() {
            throw new UnsupportedOperationException();
        }

        @Override // org.apache.commons.collections.CursorableLinkedList.ListIter, java.util.ListIterator
        public int nextIndex() {
            throw new UnsupportedOperationException();
        }

        @Override // org.apache.commons.collections.CursorableLinkedList.ListIter, java.util.ListIterator
        public void add(Object o) {
            checkForComod();
            Listable elt = this.this$0.insertListable(this._cur.prev(), this._cur.next(), o);
            this._cur.setPrev(elt);
            this._cur.setNext(elt.next());
            this._lastReturned = null;
            this._nextIndex++;
            this._expectedModCount++;
        }

        protected void listableRemoved(Listable elt) {
            if (null == this.this$0._head.prev()) {
                this._cur.setNext(null);
            } else if (this._cur.next() == elt) {
                this._cur.setNext(elt.next());
            }
            if (null == this.this$0._head.next()) {
                this._cur.setPrev(null);
            } else if (this._cur.prev() == elt) {
                this._cur.setPrev(elt.prev());
            }
            if (this._lastReturned == elt) {
                this._lastReturned = null;
            }
        }

        protected void listableInserted(Listable elt) {
            if ((null == this._cur.next() && null == this._cur.prev()) || this._cur.prev() == elt.prev()) {
                this._cur.setNext(elt);
            }
            if (this._cur.next() == elt.next()) {
                this._cur.setPrev(elt);
            }
            if (this._lastReturned == elt) {
                this._lastReturned = null;
            }
        }

        protected void listableChanged(Listable elt) {
            if (this._lastReturned == elt) {
                this._lastReturned = null;
            }
        }

        @Override // org.apache.commons.collections.CursorableLinkedList.ListIter
        protected void checkForComod() {
            if (!this._valid) {
                throw new ConcurrentModificationException();
            }
        }

        protected void invalidate() {
            this._valid = false;
        }

        public void close() {
            if (this._valid) {
                this._valid = false;
                this.this$0.unregisterCursor(this);
            }
        }
    }
}
