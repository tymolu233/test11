package org.apache.shiro.web.filter.mgt;

import javax.servlet.FilterChain;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-web-1.13.0.jar:org/apache/shiro/web/filter/mgt/FilterChainResolver.class */
public interface FilterChainResolver {
    FilterChain getChain(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain);
}
