package org.apache.commons.collections.list;

import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import org.apache.commons.collections.collection.AbstractCollectionDecorator;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/list/AbstractListDecorator.class */
public abstract class AbstractListDecorator extends AbstractCollectionDecorator implements List {
    protected AbstractListDecorator() {
    }

    protected AbstractListDecorator(List list) {
        super(list);
    }

    protected List getList() {
        return (List) getCollection();
    }

    @Override // java.util.List
    public void add(int index, Object object) {
        getList().add(index, object);
    }

    @Override // java.util.List
    public boolean addAll(int index, Collection coll) {
        return getList().addAll(index, coll);
    }

    @Override // java.util.List
    public Object get(int index) {
        return getList().get(index);
    }

    @Override // java.util.List
    public int indexOf(Object object) {
        return getList().indexOf(object);
    }

    @Override // java.util.List
    public int lastIndexOf(Object object) {
        return getList().lastIndexOf(object);
    }

    @Override // java.util.List
    public ListIterator listIterator() {
        return getList().listIterator();
    }

    @Override // java.util.List
    public ListIterator listIterator(int index) {
        return getList().listIterator(index);
    }

    @Override // java.util.List
    public Object remove(int index) {
        return getList().remove(index);
    }

    @Override // java.util.List
    public Object set(int index, Object object) {
        return getList().set(index, object);
    }

    @Override // java.util.List
    public List subList(int fromIndex, int toIndex) {
        return getList().subList(fromIndex, toIndex);
    }
}
