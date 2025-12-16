package org.apache.shiro.web.filter.mgt;

import java.util.List;
import javax.servlet.Filter;
import javax.servlet.FilterChain;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-web-1.13.0.jar:org/apache/shiro/web/filter/mgt/NamedFilterList.class */
public interface NamedFilterList extends List<Filter> {
    String getName();

    FilterChain proxy(FilterChain filterChain);
}
