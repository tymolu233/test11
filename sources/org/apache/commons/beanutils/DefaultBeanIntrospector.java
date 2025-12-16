package org.apache.commons.beanutils;

import ch.qos.logback.core.joran.util.beans.BeanUtil;
import java.beans.BeanInfo;
import java.beans.IndexedPropertyDescriptor;
import java.beans.IntrospectionException;
import java.beans.Introspector;
import java.beans.PropertyDescriptor;
import java.lang.reflect.Method;
import java.util.List;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-beanutils-1.9.4.jar:org/apache/commons/beanutils/DefaultBeanIntrospector.class */
public class DefaultBeanIntrospector implements BeanIntrospector {
    public static final BeanIntrospector INSTANCE = new DefaultBeanIntrospector();
    private static final Class<?>[] EMPTY_CLASS_PARAMETERS = new Class[0];
    private static final Class<?>[] LIST_CLASS_PARAMETER = {List.class};
    private final Log log = LogFactory.getLog(getClass());

    private DefaultBeanIntrospector() {
    }

    @Override // org.apache.commons.beanutils.BeanIntrospector
    public void introspect(IntrospectionContext icontext) throws NoSuchMethodException, SecurityException {
        try {
            BeanInfo beanInfo = Introspector.getBeanInfo(icontext.getTargetClass());
            PropertyDescriptor[] descriptors = beanInfo.getPropertyDescriptors();
            if (descriptors == null) {
                descriptors = new PropertyDescriptor[0];
            }
            handleIndexedPropertyDescriptors(icontext.getTargetClass(), descriptors);
            icontext.addPropertyDescriptors(descriptors);
        } catch (IntrospectionException e) {
            this.log.error("Error when inspecting class " + icontext.getTargetClass(), e);
        }
    }

    private void handleIndexedPropertyDescriptors(Class<?> beanClass, PropertyDescriptor[] descriptors) throws NoSuchMethodException, SecurityException {
        for (PropertyDescriptor pd : descriptors) {
            if (pd instanceof IndexedPropertyDescriptor) {
                IndexedPropertyDescriptor descriptor = (IndexedPropertyDescriptor) pd;
                String propName = descriptor.getName().substring(0, 1).toUpperCase() + descriptor.getName().substring(1);
                if (descriptor.getReadMethod() == null) {
                    Method readMethod = MethodUtils.getMatchingAccessibleMethod(beanClass, descriptor.getIndexedReadMethod() != null ? descriptor.getIndexedReadMethod().getName() : BeanUtil.PREFIX_GETTER_GET + propName, EMPTY_CLASS_PARAMETERS);
                    if (readMethod != null) {
                        try {
                            descriptor.setReadMethod(readMethod);
                        } catch (Exception e) {
                            this.log.error("Error setting indexed property read method", e);
                        }
                    }
                }
                if (descriptor.getWriteMethod() == null) {
                    String methodName = descriptor.getIndexedWriteMethod() != null ? descriptor.getIndexedWriteMethod().getName() : "set" + propName;
                    Method writeMethod = MethodUtils.getMatchingAccessibleMethod(beanClass, methodName, LIST_CLASS_PARAMETER);
                    if (writeMethod == null) {
                        Method[] methods = beanClass.getMethods();
                        int length = methods.length;
                        int i = 0;
                        while (true) {
                            if (i >= length) {
                                break;
                            }
                            Method m = methods[i];
                            if (m.getName().equals(methodName)) {
                                Class<?>[] parameterTypes = m.getParameterTypes();
                                if (parameterTypes.length == 1 && List.class.isAssignableFrom(parameterTypes[0])) {
                                    writeMethod = m;
                                    break;
                                }
                            }
                            i++;
                        }
                    }
                    if (writeMethod != null) {
                        try {
                            descriptor.setWriteMethod(writeMethod);
                        } catch (Exception e2) {
                            this.log.error("Error setting indexed property write method", e2);
                        }
                    }
                }
            }
        }
    }
}
