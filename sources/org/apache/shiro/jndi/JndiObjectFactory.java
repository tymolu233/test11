package org.apache.shiro.jndi;

import javax.naming.NamingException;
import org.apache.shiro.util.Factory;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/jndi/JndiObjectFactory.class */
public class JndiObjectFactory<T> extends JndiLocator implements Factory<T> {
    private String resourceName;
    private Class<? extends T> requiredType;

    @Override // org.apache.shiro.util.Factory
    public T getInstance() {
        try {
            if (this.requiredType != null) {
                return this.requiredType.cast(lookup(this.resourceName, this.requiredType));
            }
            return (T) lookup(this.resourceName);
        } catch (NamingException e) {
            throw new IllegalStateException("Unable to look up " + (this.requiredType != null ? this.requiredType.getName() : "object") + " with jndi name '" + this.resourceName + "'.", e);
        }
    }

    public String getResourceName() {
        return this.resourceName;
    }

    public void setResourceName(String resourceName) {
        this.resourceName = resourceName;
    }

    public Class<? extends T> getRequiredType() {
        return this.requiredType;
    }

    public void setRequiredType(Class<? extends T> requiredType) {
        this.requiredType = requiredType;
    }
}
