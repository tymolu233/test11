package org.apache.commons.collections.list;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import org.apache.commons.collections.Predicate;
import org.apache.commons.collections.collection.PredicatedCollection;
import org.apache.commons.collections.iterators.AbstractListIteratorDecorator;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/list/PredicatedList.class */
public class PredicatedList extends PredicatedCollection implements List {
    private static final long serialVersionUID = -5722039223898659102L;

    public static List decorate(List list, Predicate predicate) {
        return new PredicatedList(list, predicate);
    }

    protected PredicatedList(List list, Predicate predicate) {
        super(list, predicate);
    }

    protected List getList() {
        return (List) getCollection();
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
    public Object remove(int index) {
        return getList().remove(index);
    }

    @Override // java.util.List
    public void add(int index, Object object) {
        validate(object);
        getList().add(index, object);
    }

    @Override // java.util.List
    public boolean addAll(int index, Collection coll) {
        Iterator it = coll.iterator();
        while (it.hasNext()) {
            validate(it.next());
        }
        return getList().addAll(index, coll);
    }

    @Override // java.util.List
    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public ListIterator listIterator(int i) {
        return new PredicatedListIterator(this, getList().listIterator(i));
    }

    @Override // java.util.List
    public Object set(int index, Object object) {
        validate(object);
        return getList().set(index, object);
    }

    @Override // java.util.List
    public List subList(int fromIndex, int toIndex) {
        List sub = getList().subList(fromIndex, toIndex);
        return new PredicatedList(sub, this.predicate);
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/list/PredicatedList$PredicatedListIterator.class */
    protected class PredicatedListIterator extends AbstractListIteratorDecorator {
        private final PredicatedList this$0;

        protected PredicatedListIterator(PredicatedList predicatedList, ListIterator iterator) {
            super(iterator);
            this.this$0 = predicatedList;
        }

        @Override // org.apache.commons.collections.iterators.AbstractListIteratorDecorator, java.util.ListIterator
        public void add(Object object) {
            this.this$0.validate(object);
            this.iterator.add(object);
        }

        @Override // org.apache.commons.collections.iterators.AbstractListIteratorDecorator, java.util.ListIterator
        public void set(Object object) {
            this.this$0.validate(object);
            this.iterator.set(object);
        }
    }
}
