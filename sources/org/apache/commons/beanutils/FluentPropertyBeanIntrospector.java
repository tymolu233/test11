package org.apache.commons.beanutils;

import java.beans.IntrospectionException;
import java.beans.Introspector;
import java.beans.PropertyDescriptor;
import java.lang.reflect.Method;
import java.util.Locale;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-beanutils-1.9.4.jar:org/apache/commons/beanutils/FluentPropertyBeanIntrospector.class */
public class FluentPropertyBeanIntrospector implements BeanIntrospector {
    public static final String DEFAULT_WRITE_METHOD_PREFIX = "set";
    private final Log log;
    private final String writeMethodPrefix;

    public FluentPropertyBeanIntrospector(String writePrefix) {
        this.log = LogFactory.getLog(getClass());
        if (writePrefix == null) {
            throw new IllegalArgumentException("Prefix for write methods must not be null!");
        }
        this.writeMethodPrefix = writePrefix;
    }

    public FluentPropertyBeanIntrospector() {
        this("set");
    }

    public String getWriteMethodPrefix() {
        return this.writeMethodPrefix;
    }

    @Override // org.apache.commons.beanutils.BeanIntrospector
    public void introspect(IntrospectionContext icontext) throws SecurityException, IntrospectionException {
        for (Method m : icontext.getTargetClass().getMethods()) {
            if (m.getName().startsWith(getWriteMethodPrefix())) {
                String propertyName = propertyName(m);
                PropertyDescriptor pd = icontext.getPropertyDescriptor(propertyName);
                if (pd == null) {
                    try {
                        icontext.addPropertyDescriptor(createFluentPropertyDescritor(m, propertyName));
                    } catch (IntrospectionException e) {
                        this.log.info("Error when creating PropertyDescriptor for " + m + "! Ignoring this property.");
                        this.log.debug("Exception is:", e);
                    }
                } else if (pd.getWriteMethod() == null) {
                    pd.setWriteMethod(m);
                }
            }
        }
    }

    private String propertyName(Method m) {
        String methodName = m.getName().substring(getWriteMethodPrefix().length());
        return methodName.length() > 1 ? Introspector.decapitalize(methodName) : methodName.toLowerCase(Locale.ENGLISH);
    }

    private PropertyDescriptor createFluentPropertyDescritor(Method m, String propertyName) throws IntrospectionException {
        return new PropertyDescriptor(propertyName(m), (Method) null, m);
    }
}
