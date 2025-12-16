package org.apache.shiro.web.servlet;

import java.io.IOException;
import java.util.List;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-web-1.13.0.jar:org/apache/shiro/web/servlet/ProxiedFilterChain.class */
public class ProxiedFilterChain implements FilterChain {
    private static final Logger log = LoggerFactory.getLogger((Class<?>) ProxiedFilterChain.class);
    private FilterChain orig;
    private List<Filter> filters;
    private int index;

    public ProxiedFilterChain(FilterChain orig, List<Filter> filters) {
        this.index = 0;
        if (orig == null) {
            throw new NullPointerException("original FilterChain cannot be null.");
        }
        this.orig = orig;
        this.filters = filters;
        this.index = 0;
    }

    @Override // javax.servlet.FilterChain
    public void doFilter(ServletRequest request, ServletResponse response) throws ServletException, IOException {
        if (this.filters == null || this.filters.size() == this.index) {
            if (log.isTraceEnabled()) {
                log.trace("Invoking original filter chain.");
            }
            this.orig.doFilter(request, response);
        } else {
            if (log.isTraceEnabled()) {
                log.trace("Invoking wrapped filter at index [" + this.index + "]");
            }
            List<Filter> list = this.filters;
            int i = this.index;
            this.index = i + 1;
            list.get(i).doFilter(request, response, this);
        }
    }
}
