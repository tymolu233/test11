package org.apache.shiro.web.filter.mgt;

import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import org.apache.shiro.config.ConfigurationException;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-web-1.13.0.jar:org/apache/shiro/web/filter/mgt/FilterChainManager.class */
public interface FilterChainManager {
    Map<String, Filter> getFilters();

    NamedFilterList getChain(String str);

    boolean hasChains();

    Set<String> getChainNames();

    FilterChain proxy(FilterChain filterChain, String str);

    void addFilter(String str, Filter filter);

    void addFilter(String str, Filter filter, boolean z);

    void createChain(String str, String str2);

    void createDefaultChain(String str);

    void addToChain(String str, String str2);

    void addToChain(String str, String str2, String str3) throws ConfigurationException;

    void setGlobalFilters(List<String> list) throws ConfigurationException;
}
