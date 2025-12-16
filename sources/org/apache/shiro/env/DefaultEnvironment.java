package org.apache.shiro.env;

import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.shiro.mgt.SecurityManager;
import org.apache.shiro.util.Destroyable;
import org.apache.shiro.util.LifecycleUtils;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/env/DefaultEnvironment.class */
public class DefaultEnvironment implements NamedObjectEnvironment, Destroyable {
    public static final String DEFAULT_SECURITY_MANAGER_KEY = "securityManager";
    protected final Map<String, Object> objects;
    private String securityManagerName;

    public DefaultEnvironment() {
        this(new ConcurrentHashMap());
    }

    public DefaultEnvironment(Map<String, ?> seed) {
        this.securityManagerName = "securityManager";
        if (seed == null) {
            throw new IllegalArgumentException("Backing map cannot be null.");
        }
        this.objects = seed;
    }

    @Override // org.apache.shiro.env.Environment
    public SecurityManager getSecurityManager() throws IllegalStateException {
        SecurityManager securityManager = lookupSecurityManager();
        if (securityManager == null) {
            throw new IllegalStateException("No SecurityManager found in Environment.  This is an invalid environment state.");
        }
        return securityManager;
    }

    public void setSecurityManager(SecurityManager securityManager) {
        if (securityManager == null) {
            throw new IllegalArgumentException("Null SecurityManager instances are not allowed.");
        }
        String name = getSecurityManagerName();
        setObject(name, securityManager);
    }

    protected SecurityManager lookupSecurityManager() {
        String name = getSecurityManagerName();
        return (SecurityManager) getObject(name, SecurityManager.class);
    }

    public String getSecurityManagerName() {
        return this.securityManagerName;
    }

    public void setSecurityManagerName(String securityManagerName) {
        this.securityManagerName = securityManagerName;
    }

    public Map<String, Object> getObjects() {
        return this.objects;
    }

    @Override // org.apache.shiro.env.NamedObjectEnvironment
    public <T> T getObject(String str, Class<T> cls) throws RequiredTypeException {
        if (str == null) {
            throw new NullPointerException("name parameter cannot be null.");
        }
        if (cls == null) {
            throw new NullPointerException("requiredType parameter cannot be null.");
        }
        T t = (T) this.objects.get(str);
        if (t == null) {
            return null;
        }
        if (!cls.isInstance(t)) {
            throw new RequiredTypeException("Object named '" + str + "' (of type [" + t.getClass().getName() + "]) is not of required type [" + cls.getName() + "].");
        }
        return t;
    }

    public void setObject(String name, Object instance) {
        if (name == null) {
            throw new NullPointerException("name parameter cannot be null.");
        }
        if (instance == null) {
            this.objects.remove(name);
        } else {
            this.objects.put(name, instance);
        }
    }

    @Override // org.apache.shiro.util.Destroyable
    public void destroy() throws Exception {
        LifecycleUtils.destroy((Collection) this.objects.values());
    }
}
