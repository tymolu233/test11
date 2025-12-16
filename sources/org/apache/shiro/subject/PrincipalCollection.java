package org.apache.shiro.subject;

import java.io.Serializable;
import java.util.Collection;
import java.util.List;
import java.util.Set;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/subject/PrincipalCollection.class */
public interface PrincipalCollection extends Iterable, Serializable {
    Object getPrimaryPrincipal();

    <T> T oneByType(Class<T> cls);

    <T> Collection<T> byType(Class<T> cls);

    List asList();

    Set asSet();

    Collection fromRealm(String str);

    Set<String> getRealmNames();

    boolean isEmpty();
}
