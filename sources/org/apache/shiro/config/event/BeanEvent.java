package org.apache.shiro.config.event;

import java.util.Map;
import org.apache.shiro.event.Event;

/* JADX WARN: Classes with same name are omitted:
  DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-config-ogdl-1.13.0.jar:org/apache/shiro/config/event/BeanEvent.class
 */
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/config/event/BeanEvent.class */
public abstract class BeanEvent extends Event {
    private String beanName;
    private Object bean;
    private final Map<String, Object> beanContext;

    public BeanEvent(String beanName, Object bean, Map<String, Object> beanContext) {
        super(bean);
        this.beanName = beanName;
        this.bean = bean;
        this.beanContext = beanContext;
    }

    public String getBeanName() {
        return this.beanName;
    }

    public Object getBean() {
        return this.bean;
    }

    public Map<String, Object> getBeanContext() {
        return this.beanContext;
    }
}
