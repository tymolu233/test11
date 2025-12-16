package org.apache.shiro.web.filter.mgt;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import org.apache.shiro.util.StringUtils;
import org.apache.shiro.web.servlet.ProxiedFilterChain;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-web-1.13.0.jar:org/apache/shiro/web/filter/mgt/SimpleNamedFilterList.class */
public class SimpleNamedFilterList implements NamedFilterList {
    private String name;
    private List<Filter> backingList;

    public SimpleNamedFilterList(String name) {
        this(name, new ArrayList());
    }

    public SimpleNamedFilterList(String name, List<Filter> backingList) {
        if (backingList == null) {
            throw new NullPointerException("backingList constructor argument cannot be null.");
        }
        this.backingList = backingList;
        setName(name);
    }

    protected void setName(String name) {
        if (!StringUtils.hasText(name)) {
            throw new IllegalArgumentException("Cannot specify a null or empty name.");
        }
        this.name = name;
    }

    @Override // org.apache.shiro.web.filter.mgt.NamedFilterList
    public String getName() {
        return this.name;
    }

    @Override // org.apache.shiro.web.filter.mgt.NamedFilterList
    public FilterChain proxy(FilterChain orig) {
        return new ProxiedFilterChain(orig, this);
    }

    @Override // java.util.List, java.util.Collection
    public boolean add(Filter filter) {
        return this.backingList.add(filter);
    }

    @Override // java.util.List
    public void add(int index, Filter filter) {
        this.backingList.add(index, filter);
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection<? extends Filter> c) {
        return this.backingList.addAll(c);
    }

    @Override // java.util.List
    public boolean addAll(int index, Collection<? extends Filter> c) {
        return this.backingList.addAll(index, c);
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        this.backingList.clear();
    }

    @Override // java.util.List, java.util.Collection
    public boolean contains(Object o) {
        return this.backingList.contains(o);
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(Collection<?> c) {
        return this.backingList.containsAll(c);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.List
    public Filter get(int index) {
        return this.backingList.get(index);
    }

    @Override // java.util.List
    public int indexOf(Object o) {
        return this.backingList.indexOf(o);
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return this.backingList.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator<Filter> iterator() {
        return this.backingList.iterator();
    }

    @Override // java.util.List
    public int lastIndexOf(Object o) {
        return this.backingList.lastIndexOf(o);
    }

    @Override // java.util.List
    public ListIterator<Filter> listIterator() {
        return this.backingList.listIterator();
    }

    @Override // java.util.List
    public ListIterator<Filter> listIterator(int index) {
        return this.backingList.listIterator(index);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.List
    public Filter remove(int index) {
        return this.backingList.remove(index);
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object o) {
        return this.backingList.remove(o);
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection<?> c) {
        return this.backingList.removeAll(c);
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(Collection<?> c) {
        return this.backingList.retainAll(c);
    }

    @Override // java.util.List
    public Filter set(int index, Filter filter) {
        return this.backingList.set(index, filter);
    }

    @Override // java.util.List, java.util.Collection
    public int size() {
        return this.backingList.size();
    }

    @Override // java.util.List
    public List<Filter> subList(int fromIndex, int toIndex) {
        return this.backingList.subList(fromIndex, toIndex);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return this.backingList.toArray();
    }

    @Override // java.util.List, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        return (T[]) this.backingList.toArray(tArr);
    }
}
