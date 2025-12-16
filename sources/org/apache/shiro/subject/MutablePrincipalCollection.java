package org.apache.shiro.subject;

import java.util.Collection;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/subject/MutablePrincipalCollection.class */
public interface MutablePrincipalCollection extends PrincipalCollection {
    void add(Object obj, String str);

    void addAll(Collection collection, String str);

    void addAll(PrincipalCollection principalCollection);

    void clear();
}
