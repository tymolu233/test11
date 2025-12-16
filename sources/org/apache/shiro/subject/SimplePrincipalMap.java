package org.apache.shiro.subject;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.shiro.util.CollectionUtils;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/subject/SimplePrincipalMap.class */
public class SimplePrincipalMap implements PrincipalMap {
    private Map<String, Map<String, Object>> realmPrincipals;
    private Map<String, Object> combinedPrincipals;

    public SimplePrincipalMap() {
        this(null);
    }

    public SimplePrincipalMap(Map<String, Map<String, Object>> backingMap) {
        if (!CollectionUtils.isEmpty(backingMap)) {
            this.realmPrincipals = backingMap;
            for (Map<String, Object> principals : this.realmPrincipals.values()) {
                if (!CollectionUtils.isEmpty(principals)) {
                    ensureCombinedPrincipals().putAll(principals);
                }
            }
        }
    }

    @Override // java.util.Map
    public int size() {
        return CollectionUtils.size(this.combinedPrincipals);
    }

    protected Map<String, Object> ensureCombinedPrincipals() {
        if (this.combinedPrincipals == null) {
            this.combinedPrincipals = new HashMap();
        }
        return this.combinedPrincipals;
    }

    @Override // java.util.Map
    public boolean containsKey(Object o) {
        return this.combinedPrincipals != null && this.combinedPrincipals.containsKey(o);
    }

    @Override // java.util.Map
    public boolean containsValue(Object o) {
        return this.combinedPrincipals != null && this.combinedPrincipals.containsKey(o);
    }

    @Override // java.util.Map
    public Object get(Object o) {
        return Boolean.valueOf(this.combinedPrincipals != null && this.combinedPrincipals.containsKey(o));
    }

    @Override // java.util.Map
    public Object put(String s, Object o) {
        return ensureCombinedPrincipals().put(s, o);
    }

    @Override // java.util.Map
    public Object remove(Object o) {
        if (this.combinedPrincipals != null) {
            return this.combinedPrincipals.remove(o);
        }
        return null;
    }

    @Override // java.util.Map
    public void putAll(Map<? extends String, ? extends Object> map) {
        if (!CollectionUtils.isEmpty(map)) {
            ensureCombinedPrincipals().putAll(map);
        }
    }

    @Override // java.util.Map
    public Set<String> keySet() {
        if (CollectionUtils.isEmpty(this.combinedPrincipals)) {
            return Collections.emptySet();
        }
        return Collections.unmodifiableSet(this.combinedPrincipals.keySet());
    }

    @Override // java.util.Map
    public Collection<Object> values() {
        if (CollectionUtils.isEmpty(this.combinedPrincipals)) {
            return Collections.emptySet();
        }
        return Collections.unmodifiableCollection(this.combinedPrincipals.values());
    }

    @Override // java.util.Map
    public Set<Map.Entry<String, Object>> entrySet() {
        if (CollectionUtils.isEmpty(this.combinedPrincipals)) {
            return Collections.emptySet();
        }
        return Collections.unmodifiableSet(this.combinedPrincipals.entrySet());
    }

    @Override // java.util.Map
    public void clear() {
        this.realmPrincipals = null;
        this.combinedPrincipals = null;
    }

    @Override // org.apache.shiro.subject.PrincipalCollection
    public Object getPrimaryPrincipal() {
        if (CollectionUtils.isEmpty(this.combinedPrincipals)) {
            return null;
        }
        return this.combinedPrincipals.values().iterator().next();
    }

    @Override // org.apache.shiro.subject.PrincipalCollection
    public <T> T oneByType(Class<T> type) {
        if (CollectionUtils.isEmpty(this.combinedPrincipals)) {
            return null;
        }
        for (Object value : this.combinedPrincipals.values()) {
            if (type.isInstance(value)) {
                return type.cast(value);
            }
        }
        return null;
    }

    @Override // org.apache.shiro.subject.PrincipalCollection
    public <T> Collection<T> byType(Class<T> type) {
        if (CollectionUtils.isEmpty(this.combinedPrincipals)) {
            return Collections.emptySet();
        }
        Collection<T> instances = null;
        for (Object value : this.combinedPrincipals.values()) {
            if (type.isInstance(value)) {
                if (instances == null) {
                    instances = new ArrayList<>();
                }
                instances.add(type.cast(value));
            }
        }
        return instances != null ? instances : Collections.emptyList();
    }

    @Override // org.apache.shiro.subject.PrincipalCollection
    public List asList() {
        if (CollectionUtils.isEmpty(this.combinedPrincipals)) {
            return Collections.emptyList();
        }
        List<Object> list = new ArrayList<>(this.combinedPrincipals.size());
        list.addAll(this.combinedPrincipals.values());
        return list;
    }

    @Override // org.apache.shiro.subject.PrincipalCollection
    public Set asSet() {
        if (CollectionUtils.isEmpty(this.combinedPrincipals)) {
            return Collections.emptySet();
        }
        Set<Object> set = new HashSet<>(this.combinedPrincipals.size());
        set.addAll(this.combinedPrincipals.values());
        return set;
    }

    @Override // org.apache.shiro.subject.PrincipalCollection
    public Collection fromRealm(String realmName) {
        if (CollectionUtils.isEmpty(this.realmPrincipals)) {
            return Collections.emptySet();
        }
        Map<String, Object> principals = this.realmPrincipals.get(realmName);
        if (CollectionUtils.isEmpty(principals)) {
            return Collections.emptySet();
        }
        return Collections.unmodifiableCollection(principals.values());
    }

    @Override // org.apache.shiro.subject.PrincipalCollection
    public Set<String> getRealmNames() {
        if (CollectionUtils.isEmpty(this.realmPrincipals)) {
            return Collections.emptySet();
        }
        return Collections.unmodifiableSet(this.realmPrincipals.keySet());
    }

    @Override // org.apache.shiro.subject.PrincipalCollection
    public boolean isEmpty() {
        return CollectionUtils.isEmpty(this.combinedPrincipals);
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return asList().iterator();
    }

    @Override // org.apache.shiro.subject.PrincipalMap
    public Map<String, Object> getRealmPrincipals(String name) {
        Map<String, Object> principals;
        if (this.realmPrincipals == null || (principals = this.realmPrincipals.get(name)) == null) {
            return null;
        }
        return Collections.unmodifiableMap(principals);
    }

    @Override // org.apache.shiro.subject.PrincipalMap
    public Map<String, Object> setRealmPrincipals(String realmName, Map<String, Object> principals) {
        if (realmName == null) {
            throw new NullPointerException("realmName argument cannot be null.");
        }
        if (this.realmPrincipals == null) {
            if (!CollectionUtils.isEmpty(principals)) {
                this.realmPrincipals = new HashMap();
                return this.realmPrincipals.put(realmName, new HashMap(principals));
            }
            return null;
        }
        Map<String, Object> existingPrincipals = this.realmPrincipals.remove(realmName);
        if (!CollectionUtils.isEmpty(principals)) {
            this.realmPrincipals.put(realmName, new HashMap(principals));
        }
        return existingPrincipals;
    }

    @Override // org.apache.shiro.subject.PrincipalMap
    public Object setRealmPrincipal(String realmName, String principalName, Object principal) {
        if (realmName == null) {
            throw new NullPointerException("realmName argument cannot be null.");
        }
        if (principalName == null) {
            throw new NullPointerException("principalName argument cannot be null.");
        }
        if (principal == null) {
            return removeRealmPrincipal(realmName, principalName);
        }
        if (this.realmPrincipals == null) {
            this.realmPrincipals = new HashMap();
        }
        Map<String, Object> principals = this.realmPrincipals.get(realmName);
        if (principals == null) {
            principals = new HashMap();
            this.realmPrincipals.put(realmName, principals);
        }
        return principals.put(principalName, principal);
    }

    @Override // org.apache.shiro.subject.PrincipalMap
    public Object getRealmPrincipal(String realmName, String principalName) {
        Map<String, Object> principals;
        if (realmName == null) {
            throw new NullPointerException("realmName argument cannot be null.");
        }
        if (principalName == null) {
            throw new NullPointerException("principalName argument cannot be null.");
        }
        if (this.realmPrincipals != null && (principals = this.realmPrincipals.get(realmName)) != null) {
            return principals.get(principalName);
        }
        return null;
    }

    @Override // org.apache.shiro.subject.PrincipalMap
    public Object removeRealmPrincipal(String realmName, String principalName) {
        Map<String, Object> principals;
        if (realmName == null) {
            throw new NullPointerException("realmName argument cannot be null.");
        }
        if (principalName == null) {
            throw new NullPointerException("principalName argument cannot be null.");
        }
        if (this.realmPrincipals != null && (principals = this.realmPrincipals.get(realmName)) != null) {
            return principals.remove(principalName);
        }
        return null;
    }
}
