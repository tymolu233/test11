package org.apache.shiro.web.servlet;

import javax.servlet.FilterConfig;
import org.apache.shiro.util.Nameable;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-web-1.13.0.jar:org/apache/shiro/web/servlet/NameableFilter.class */
public abstract class NameableFilter extends AbstractFilter implements Nameable {
    private String name;

    protected String getName() {
        FilterConfig config;
        if (this.name == null && (config = getFilterConfig()) != null) {
            this.name = config.getFilterName();
        }
        return this.name;
    }

    @Override // org.apache.shiro.util.Nameable
    public void setName(String name) {
        this.name = name;
    }

    @Override // org.apache.shiro.web.servlet.ServletContextSupport
    protected StringBuilder toStringBuilder() {
        String name = getName();
        if (name == null) {
            return super.toStringBuilder();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(name);
        return sb;
    }
}
