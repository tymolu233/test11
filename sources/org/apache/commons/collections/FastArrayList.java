package org.apache.commons.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/FastArrayList.class */
public class FastArrayList extends ArrayList {
    protected ArrayList list;
    protected boolean fast = false;

    public FastArrayList() {
        this.list = null;
        this.list = new ArrayList();
    }

    public FastArrayList(int capacity) {
        this.list = null;
        this.list = new ArrayList(capacity);
    }

    public FastArrayList(Collection collection) {
        this.list = null;
        this.list = new ArrayList(collection);
    }

    public boolean getFast() {
        return this.fast;
    }

    public void setFast(boolean fast) {
        this.fast = fast;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object element) {
        boolean zAdd;
        boolean result;
        if (this.fast) {
            synchronized (this) {
                ArrayList temp = (ArrayList) this.list.clone();
                result = temp.add(element);
                this.list = temp;
            }
            return result;
        }
        synchronized (this.list) {
            zAdd = this.list.add(element);
        }
        return zAdd;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public void add(int index, Object element) {
        if (this.fast) {
            synchronized (this) {
                ArrayList temp = (ArrayList) this.list.clone();
                temp.add(index, element);
                this.list = temp;
            }
            return;
        }
        synchronized (this.list) {
            this.list.add(index, element);
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        boolean zAddAll;
        boolean result;
        if (this.fast) {
            synchronized (this) {
                ArrayList temp = (ArrayList) this.list.clone();
                result = temp.addAll(collection);
                this.list = temp;
            }
            return result;
        }
        synchronized (this.list) {
            zAddAll = this.list.addAll(collection);
        }
        return zAddAll;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public boolean addAll(int index, Collection collection) {
        boolean zAddAll;
        boolean result;
        if (this.fast) {
            synchronized (this) {
                ArrayList temp = (ArrayList) this.list.clone();
                result = temp.addAll(index, collection);
                this.list = temp;
            }
            return result;
        }
        synchronized (this.list) {
            zAddAll = this.list.addAll(index, collection);
        }
        return zAddAll;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        if (this.fast) {
            synchronized (this) {
                ArrayList temp = (ArrayList) this.list.clone();
                temp.clear();
                this.list = temp;
            }
            return;
        }
        synchronized (this.list) {
            this.list.clear();
        }
    }

    @Override // java.util.ArrayList
    public Object clone() {
        FastArrayList results;
        if (this.fast) {
            results = new FastArrayList(this.list);
        } else {
            synchronized (this.list) {
                results = new FastArrayList(this.list);
            }
        }
        results.setFast(getFast());
        return results;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object element) {
        boolean zContains;
        if (this.fast) {
            return this.list.contains(element);
        }
        synchronized (this.list) {
            zContains = this.list.contains(element);
        }
        return zContains;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean containsAll(Collection collection) {
        boolean zContainsAll;
        if (this.fast) {
            return this.list.containsAll(collection);
        }
        synchronized (this.list) {
            zContainsAll = this.list.containsAll(collection);
        }
        return zContainsAll;
    }

    @Override // java.util.ArrayList
    public void ensureCapacity(int capacity) {
        if (this.fast) {
            synchronized (this) {
                ArrayList temp = (ArrayList) this.list.clone();
                temp.ensureCapacity(capacity);
                this.list = temp;
            }
            return;
        }
        synchronized (this.list) {
            this.list.ensureCapacity(capacity);
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof List)) {
            return false;
        }
        List lo = (List) o;
        if (this.fast) {
            ListIterator li1 = this.list.listIterator();
            ListIterator li2 = lo.listIterator();
            while (li1.hasNext() && li2.hasNext()) {
                Object o1 = li1.next();
                Object o2 = li2.next();
                if (o1 == null) {
                    if (o2 != null) {
                        return false;
                    }
                } else if (!o1.equals(o2)) {
                    return false;
                }
            }
            return (li1.hasNext() || li2.hasNext()) ? false : true;
        }
        synchronized (this.list) {
            ListIterator li12 = this.list.listIterator();
            ListIterator li22 = lo.listIterator();
            while (li12.hasNext() && li22.hasNext()) {
                Object o12 = li12.next();
                Object o22 = li22.next();
                if (o12 == null) {
                    if (o22 != null) {
                        return false;
                    }
                } else if (!o12.equals(o22)) {
                    return false;
                }
            }
            return (li12.hasNext() || li22.hasNext()) ? false : true;
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public Object get(int index) {
        Object obj;
        if (this.fast) {
            return this.list.get(index);
        }
        synchronized (this.list) {
            obj = this.list.get(index);
        }
        return obj;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int i;
        if (this.fast) {
            int hashCode = 1;
            Iterator i2 = this.list.iterator();
            while (i2.hasNext()) {
                Object o = i2.next();
                hashCode = (31 * hashCode) + (o == null ? 0 : o.hashCode());
            }
            return hashCode;
        }
        synchronized (this.list) {
            int hashCode2 = 1;
            Iterator i3 = this.list.iterator();
            while (i3.hasNext()) {
                Object o2 = i3.next();
                hashCode2 = (31 * hashCode2) + (o2 == null ? 0 : o2.hashCode());
            }
            i = hashCode2;
        }
        return i;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public int indexOf(Object element) {
        int iIndexOf;
        if (this.fast) {
            return this.list.indexOf(element);
        }
        synchronized (this.list) {
            iIndexOf = this.list.indexOf(element);
        }
        return iIndexOf;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        boolean zIsEmpty;
        if (this.fast) {
            return this.list.isEmpty();
        }
        synchronized (this.list) {
            zIsEmpty = this.list.isEmpty();
        }
        return zIsEmpty;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        if (this.fast) {
            return new ListIter(this, 0);
        }
        return this.list.iterator();
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public int lastIndexOf(Object element) {
        int iLastIndexOf;
        if (this.fast) {
            return this.list.lastIndexOf(element);
        }
        synchronized (this.list) {
            iLastIndexOf = this.list.lastIndexOf(element);
        }
        return iLastIndexOf;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public ListIterator listIterator() {
        if (this.fast) {
            return new ListIter(this, 0);
        }
        return this.list.listIterator();
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public ListIterator listIterator(int index) {
        if (this.fast) {
            return new ListIter(this, index);
        }
        return this.list.listIterator(index);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public Object remove(int index) {
        Object objRemove;
        Object result;
        if (this.fast) {
            synchronized (this) {
                ArrayList temp = (ArrayList) this.list.clone();
                result = temp.remove(index);
                this.list = temp;
            }
            return result;
        }
        synchronized (this.list) {
            objRemove = this.list.remove(index);
        }
        return objRemove;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object element) {
        boolean zRemove;
        boolean result;
        if (this.fast) {
            synchronized (this) {
                ArrayList temp = (ArrayList) this.list.clone();
                result = temp.remove(element);
                this.list = temp;
            }
            return result;
        }
        synchronized (this.list) {
            zRemove = this.list.remove(element);
        }
        return zRemove;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection collection) {
        boolean zRemoveAll;
        boolean result;
        if (this.fast) {
            synchronized (this) {
                ArrayList temp = (ArrayList) this.list.clone();
                result = temp.removeAll(collection);
                this.list = temp;
            }
            return result;
        }
        synchronized (this.list) {
            zRemoveAll = this.list.removeAll(collection);
        }
        return zRemoveAll;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection collection) {
        boolean zRetainAll;
        boolean result;
        if (this.fast) {
            synchronized (this) {
                ArrayList temp = (ArrayList) this.list.clone();
                result = temp.retainAll(collection);
                this.list = temp;
            }
            return result;
        }
        synchronized (this.list) {
            zRetainAll = this.list.retainAll(collection);
        }
        return zRetainAll;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public Object set(int index, Object element) {
        Object obj;
        if (this.fast) {
            return this.list.set(index, element);
        }
        synchronized (this.list) {
            obj = this.list.set(index, element);
        }
        return obj;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        int size;
        if (this.fast) {
            return this.list.size();
        }
        synchronized (this.list) {
            size = this.list.size();
        }
        return size;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public List subList(int fromIndex, int toIndex) {
        if (this.fast) {
            return new SubList(this, fromIndex, toIndex);
        }
        return this.list.subList(fromIndex, toIndex);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        Object[] array;
        if (this.fast) {
            return this.list.toArray();
        }
        synchronized (this.list) {
            array = this.list.toArray();
        }
        return array;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray(Object[] array) {
        Object[] array2;
        if (this.fast) {
            return this.list.toArray(array);
        }
        synchronized (this.list) {
            array2 = this.list.toArray(array);
        }
        return array2;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        StringBuffer sb = new StringBuffer("FastArrayList[");
        sb.append(this.list.toString());
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.ArrayList
    public void trimToSize() {
        if (this.fast) {
            synchronized (this) {
                ArrayList temp = (ArrayList) this.list.clone();
                temp.trimToSize();
                this.list = temp;
            }
            return;
        }
        synchronized (this.list) {
            this.list.trimToSize();
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/FastArrayList$SubList.class */
    private class SubList implements List {
        private int first;
        private int last;
        private List expected;
        private final FastArrayList this$0;

        static int access$210(SubList x0) {
            int i = x0.last;
            x0.last = i - 1;
            return i;
        }

        static int access$208(SubList x0) {
            int i = x0.last;
            x0.last = i + 1;
            return i;
        }

        public SubList(FastArrayList fastArrayList, int first, int last) {
            this.this$0 = fastArrayList;
            this.first = first;
            this.last = last;
            this.expected = fastArrayList.list;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public List get(List l) {
            if (this.this$0.list != this.expected) {
                throw new ConcurrentModificationException();
            }
            return l.subList(this.first, this.last);
        }

        @Override // java.util.List, java.util.Collection
        public void clear() {
            if (this.this$0.fast) {
                synchronized (this.this$0) {
                    ArrayList temp = (ArrayList) this.this$0.list.clone();
                    get(temp).clear();
                    this.last = this.first;
                    this.this$0.list = temp;
                    this.expected = temp;
                }
                return;
            }
            synchronized (this.this$0.list) {
                get(this.expected).clear();
            }
        }

        @Override // java.util.List, java.util.Collection
        public boolean remove(Object o) {
            boolean zRemove;
            boolean r;
            if (this.this$0.fast) {
                synchronized (this.this$0) {
                    ArrayList temp = (ArrayList) this.this$0.list.clone();
                    r = get(temp).remove(o);
                    if (r) {
                        this.last--;
                    }
                    this.this$0.list = temp;
                    this.expected = temp;
                }
                return r;
            }
            synchronized (this.this$0.list) {
                zRemove = get(this.expected).remove(o);
            }
            return zRemove;
        }

        @Override // java.util.List, java.util.Collection
        public boolean removeAll(Collection o) {
            boolean zRemoveAll;
            boolean r;
            if (this.this$0.fast) {
                synchronized (this.this$0) {
                    ArrayList temp = (ArrayList) this.this$0.list.clone();
                    List sub = get(temp);
                    r = sub.removeAll(o);
                    if (r) {
                        this.last = this.first + sub.size();
                    }
                    this.this$0.list = temp;
                    this.expected = temp;
                }
                return r;
            }
            synchronized (this.this$0.list) {
                zRemoveAll = get(this.expected).removeAll(o);
            }
            return zRemoveAll;
        }

        @Override // java.util.List, java.util.Collection
        public boolean retainAll(Collection o) {
            boolean zRetainAll;
            boolean r;
            if (this.this$0.fast) {
                synchronized (this.this$0) {
                    ArrayList temp = (ArrayList) this.this$0.list.clone();
                    List sub = get(temp);
                    r = sub.retainAll(o);
                    if (r) {
                        this.last = this.first + sub.size();
                    }
                    this.this$0.list = temp;
                    this.expected = temp;
                }
                return r;
            }
            synchronized (this.this$0.list) {
                zRetainAll = get(this.expected).retainAll(o);
            }
            return zRetainAll;
        }

        @Override // java.util.List, java.util.Collection
        public int size() {
            int size;
            if (this.this$0.fast) {
                return get(this.expected).size();
            }
            synchronized (this.this$0.list) {
                size = get(this.expected).size();
            }
            return size;
        }

        @Override // java.util.List, java.util.Collection
        public boolean isEmpty() {
            boolean zIsEmpty;
            if (this.this$0.fast) {
                return get(this.expected).isEmpty();
            }
            synchronized (this.this$0.list) {
                zIsEmpty = get(this.expected).isEmpty();
            }
            return zIsEmpty;
        }

        @Override // java.util.List, java.util.Collection
        public boolean contains(Object o) {
            boolean zContains;
            if (this.this$0.fast) {
                return get(this.expected).contains(o);
            }
            synchronized (this.this$0.list) {
                zContains = get(this.expected).contains(o);
            }
            return zContains;
        }

        @Override // java.util.List, java.util.Collection
        public boolean containsAll(Collection o) {
            boolean zContainsAll;
            if (this.this$0.fast) {
                return get(this.expected).containsAll(o);
            }
            synchronized (this.this$0.list) {
                zContainsAll = get(this.expected).containsAll(o);
            }
            return zContainsAll;
        }

        @Override // java.util.List, java.util.Collection
        public Object[] toArray(Object[] o) {
            Object[] array;
            if (this.this$0.fast) {
                return get(this.expected).toArray(o);
            }
            synchronized (this.this$0.list) {
                array = get(this.expected).toArray(o);
            }
            return array;
        }

        @Override // java.util.List, java.util.Collection
        public Object[] toArray() {
            Object[] array;
            if (this.this$0.fast) {
                return get(this.expected).toArray();
            }
            synchronized (this.this$0.list) {
                array = get(this.expected).toArray();
            }
            return array;
        }

        @Override // java.util.List, java.util.Collection
        public boolean equals(Object o) {
            boolean zEquals;
            if (o == this) {
                return true;
            }
            if (this.this$0.fast) {
                return get(this.expected).equals(o);
            }
            synchronized (this.this$0.list) {
                zEquals = get(this.expected).equals(o);
            }
            return zEquals;
        }

        @Override // java.util.List, java.util.Collection
        public int hashCode() {
            int iHashCode;
            if (this.this$0.fast) {
                return get(this.expected).hashCode();
            }
            synchronized (this.this$0.list) {
                iHashCode = get(this.expected).hashCode();
            }
            return iHashCode;
        }

        @Override // java.util.List, java.util.Collection
        public boolean add(Object o) {
            boolean zAdd;
            boolean r;
            if (this.this$0.fast) {
                synchronized (this.this$0) {
                    ArrayList temp = (ArrayList) this.this$0.list.clone();
                    r = get(temp).add(o);
                    if (r) {
                        this.last++;
                    }
                    this.this$0.list = temp;
                    this.expected = temp;
                }
                return r;
            }
            synchronized (this.this$0.list) {
                zAdd = get(this.expected).add(o);
            }
            return zAdd;
        }

        @Override // java.util.List, java.util.Collection
        public boolean addAll(Collection o) {
            boolean zAddAll;
            boolean r;
            if (this.this$0.fast) {
                synchronized (this.this$0) {
                    ArrayList temp = (ArrayList) this.this$0.list.clone();
                    r = get(temp).addAll(o);
                    if (r) {
                        this.last += o.size();
                    }
                    this.this$0.list = temp;
                    this.expected = temp;
                }
                return r;
            }
            synchronized (this.this$0.list) {
                zAddAll = get(this.expected).addAll(o);
            }
            return zAddAll;
        }

        @Override // java.util.List
        public void add(int i, Object o) {
            if (this.this$0.fast) {
                synchronized (this.this$0) {
                    ArrayList temp = (ArrayList) this.this$0.list.clone();
                    get(temp).add(i, o);
                    this.last++;
                    this.this$0.list = temp;
                    this.expected = temp;
                }
                return;
            }
            synchronized (this.this$0.list) {
                get(this.expected).add(i, o);
            }
        }

        @Override // java.util.List
        public boolean addAll(int i, Collection o) {
            boolean zAddAll;
            boolean r;
            if (this.this$0.fast) {
                synchronized (this.this$0) {
                    ArrayList temp = (ArrayList) this.this$0.list.clone();
                    r = get(temp).addAll(i, o);
                    this.this$0.list = temp;
                    if (r) {
                        this.last += o.size();
                    }
                    this.expected = temp;
                }
                return r;
            }
            synchronized (this.this$0.list) {
                zAddAll = get(this.expected).addAll(i, o);
            }
            return zAddAll;
        }

        @Override // java.util.List
        public Object remove(int i) {
            Object objRemove;
            Object o;
            if (this.this$0.fast) {
                synchronized (this.this$0) {
                    ArrayList temp = (ArrayList) this.this$0.list.clone();
                    o = get(temp).remove(i);
                    this.last--;
                    this.this$0.list = temp;
                    this.expected = temp;
                }
                return o;
            }
            synchronized (this.this$0.list) {
                objRemove = get(this.expected).remove(i);
            }
            return objRemove;
        }

        @Override // java.util.List
        public Object set(int i, Object a) {
            Object obj;
            Object o;
            if (this.this$0.fast) {
                synchronized (this.this$0) {
                    ArrayList temp = (ArrayList) this.this$0.list.clone();
                    o = get(temp).set(i, a);
                    this.this$0.list = temp;
                    this.expected = temp;
                }
                return o;
            }
            synchronized (this.this$0.list) {
                obj = get(this.expected).set(i, a);
            }
            return obj;
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return new SubListIter(this, 0);
        }

        @Override // java.util.List
        public ListIterator listIterator() {
            return new SubListIter(this, 0);
        }

        @Override // java.util.List
        public ListIterator listIterator(int i) {
            return new SubListIter(this, i);
        }

        @Override // java.util.List
        public Object get(int i) {
            Object obj;
            if (this.this$0.fast) {
                return get(this.expected).get(i);
            }
            synchronized (this.this$0.list) {
                obj = get(this.expected).get(i);
            }
            return obj;
        }

        @Override // java.util.List
        public int indexOf(Object o) {
            int iIndexOf;
            if (this.this$0.fast) {
                return get(this.expected).indexOf(o);
            }
            synchronized (this.this$0.list) {
                iIndexOf = get(this.expected).indexOf(o);
            }
            return iIndexOf;
        }

        @Override // java.util.List
        public int lastIndexOf(Object o) {
            int iLastIndexOf;
            if (this.this$0.fast) {
                return get(this.expected).lastIndexOf(o);
            }
            synchronized (this.this$0.list) {
                iLastIndexOf = get(this.expected).lastIndexOf(o);
            }
            return iLastIndexOf;
        }

        @Override // java.util.List
        public List subList(int f, int l) {
            if (this.this$0.list != this.expected) {
                throw new ConcurrentModificationException();
            }
            return new SubList(this.this$0, this.first + f, f + l);
        }

        /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/FastArrayList$SubList$SubListIter.class */
        private class SubListIter implements ListIterator {
            private List expected;
            private ListIterator iter;
            private int lastReturnedIndex = -1;
            private final SubList this$1;

            public SubListIter(SubList subList, int i) {
                this.this$1 = subList;
                this.expected = subList.this$0.list;
                this.iter = subList.get(this.expected).listIterator(i);
            }

            private void checkMod() {
                if (this.this$1.this$0.list != this.expected) {
                    throw new ConcurrentModificationException();
                }
            }

            List get() {
                return this.this$1.get(this.expected);
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public boolean hasNext() {
                checkMod();
                return this.iter.hasNext();
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public Object next() {
                checkMod();
                this.lastReturnedIndex = this.iter.nextIndex();
                return this.iter.next();
            }

            @Override // java.util.ListIterator
            public boolean hasPrevious() {
                checkMod();
                return this.iter.hasPrevious();
            }

            @Override // java.util.ListIterator
            public Object previous() {
                checkMod();
                this.lastReturnedIndex = this.iter.previousIndex();
                return this.iter.previous();
            }

            @Override // java.util.ListIterator
            public int previousIndex() {
                checkMod();
                return this.iter.previousIndex();
            }

            @Override // java.util.ListIterator
            public int nextIndex() {
                checkMod();
                return this.iter.nextIndex();
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public void remove() {
                checkMod();
                if (this.lastReturnedIndex < 0) {
                    throw new IllegalStateException();
                }
                get().remove(this.lastReturnedIndex);
                SubList.access$210(this.this$1);
                this.expected = this.this$1.this$0.list;
                this.iter = get().listIterator(this.lastReturnedIndex);
                this.lastReturnedIndex = -1;
            }

            @Override // java.util.ListIterator
            public void set(Object o) {
                checkMod();
                if (this.lastReturnedIndex < 0) {
                    throw new IllegalStateException();
                }
                get().set(this.lastReturnedIndex, o);
                this.expected = this.this$1.this$0.list;
                this.iter = get().listIterator(previousIndex() + 1);
            }

            @Override // java.util.ListIterator
            public void add(Object o) {
                checkMod();
                int i = nextIndex();
                get().add(i, o);
                SubList.access$208(this.this$1);
                this.expected = this.this$1.this$0.list;
                this.iter = get().listIterator(i + 1);
                this.lastReturnedIndex = -1;
            }
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/FastArrayList$ListIter.class */
    private class ListIter implements ListIterator {
        private List expected;
        private ListIterator iter;
        private int lastReturnedIndex = -1;
        private final FastArrayList this$0;

        public ListIter(FastArrayList fastArrayList, int i) {
            this.this$0 = fastArrayList;
            this.expected = fastArrayList.list;
            this.iter = get().listIterator(i);
        }

        private void checkMod() {
            if (this.this$0.list != this.expected) {
                throw new ConcurrentModificationException();
            }
        }

        List get() {
            return this.expected;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.iter.hasNext();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public Object next() {
            this.lastReturnedIndex = this.iter.nextIndex();
            return this.iter.next();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.iter.hasPrevious();
        }

        @Override // java.util.ListIterator
        public Object previous() {
            this.lastReturnedIndex = this.iter.previousIndex();
            return this.iter.previous();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.iter.previousIndex();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.iter.nextIndex();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            checkMod();
            if (this.lastReturnedIndex < 0) {
                throw new IllegalStateException();
            }
            get().remove(this.lastReturnedIndex);
            this.expected = this.this$0.list;
            this.iter = get().listIterator(this.lastReturnedIndex);
            this.lastReturnedIndex = -1;
        }

        @Override // java.util.ListIterator
        public void set(Object o) {
            checkMod();
            if (this.lastReturnedIndex < 0) {
                throw new IllegalStateException();
            }
            get().set(this.lastReturnedIndex, o);
            this.expected = this.this$0.list;
            this.iter = get().listIterator(previousIndex() + 1);
        }

        @Override // java.util.ListIterator
        public void add(Object o) {
            checkMod();
            int i = nextIndex();
            get().add(i, o);
            this.expected = this.this$0.list;
            this.iter = get().listIterator(i + 1);
            this.lastReturnedIndex = -1;
        }
    }
}
