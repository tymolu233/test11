package org.apache.commons.collections.list;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import org.apache.commons.collections.iterators.AbstractIteratorDecorator;
import org.apache.commons.collections.iterators.AbstractListIteratorDecorator;
import org.apache.commons.collections.set.UnmodifiableSet;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/list/SetUniqueList.class */
public class SetUniqueList extends AbstractSerializableListDecorator {
    private static final long serialVersionUID = 7196982186153478694L;
    protected final Set set;
    static Class class$java$util$HashSet;

    public static SetUniqueList decorate(List list) {
        if (list == null) {
            throw new IllegalArgumentException("List must not be null");
        }
        if (list.isEmpty()) {
            return new SetUniqueList(list, new HashSet());
        }
        List temp = new ArrayList(list);
        list.clear();
        SetUniqueList sl = new SetUniqueList(list, new HashSet());
        sl.addAll(temp);
        return sl;
    }

    protected SetUniqueList(List list, Set set) {
        super(list);
        if (set == null) {
            throw new IllegalArgumentException("Set must not be null");
        }
        this.set = set;
    }

    public Set asSet() {
        return UnmodifiableSet.decorate(this.set);
    }

    @Override // org.apache.commons.collections.collection.AbstractCollectionDecorator, java.util.Collection, org.apache.commons.collections.Bag
    public boolean add(Object object) {
        int sizeBefore = size();
        add(size(), object);
        return sizeBefore != size();
    }

    @Override // org.apache.commons.collections.list.AbstractListDecorator, java.util.List
    public void add(int index, Object object) {
        if (!this.set.contains(object)) {
            super.add(index, object);
            this.set.add(object);
        }
    }

    @Override // org.apache.commons.collections.collection.AbstractCollectionDecorator, java.util.Collection
    public boolean addAll(Collection coll) {
        return addAll(size(), coll);
    }

    @Override // org.apache.commons.collections.list.AbstractListDecorator, java.util.List
    public boolean addAll(int index, Collection coll) {
        int sizeBefore = size();
        Iterator it = coll.iterator();
        while (it.hasNext()) {
            int sizeBeforeAddNext = size();
            add(index, it.next());
            if (sizeBeforeAddNext != size()) {
                index++;
            }
        }
        return sizeBefore != size();
    }

    @Override // org.apache.commons.collections.list.AbstractListDecorator, java.util.List
    public Object set(int index, Object object) {
        int pos = indexOf(object);
        Object removed = super.set(index, object);
        if (pos != -1 && pos != index) {
            super.remove(pos);
        }
        this.set.remove(removed);
        this.set.add(object);
        return removed;
    }

    @Override // org.apache.commons.collections.collection.AbstractCollectionDecorator, java.util.Collection, org.apache.commons.collections.Bag
    public boolean remove(Object object) {
        boolean result = super.remove(object);
        this.set.remove(object);
        return result;
    }

    @Override // org.apache.commons.collections.list.AbstractListDecorator, java.util.List
    public Object remove(int index) {
        Object result = super.remove(index);
        this.set.remove(result);
        return result;
    }

    @Override // org.apache.commons.collections.collection.AbstractCollectionDecorator, java.util.Collection, org.apache.commons.collections.Bag
    public boolean removeAll(Collection coll) {
        boolean result = super.removeAll(coll);
        this.set.removeAll(coll);
        return result;
    }

    @Override // org.apache.commons.collections.collection.AbstractCollectionDecorator, java.util.Collection, org.apache.commons.collections.Bag
    public boolean retainAll(Collection coll) {
        boolean result = super.retainAll(coll);
        this.set.retainAll(coll);
        return result;
    }

    @Override // org.apache.commons.collections.collection.AbstractCollectionDecorator, java.util.Collection
    public void clear() {
        super.clear();
        this.set.clear();
    }

    @Override // org.apache.commons.collections.collection.AbstractCollectionDecorator, java.util.Collection, java.util.Set
    public boolean contains(Object object) {
        return this.set.contains(object);
    }

    @Override // org.apache.commons.collections.collection.AbstractCollectionDecorator, java.util.Collection
    public boolean containsAll(Collection coll) {
        return this.set.containsAll(coll);
    }

    @Override // org.apache.commons.collections.collection.AbstractCollectionDecorator, java.util.Collection, java.lang.Iterable, org.apache.commons.collections.Bag
    public Iterator iterator() {
        return new SetListIterator(super.iterator(), this.set);
    }

    @Override // org.apache.commons.collections.list.AbstractListDecorator, java.util.List
    public ListIterator listIterator() {
        return new SetListListIterator(super.listIterator(), this.set);
    }

    @Override // org.apache.commons.collections.list.AbstractListDecorator, java.util.List
    public ListIterator listIterator(int index) {
        return new SetListListIterator(super.listIterator(index), this.set);
    }

    @Override // org.apache.commons.collections.list.AbstractListDecorator, java.util.List
    public List subList(int fromIndex, int toIndex) {
        List superSubList = super.subList(fromIndex, toIndex);
        Set subSet = createSetBasedOnList(this.set, superSubList);
        return new SetUniqueList(superSubList, subSet);
    }

    protected Set createSetBasedOnList(Set set, List list) {
        Class clsClass$;
        Set subSet;
        Class<?> cls = set.getClass();
        if (class$java$util$HashSet == null) {
            clsClass$ = class$("java.util.HashSet");
            class$java$util$HashSet = clsClass$;
        } else {
            clsClass$ = class$java$util$HashSet;
        }
        if (cls.equals(clsClass$)) {
            subSet = new HashSet();
        } else {
            try {
                subSet = (Set) set.getClass().newInstance();
            } catch (IllegalAccessException e) {
                subSet = new HashSet();
            } catch (InstantiationException e2) {
                subSet = new HashSet();
            }
        }
        subSet.addAll(list);
        return subSet;
    }

    static Class class$(String x0) {
        try {
            return Class.forName(x0);
        } catch (ClassNotFoundException x1) {
            throw new NoClassDefFoundError(x1.getMessage());
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/list/SetUniqueList$SetListIterator.class */
    static class SetListIterator extends AbstractIteratorDecorator {
        protected final Set set;
        protected Object last;

        protected SetListIterator(Iterator it, Set set) {
            super(it);
            this.last = null;
            this.set = set;
        }

        @Override // org.apache.commons.collections.iterators.AbstractIteratorDecorator, java.util.Iterator
        public Object next() {
            this.last = super.next();
            return this.last;
        }

        @Override // org.apache.commons.collections.iterators.AbstractIteratorDecorator, java.util.Iterator
        public void remove() {
            super.remove();
            this.set.remove(this.last);
            this.last = null;
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/list/SetUniqueList$SetListListIterator.class */
    static class SetListListIterator extends AbstractListIteratorDecorator {
        protected final Set set;
        protected Object last;

        protected SetListListIterator(ListIterator it, Set set) {
            super(it);
            this.last = null;
            this.set = set;
        }

        @Override // org.apache.commons.collections.iterators.AbstractListIteratorDecorator, java.util.ListIterator, java.util.Iterator
        public Object next() {
            this.last = super.next();
            return this.last;
        }

        @Override // org.apache.commons.collections.iterators.AbstractListIteratorDecorator, java.util.ListIterator
        public Object previous() {
            this.last = super.previous();
            return this.last;
        }

        @Override // org.apache.commons.collections.iterators.AbstractListIteratorDecorator, java.util.ListIterator, java.util.Iterator
        public void remove() {
            super.remove();
            this.set.remove(this.last);
            this.last = null;
        }

        @Override // org.apache.commons.collections.iterators.AbstractListIteratorDecorator, java.util.ListIterator
        public void add(Object object) {
            if (!this.set.contains(object)) {
                super.add(object);
                this.set.add(object);
            }
        }

        @Override // org.apache.commons.collections.iterators.AbstractListIteratorDecorator, java.util.ListIterator
        public void set(Object object) {
            throw new UnsupportedOperationException("ListIterator does not support set");
        }
    }
}
