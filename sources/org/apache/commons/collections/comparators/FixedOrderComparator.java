package org.apache.commons.collections.comparators;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/comparators/FixedOrderComparator.class */
public class FixedOrderComparator implements Comparator {
    public static final int UNKNOWN_BEFORE = 0;
    public static final int UNKNOWN_AFTER = 1;
    public static final int UNKNOWN_THROW_EXCEPTION = 2;
    private final Map map = new HashMap();
    private int counter = 0;
    private boolean isLocked = false;
    private int unknownObjectBehavior = 2;

    public FixedOrderComparator() {
    }

    public FixedOrderComparator(Object[] items) {
        if (items == null) {
            throw new IllegalArgumentException("The list of items must not be null");
        }
        for (Object obj : items) {
            add(obj);
        }
    }

    public FixedOrderComparator(List items) {
        if (items == null) {
            throw new IllegalArgumentException("The list of items must not be null");
        }
        Iterator it = items.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public boolean isLocked() {
        return this.isLocked;
    }

    protected void checkLocked() {
        if (isLocked()) {
            throw new UnsupportedOperationException("Cannot modify a FixedOrderComparator after a comparison");
        }
    }

    public int getUnknownObjectBehavior() {
        return this.unknownObjectBehavior;
    }

    public void setUnknownObjectBehavior(int unknownObjectBehavior) {
        checkLocked();
        if (unknownObjectBehavior != 1 && unknownObjectBehavior != 0 && unknownObjectBehavior != 2) {
            throw new IllegalArgumentException("Unrecognised value for unknown behaviour flag");
        }
        this.unknownObjectBehavior = unknownObjectBehavior;
    }

    public boolean add(Object obj) {
        checkLocked();
        Map map = this.map;
        int i = this.counter;
        this.counter = i + 1;
        Object position = map.put(obj, new Integer(i));
        return position == null;
    }

    public boolean addAsEqual(Object existingObj, Object newObj) {
        checkLocked();
        Integer position = (Integer) this.map.get(existingObj);
        if (position == null) {
            throw new IllegalArgumentException(new StringBuffer().append(existingObj).append(" not known to ").append(this).toString());
        }
        Object result = this.map.put(newObj, position);
        return result == null;
    }

    @Override // java.util.Comparator
    public int compare(Object obj1, Object obj2) {
        this.isLocked = true;
        Integer position1 = (Integer) this.map.get(obj1);
        Integer position2 = (Integer) this.map.get(obj2);
        if (position1 == null || position2 == null) {
            switch (this.unknownObjectBehavior) {
                case 0:
                    if (position1 == null) {
                        return position2 == null ? 0 : -1;
                    }
                    return 1;
                case 1:
                    if (position1 == null) {
                        return position2 == null ? 0 : 1;
                    }
                    return -1;
                case 2:
                    Object unknownObj = position1 == null ? obj1 : obj2;
                    throw new IllegalArgumentException(new StringBuffer().append("Attempting to compare unknown object ").append(unknownObj).toString());
                default:
                    throw new UnsupportedOperationException(new StringBuffer().append("Unknown unknownObjectBehavior: ").append(this.unknownObjectBehavior).toString());
            }
        }
        return position1.compareTo(position2);
    }
}
