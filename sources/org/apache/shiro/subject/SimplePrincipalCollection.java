package org.apache.shiro.subject;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.shiro.util.CollectionUtils;
import org.apache.shiro.util.StringUtils;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/subject/SimplePrincipalCollection.class */
public class SimplePrincipalCollection implements MutablePrincipalCollection {
    private static final long serialVersionUID = -6305224034025797558L;
    private Map<String, Set> realmPrincipals;
    private transient String cachedToString;

    public SimplePrincipalCollection() {
    }

    public SimplePrincipalCollection(Object principal, String realmName) {
        if (principal instanceof Collection) {
            addAll((Collection) principal, realmName);
        } else {
            add(principal, realmName);
        }
    }

    public SimplePrincipalCollection(Collection principals, String realmName) {
        addAll(principals, realmName);
    }

    public SimplePrincipalCollection(PrincipalCollection principals) {
        addAll(principals);
    }

    protected Collection getPrincipalsLazy(String realmName) {
        if (this.realmPrincipals == null) {
            this.realmPrincipals = new LinkedHashMap();
        }
        Set principals = this.realmPrincipals.get(realmName);
        if (principals == null) {
            principals = new LinkedHashSet();
            this.realmPrincipals.put(realmName, principals);
        }
        return principals;
    }

    @Override // org.apache.shiro.subject.PrincipalCollection
    public Object getPrimaryPrincipal() {
        if (isEmpty()) {
            return null;
        }
        return iterator().next();
    }

    @Override // org.apache.shiro.subject.MutablePrincipalCollection
    public void add(Object principal, String realmName) {
        if (realmName == null) {
            throw new NullPointerException("realmName argument cannot be null.");
        }
        if (principal == null) {
            throw new NullPointerException("principal argument cannot be null.");
        }
        this.cachedToString = null;
        getPrincipalsLazy(realmName).add(principal);
    }

    @Override // org.apache.shiro.subject.MutablePrincipalCollection
    public void addAll(Collection principals, String realmName) {
        if (realmName == null) {
            throw new NullPointerException("realmName argument cannot be null.");
        }
        if (principals == null) {
            throw new NullPointerException("principals argument cannot be null.");
        }
        if (principals.isEmpty()) {
            throw new IllegalArgumentException("principals argument cannot be an empty collection.");
        }
        this.cachedToString = null;
        getPrincipalsLazy(realmName).addAll(principals);
    }

    @Override // org.apache.shiro.subject.MutablePrincipalCollection
    public void addAll(PrincipalCollection principals) {
        if (principals.getRealmNames() != null) {
            for (String realmName : principals.getRealmNames()) {
                for (Object principal : principals.fromRealm(realmName)) {
                    add(principal, realmName);
                }
            }
        }
    }

    @Override // org.apache.shiro.subject.PrincipalCollection
    public <T> T oneByType(Class<T> cls) {
        if (this.realmPrincipals == null || this.realmPrincipals.isEmpty()) {
            return null;
        }
        Iterator<Set> it = this.realmPrincipals.values().iterator();
        while (it.hasNext()) {
            for (T t : it.next()) {
                if (cls.isAssignableFrom(t.getClass())) {
                    return t;
                }
            }
        }
        return null;
    }

    @Override // org.apache.shiro.subject.PrincipalCollection
    public <T> Collection<T> byType(Class<T> type) {
        if (this.realmPrincipals == null || this.realmPrincipals.isEmpty()) {
            return Collections.EMPTY_SET;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Collection<Set> values = this.realmPrincipals.values();
        for (Set set : values) {
            for (Object o : set) {
                if (type.isAssignableFrom(o.getClass())) {
                    linkedHashSet.add(o);
                }
            }
        }
        if (linkedHashSet.isEmpty()) {
            return Collections.EMPTY_SET;
        }
        return Collections.unmodifiableSet(linkedHashSet);
    }

    @Override // org.apache.shiro.subject.PrincipalCollection
    public List asList() {
        Set all = asSet();
        if (all.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        return Collections.unmodifiableList(new ArrayList(all));
    }

    @Override // org.apache.shiro.subject.PrincipalCollection
    public Set asSet() {
        if (this.realmPrincipals == null || this.realmPrincipals.isEmpty()) {
            return Collections.EMPTY_SET;
        }
        Set aggregated = new LinkedHashSet();
        Collection<Set> values = this.realmPrincipals.values();
        for (Set set : values) {
            aggregated.addAll(set);
        }
        if (aggregated.isEmpty()) {
            return Collections.EMPTY_SET;
        }
        return Collections.unmodifiableSet(aggregated);
    }

    @Override // org.apache.shiro.subject.PrincipalCollection
    public Collection fromRealm(String realmName) {
        if (this.realmPrincipals == null || this.realmPrincipals.isEmpty()) {
            return Collections.EMPTY_SET;
        }
        Set principals = this.realmPrincipals.get(realmName);
        if (principals == null || principals.isEmpty()) {
            principals = Collections.EMPTY_SET;
        }
        return Collections.unmodifiableSet(principals);
    }

    @Override // org.apache.shiro.subject.PrincipalCollection
    public Set<String> getRealmNames() {
        if (this.realmPrincipals == null) {
            return null;
        }
        return this.realmPrincipals.keySet();
    }

    @Override // org.apache.shiro.subject.PrincipalCollection
    public boolean isEmpty() {
        return this.realmPrincipals == null || this.realmPrincipals.isEmpty();
    }

    @Override // org.apache.shiro.subject.MutablePrincipalCollection
    public void clear() {
        this.cachedToString = null;
        if (this.realmPrincipals != null) {
            this.realmPrincipals.clear();
            this.realmPrincipals = null;
        }
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return asSet().iterator();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof SimplePrincipalCollection) {
            SimplePrincipalCollection other = (SimplePrincipalCollection) o;
            return this.realmPrincipals != null ? this.realmPrincipals.equals(other.realmPrincipals) : other.realmPrincipals == null;
        }
        return false;
    }

    public int hashCode() {
        if (this.realmPrincipals != null && !this.realmPrincipals.isEmpty()) {
            return this.realmPrincipals.hashCode();
        }
        return super.hashCode();
    }

    public String toString() {
        if (this.cachedToString == null) {
            Set<Object> principals = asSet();
            if (!CollectionUtils.isEmpty(principals)) {
                this.cachedToString = StringUtils.toString(principals.toArray());
            } else {
                this.cachedToString = "empty";
            }
        }
        return this.cachedToString;
    }

    private void writeObject(ObjectOutputStream out) throws IOException {
        out.defaultWriteObject();
        boolean principalsExist = !CollectionUtils.isEmpty(this.realmPrincipals);
        out.writeBoolean(principalsExist);
        if (principalsExist) {
            out.writeObject(this.realmPrincipals);
        }
    }

    private void readObject(ObjectInputStream in) throws ClassNotFoundException, IOException {
        in.defaultReadObject();
        boolean principalsExist = in.readBoolean();
        if (principalsExist) {
            this.realmPrincipals = (Map) in.readObject();
        }
    }
}
