package org.apache.shiro.util;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.shiro.subject.PrincipalCollection;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/util/CollectionUtils.class */
public class CollectionUtils {
    public static <E> Set<E> asSet(E... elements) {
        if (elements == null || elements.length == 0) {
            return Collections.emptySet();
        }
        if (elements.length == 1) {
            return Collections.singleton(elements[0]);
        }
        LinkedHashSet<E> set = new LinkedHashSet<>(((elements.length * 4) / 3) + 1);
        Collections.addAll(set, elements);
        return set;
    }

    public static boolean isEmpty(Collection c) {
        return c == null || c.isEmpty();
    }

    public static boolean isEmpty(Map m) {
        return m == null || m.isEmpty();
    }

    public static int size(Collection c) {
        if (c != null) {
            return c.size();
        }
        return 0;
    }

    public static int size(Map m) {
        if (m != null) {
            return m.size();
        }
        return 0;
    }

    @Deprecated
    public static boolean isEmpty(PrincipalCollection principals) {
        return principals == null || principals.isEmpty();
    }

    public static <E> List<E> asList(E... elements) {
        if (elements == null || elements.length == 0) {
            return Collections.emptyList();
        }
        return Arrays.asList(elements);
    }

    static int computeListCapacity(int arraySize) {
        return (int) Math.min(5 + arraySize + (arraySize / 10), 2147483647L);
    }
}
