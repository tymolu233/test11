package org.apache.shiro.web.config;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.servlet.Filter;
import javax.servlet.FilterConfig;
import org.apache.shiro.ShiroException;
import org.apache.shiro.config.Ini;
import org.apache.shiro.config.IniFactorySupport;
import org.apache.shiro.config.IniSecurityManagerFactory;
import org.apache.shiro.config.ReflectionBuilder;
import org.apache.shiro.util.CollectionUtils;
import org.apache.shiro.web.filter.mgt.DefaultFilter;
import org.apache.shiro.web.filter.mgt.FilterChainManager;
import org.apache.shiro.web.filter.mgt.FilterChainResolver;
import org.apache.shiro.web.filter.mgt.PathMatchingFilterChainResolver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-web-1.13.0.jar:org/apache/shiro/web/config/IniFilterChainResolverFactory.class */
public class IniFilterChainResolverFactory extends IniFactorySupport<FilterChainResolver> {
    public static final String FILTERS = "filters";
    public static final String URLS = "urls";
    private static final transient Logger log = LoggerFactory.getLogger((Class<?>) IniFilterChainResolverFactory.class);
    private FilterConfig filterConfig;
    private List<String> globalFilters;

    public IniFilterChainResolverFactory() {
        this.globalFilters = Collections.singletonList(DefaultFilter.invalidRequest.name());
    }

    public IniFilterChainResolverFactory(Ini ini) {
        super(ini);
        this.globalFilters = Collections.singletonList(DefaultFilter.invalidRequest.name());
    }

    public IniFilterChainResolverFactory(Ini ini, Map<String, ?> defaultBeans) {
        this(ini);
        setDefaults(defaultBeans);
    }

    public FilterConfig getFilterConfig() {
        return this.filterConfig;
    }

    public void setFilterConfig(FilterConfig filterConfig) {
        this.filterConfig = filterConfig;
    }

    public List<String> getGlobalFilters() {
        return this.globalFilters;
    }

    public void setGlobalFilters(List<String> globalFilters) {
        this.globalFilters = globalFilters;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // org.apache.shiro.config.IniFactorySupport
    public FilterChainResolver createInstance(Ini ini) throws ShiroException {
        FilterChainResolver filterChainResolver = createDefaultInstance();
        if (filterChainResolver instanceof PathMatchingFilterChainResolver) {
            PathMatchingFilterChainResolver resolver = (PathMatchingFilterChainResolver) filterChainResolver;
            FilterChainManager manager = resolver.getFilterChainManager();
            buildChains(manager, ini);
        }
        return filterChainResolver;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // org.apache.shiro.config.IniFactorySupport
    public FilterChainResolver createDefaultInstance() {
        FilterConfig filterConfig = getFilterConfig();
        if (filterConfig != null) {
            return new PathMatchingFilterChainResolver(filterConfig);
        }
        return new PathMatchingFilterChainResolver();
    }

    protected void buildChains(FilterChainManager manager, Ini ini) throws ShiroException {
        Ini.Section section = ini.getSection(FILTERS);
        if (!CollectionUtils.isEmpty(section)) {
            log.warn("The [{}] section has been deprecated and will be removed in a future release!  Please move all object configuration (filters and all other objects) to the [{}] section.", FILTERS, IniSecurityManagerFactory.MAIN_SECTION_NAME);
        }
        Map<String, Object> defaults = new LinkedHashMap<>();
        Map<String, Filter> defaultFilters = manager.getFilters();
        if (!CollectionUtils.isEmpty(defaultFilters)) {
            defaults.putAll(defaultFilters);
        }
        Map<String, ?> defaultBeans = getDefaults();
        if (!CollectionUtils.isEmpty(defaultBeans)) {
            defaults.putAll(defaultBeans);
        }
        Map<String, Filter> filters = getFilters(section, defaults);
        registerFilters(filters, manager);
        manager.setGlobalFilters(getGlobalFilters());
        createChains(ini.getSection(URLS), manager);
        manager.createDefaultChain("/**");
    }

    protected void registerFilters(Map<String, Filter> filters, FilterChainManager manager) {
        if (!CollectionUtils.isEmpty(filters)) {
            boolean init = getFilterConfig() != null;
            for (Map.Entry<String, Filter> entry : filters.entrySet()) {
                String name = entry.getKey();
                Filter filter = entry.getValue();
                manager.addFilter(name, filter, init);
            }
        }
    }

    protected Map<String, Filter> getFilters(Map<String, String> section, Map<String, ?> defaults) throws ShiroException {
        Map<String, Filter> filters = extractFilters(defaults);
        if (!CollectionUtils.isEmpty(section)) {
            ReflectionBuilder builder = new ReflectionBuilder(defaults);
            Map<String, ?> built = builder.buildObjects(section);
            Map<String, Filter> sectionFilters = extractFilters(built);
            if (CollectionUtils.isEmpty(filters)) {
                filters = sectionFilters;
            } else if (!CollectionUtils.isEmpty(sectionFilters)) {
                filters.putAll(sectionFilters);
            }
        }
        return filters;
    }

    private Map<String, Filter> extractFilters(Map<String, ?> objects) {
        if (CollectionUtils.isEmpty(objects)) {
            return null;
        }
        Map<String, Filter> filterMap = new LinkedHashMap<>();
        for (Map.Entry<String, ?> entry : objects.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Filter) {
                filterMap.put(key, (Filter) value);
            }
        }
        return filterMap;
    }

    protected void createChains(Map<String, String> urls, FilterChainManager manager) {
        if (CollectionUtils.isEmpty(urls)) {
            if (log.isDebugEnabled()) {
                log.debug("No urls to process.");
                return;
            }
            return;
        }
        if (log.isTraceEnabled()) {
            log.trace("Before url processing.");
        }
        for (Map.Entry<String, String> entry : urls.entrySet()) {
            String path = entry.getKey();
            String value = entry.getValue();
            manager.createChain(path, value);
        }
    }
}
