package org.apache.commons.beanutils;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-beanutils-1.9.4.jar:org/apache/commons/beanutils/LazyDynaList.class */
public class LazyDynaList extends ArrayList<Object> {
    private DynaClass elementDynaClass;
    private transient WrapDynaClass wrapDynaClass;
    private Class<?> elementType;
    private Class<?> elementDynaBeanType;

    public LazyDynaList() {
    }

    public LazyDynaList(int capacity) {
        super(capacity);
    }

    public LazyDynaList(DynaClass elementDynaClass) {
        setElementDynaClass(elementDynaClass);
    }

    public LazyDynaList(Class<?> elementType) throws IllegalAccessException, InstantiationException {
        setElementType(elementType);
    }

    public LazyDynaList(Collection<?> collection) throws IllegalAccessException, InstantiationException {
        super(collection.size());
        addAll(collection);
    }

    public LazyDynaList(Object[] array) throws IllegalAccessException, InstantiationException {
        super(array.length);
        for (Object element : array) {
            add(element);
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public void add(int index, Object element) throws IllegalAccessException, InstantiationException {
        DynaBean dynaBean = transform(element);
        growList(index);
        super.add(index, dynaBean);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object element) throws IllegalAccessException, InstantiationException {
        DynaBean dynaBean = transform(element);
        return super.add(dynaBean);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<?> collection) throws IllegalAccessException, InstantiationException {
        if (collection == null || collection.size() == 0) {
            return false;
        }
        ensureCapacity(size() + collection.size());
        for (Object e : collection) {
            add(e);
        }
        return true;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public boolean addAll(int index, Collection<?> collection) throws IllegalAccessException, InstantiationException {
        if (collection == null || collection.size() == 0) {
            return false;
        }
        ensureCapacity((index > size() ? index : size()) + collection.size());
        if (size() == 0) {
            transform(collection.iterator().next());
        }
        growList(index);
        int currentIndex = index;
        for (Object e : collection) {
            int i = currentIndex;
            currentIndex++;
            add(i, e);
        }
        return true;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public Object get(int index) throws IllegalAccessException, InstantiationException {
        growList(index + 1);
        return super.get(index);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public Object set(int index, Object element) throws IllegalAccessException, InstantiationException {
        DynaBean dynaBean = transform(element);
        growList(index + 1);
        return super.set(index, dynaBean);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        if (size() == 0 && this.elementType == null) {
            return new LazyDynaBean[0];
        }
        Object[] array = (Object[]) Array.newInstance(this.elementType, size());
        for (int i = 0; i < size(); i++) {
            if (Map.class.isAssignableFrom(this.elementType)) {
                array[i] = ((LazyDynaMap) get(i)).getMap();
            } else if (DynaBean.class.isAssignableFrom(this.elementType)) {
                array[i] = get(i);
            } else {
                array[i] = ((WrapDynaBean) get(i)).getInstance();
            }
        }
        return array;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17, types: [java.lang.Object[]] */
    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public <T> T[] toArray(T[] tArr) throws IllegalAccessException, InstantiationException, ArrayIndexOutOfBoundsException, IllegalArgumentException {
        T[] tArr2;
        Object wrapDynaBean;
        Class<?> componentType = tArr.getClass().getComponentType();
        if (DynaBean.class.isAssignableFrom(componentType) || (size() == 0 && this.elementType == null)) {
            return (T[]) super.toArray(tArr);
        }
        if (componentType.isAssignableFrom(this.elementType)) {
            if (tArr.length >= size()) {
                tArr2 = tArr;
            } else {
                tArr2 = (Object[]) Array.newInstance(componentType, size());
            }
            for (int i = 0; i < size(); i++) {
                if (Map.class.isAssignableFrom(this.elementType)) {
                    wrapDynaBean = ((LazyDynaMap) get(i)).getMap();
                } else if (DynaBean.class.isAssignableFrom(this.elementType)) {
                    wrapDynaBean = get(i);
                } else {
                    wrapDynaBean = ((WrapDynaBean) get(i)).getInstance();
                }
                Array.set(tArr2, i, wrapDynaBean);
            }
            return tArr2;
        }
        throw new IllegalArgumentException("Invalid array type: " + componentType.getName() + " - not compatible with '" + this.elementType.getName());
    }

    public DynaBean[] toDynaBeanArray() {
        if (size() == 0 && this.elementDynaBeanType == null) {
            return new LazyDynaBean[0];
        }
        DynaBean[] array = (DynaBean[]) Array.newInstance(this.elementDynaBeanType, size());
        for (int i = 0; i < size(); i++) {
            array[i] = (DynaBean) get(i);
        }
        return array;
    }

    public void setElementType(Class<?> elementType) throws IllegalAccessException, InstantiationException {
        DynaBean dynaBean;
        if (elementType == null) {
            throw new IllegalArgumentException("Element Type is missing");
        }
        boolean changeType = (this.elementType == null || this.elementType.equals(elementType)) ? false : true;
        if (changeType && size() > 0) {
            throw new IllegalStateException("Element Type cannot be reset");
        }
        this.elementType = elementType;
        try {
            Object object = elementType.newInstance();
            if (Map.class.isAssignableFrom(elementType)) {
                dynaBean = createDynaBeanForMapProperty(object);
                this.elementDynaClass = dynaBean.getDynaClass();
            } else if (DynaBean.class.isAssignableFrom(elementType)) {
                dynaBean = (DynaBean) object;
                this.elementDynaClass = dynaBean.getDynaClass();
            } else {
                dynaBean = new WrapDynaBean(object);
                this.wrapDynaClass = (WrapDynaClass) dynaBean.getDynaClass();
            }
            this.elementDynaBeanType = dynaBean.getClass();
            if (WrapDynaBean.class.isAssignableFrom(this.elementDynaBeanType)) {
                this.elementType = ((WrapDynaBean) dynaBean).getInstance().getClass();
            } else if (LazyDynaMap.class.isAssignableFrom(this.elementDynaBeanType)) {
                this.elementType = ((LazyDynaMap) dynaBean).getMap().getClass();
            }
        } catch (Exception e) {
            throw new IllegalArgumentException("Error creating type: " + elementType.getName() + " - " + e);
        }
    }

    public void setElementDynaClass(DynaClass elementDynaClass) {
        if (elementDynaClass == null) {
            throw new IllegalArgumentException("Element DynaClass is missing");
        }
        if (size() > 0) {
            throw new IllegalStateException("Element DynaClass cannot be reset");
        }
        try {
            DynaBean dynaBean = elementDynaClass.newInstance();
            this.elementDynaBeanType = dynaBean.getClass();
            if (WrapDynaBean.class.isAssignableFrom(this.elementDynaBeanType)) {
                this.elementType = ((WrapDynaBean) dynaBean).getInstance().getClass();
                this.wrapDynaClass = (WrapDynaClass) elementDynaClass;
            } else if (LazyDynaMap.class.isAssignableFrom(this.elementDynaBeanType)) {
                this.elementType = ((LazyDynaMap) dynaBean).getMap().getClass();
                this.elementDynaClass = elementDynaClass;
            } else {
                this.elementType = dynaBean.getClass();
                this.elementDynaClass = elementDynaClass;
            }
        } catch (Exception e) {
            throw new IllegalArgumentException("Error creating DynaBean from " + elementDynaClass.getClass().getName() + " - " + e);
        }
    }

    private void growList(int requiredSize) throws IllegalAccessException, InstantiationException {
        if (requiredSize < size()) {
            return;
        }
        ensureCapacity(requiredSize + 1);
        for (int i = size(); i < requiredSize; i++) {
            DynaBean dynaBean = transform(null);
            super.add(dynaBean);
        }
    }

    private DynaBean transform(Object element) throws IllegalAccessException, InstantiationException {
        DynaBean dynaBean;
        Class<?> newDynaBeanType;
        if (element == null) {
            if (this.elementType == null) {
                setElementDynaClass(new LazyDynaClass());
            }
            if (getDynaClass() == null) {
                setElementType(this.elementType);
            }
            try {
                dynaBean = getDynaClass().newInstance();
                newDynaBeanType = dynaBean.getClass();
            } catch (Exception e) {
                throw new IllegalArgumentException("Error creating DynaBean: " + getDynaClass().getClass().getName() + " - " + e);
            }
        } else {
            element.getClass();
            if (Map.class.isAssignableFrom(element.getClass())) {
                dynaBean = createDynaBeanForMapProperty(element);
            } else if (DynaBean.class.isAssignableFrom(element.getClass())) {
                dynaBean = (DynaBean) element;
            } else {
                dynaBean = new WrapDynaBean(element);
            }
            newDynaBeanType = dynaBean.getClass();
        }
        Class<?> newElementType = dynaBean.getClass();
        if (WrapDynaBean.class.isAssignableFrom(newDynaBeanType)) {
            newElementType = ((WrapDynaBean) dynaBean).getInstance().getClass();
        } else if (LazyDynaMap.class.isAssignableFrom(newDynaBeanType)) {
            newElementType = ((LazyDynaMap) dynaBean).getMap().getClass();
        }
        if (this.elementType != null && !newElementType.equals(this.elementType)) {
            throw new IllegalArgumentException("Element Type " + newElementType + " doesn't match other elements " + this.elementType);
        }
        return dynaBean;
    }

    private LazyDynaMap createDynaBeanForMapProperty(Object value) {
        Map<String, Object> valueMap = (Map) value;
        return new LazyDynaMap(valueMap);
    }

    private DynaClass getDynaClass() {
        return this.elementDynaClass == null ? this.wrapDynaClass : this.elementDynaClass;
    }
}
