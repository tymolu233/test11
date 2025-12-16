package org.apache.commons.collections.iterators;

import java.util.ListIterator;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/iterators/ProxyListIterator.class */
public class ProxyListIterator implements ListIterator {
    private ListIterator iterator;

    public ProxyListIterator() {
    }

    public ProxyListIterator(ListIterator iterator) {
        this.iterator = iterator;
    }

    @Override // java.util.ListIterator
    public void add(Object o) {
        getListIterator().add(o);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public boolean hasNext() {
        return getListIterator().hasNext();
    }

    @Override // java.util.ListIterator
    public boolean hasPrevious() {
        return getListIterator().hasPrevious();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public Object next() {
        return getListIterator().next();
    }

    @Override // java.util.ListIterator
    public int nextIndex() {
        return getListIterator().nextIndex();
    }

    @Override // java.util.ListIterator
    public Object previous() {
        return getListIterator().previous();
    }

    @Override // java.util.ListIterator
    public int previousIndex() {
        return getListIterator().previousIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
        getListIterator().remove();
    }

    @Override // java.util.ListIterator
    public void set(Object o) {
        getListIterator().set(o);
    }

    public ListIterator getListIterator() {
        return this.iterator;
    }

    public void setListIterator(ListIterator iterator) {
        this.iterator = iterator;
    }
}
