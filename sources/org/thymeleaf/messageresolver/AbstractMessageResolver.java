package org.thymeleaf.messageresolver;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/thymeleaf-3.0.15.RELEASE.jar:org/thymeleaf/messageresolver/AbstractMessageResolver.class */
public abstract class AbstractMessageResolver implements IMessageResolver {
    private static final Logger logger = LoggerFactory.getLogger((Class<?>) AbstractMessageResolver.class);
    private String name = getClass().getName();
    private Integer order = null;

    protected AbstractMessageResolver() {
    }

    @Override // org.thymeleaf.messageresolver.IMessageResolver
    public final String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override // org.thymeleaf.messageresolver.IMessageResolver
    public final Integer getOrder() {
        return this.order;
    }

    public void setOrder(Integer order) {
        this.order = order;
    }
}
