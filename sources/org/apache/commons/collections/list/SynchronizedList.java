package org.apache.commons.collections.list;

import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import org.apache.commons.collections.collection.SynchronizedCollection;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/list/SynchronizedList.class */
public class SynchronizedList extends SynchronizedCollection implements List {
    private static final long serialVersionUID = -1403835447328619437L;

    public static List decorate(List list) {
        return new SynchronizedList(list);
    }

    protected SynchronizedList(List list) {
        super(list);
    }

    protected SynchronizedList(List list, Object lock) {
        super(list, lock);
    }

    protected List getList() {
        return (List) this.collection;
    }

    @Override // java.util.List
    public void add(int index, Object object) {
        synchronized (this.lock) {
            getList().add(index, object);
        }
    }

    @Override // java.util.List
    public boolean addAll(int index, Collection coll) {
        boolean zAddAll;
        synchronized (this.lock) {
            zAddAll = getList().addAll(index, coll);
        }
        return zAddAll;
    }

    @Override // java.util.List
    public Object get(int index) {
        Object obj;
        synchronized (this.lock) {
            obj = getList().get(index);
        }
        return obj;
    }

    @Override // java.util.List
    public int indexOf(Object object) {
        int iIndexOf;
        synchronized (this.lock) {
            iIndexOf = getList().indexOf(object);
        }
        return iIndexOf;
    }

    @Override // java.util.List
    public int lastIndexOf(Object object) {
        int iLastIndexOf;
        synchronized (this.lock) {
            iLastIndexOf = getList().lastIndexOf(object);
        }
        return iLastIndexOf;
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
        Object objRemove;
        synchronized (this.lock) {
            objRemove = getList().remove(index);
        }
        return objRemove;
    }

    @Override // java.util.List
    public Object set(int index, Object object) {
        Object obj;
        synchronized (this.lock) {
            obj = getList().set(index, object);
        }
        return obj;
    }

    @Override // java.util.List
    public List subList(int fromIndex, int toIndex) {
        SynchronizedList synchronizedList;
        synchronized (this.lock) {
            List list = getList().subList(fromIndex, toIndex);
            synchronizedList = new SynchronizedList(list, this.lock);
        }
        return synchronizedList;
    }
}
