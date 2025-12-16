package org.apache.shiro.config.event;

import java.util.Map;

/* JADX WARN: Classes with same name are omitted:
  DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-config-ogdl-1.13.0.jar:org/apache/shiro/config/event/InstantiatedBeanEvent.class
 */
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/config/event/InstantiatedBeanEvent.class */
public class InstantiatedBeanEvent extends BeanEvent {
    public InstantiatedBeanEvent(String beanName, Object bean, Map<String, Object> beanContext) {
        super(beanName, bean, beanContext);
    }
}
