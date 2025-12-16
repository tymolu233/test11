package org.apache.shiro.web.filter.mgt;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.apache.shiro.config.ConfigurationException;
import org.apache.shiro.util.CollectionUtils;
import org.apache.shiro.util.Nameable;
import org.apache.shiro.util.StringUtils;
import org.apache.shiro.web.filter.PathConfigProcessor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-web-1.13.0.jar:org/apache/shiro/web/filter/mgt/DefaultFilterChainManager.class */
public class DefaultFilterChainManager implements FilterChainManager {
    private static final transient Logger log = LoggerFactory.getLogger((Class<?>) DefaultFilterChainManager.class);
    private FilterConfig filterConfig;
    private Map<String, Filter> filters = new LinkedHashMap();
    private Map<String, NamedFilterList> filterChains = new LinkedHashMap();
    private List<String> globalFilterNames = new ArrayList();

    public DefaultFilterChainManager() {
        addDefaultFilters(false);
    }

    public DefaultFilterChainManager(FilterConfig filterConfig) {
        setFilterConfig(filterConfig);
        addDefaultFilters(true);
    }

    public FilterConfig getFilterConfig() {
        return this.filterConfig;
    }

    public void setFilterConfig(FilterConfig filterConfig) {
        this.filterConfig = filterConfig;
    }

    @Override // org.apache.shiro.web.filter.mgt.FilterChainManager
    public Map<String, Filter> getFilters() {
        return this.filters;
    }

    public void setFilters(Map<String, Filter> filters) {
        this.filters = filters;
    }

    public Map<String, NamedFilterList> getFilterChains() {
        return this.filterChains;
    }

    public void setFilterChains(Map<String, NamedFilterList> filterChains) {
        this.filterChains = filterChains;
    }

    public Filter getFilter(String name) {
        return this.filters.get(name);
    }

    @Override // org.apache.shiro.web.filter.mgt.FilterChainManager
    public void addFilter(String name, Filter filter) {
        addFilter(name, filter, false);
    }

    @Override // org.apache.shiro.web.filter.mgt.FilterChainManager
    public void addFilter(String name, Filter filter, boolean init) {
        addFilter(name, filter, init, true);
    }

    @Override // org.apache.shiro.web.filter.mgt.FilterChainManager
    public void createDefaultChain(String chainName) {
        if (!getChainNames().contains(chainName) && !CollectionUtils.isEmpty(this.globalFilterNames)) {
            this.globalFilterNames.stream().forEach(filterName -> {
                addToChain(chainName, filterName);
            });
        }
    }

    @Override // org.apache.shiro.web.filter.mgt.FilterChainManager
    public void createChain(String chainName, String chainDefinition) {
        if (!StringUtils.hasText(chainName)) {
            throw new NullPointerException("chainName cannot be null or empty.");
        }
        if (!StringUtils.hasText(chainDefinition)) {
            throw new NullPointerException("chainDefinition cannot be null or empty.");
        }
        if (log.isDebugEnabled()) {
            log.debug("Creating chain [" + chainName + "] with global filters " + this.globalFilterNames + " and from String definition [" + chainDefinition + "]");
        }
        if (!CollectionUtils.isEmpty(this.globalFilterNames)) {
            this.globalFilterNames.stream().forEach(filterName -> {
                addToChain(chainName, filterName);
            });
        }
        String[] filterTokens = splitChainDefinition(chainDefinition);
        for (String token : filterTokens) {
            String[] nameConfigPair = toNameConfigPair(token);
            addToChain(chainName, nameConfigPair[0], nameConfigPair[1]);
        }
    }

    protected String[] splitChainDefinition(String chainDefinition) {
        return StringUtils.split(chainDefinition, ',', '[', ']', true, true);
    }

    protected String[] toNameConfigPair(String token) throws ConfigurationException {
        String stripped;
        try {
            String[] pair = token.split("\\[", 2);
            String name = StringUtils.clean(pair[0]);
            if (name == null) {
                throw new IllegalArgumentException("Filter name not found for filter chain definition token: " + token);
            }
            String config = null;
            if (pair.length == 2) {
                String config2 = StringUtils.clean(pair[1]);
                config = StringUtils.clean(config2.substring(0, config2.length() - 1));
                if (config != null && config.startsWith(OperatorName.SHOW_TEXT_LINE_AND_SPACE) && config.endsWith(OperatorName.SHOW_TEXT_LINE_AND_SPACE) && (stripped = StringUtils.clean(config.substring(1, config.length() - 1))) != null && stripped.indexOf(34) == -1) {
                    config = stripped;
                }
            }
            return new String[]{name, config};
        } catch (Exception e) {
            String msg = "Unable to parse filter chain definition token: " + token;
            throw new ConfigurationException(msg, e);
        }
    }

    protected void addFilter(String name, Filter filter, boolean init, boolean overwrite) {
        Filter existing = getFilter(name);
        if (existing == null || overwrite) {
            if (filter instanceof Nameable) {
                ((Nameable) filter).setName(name);
            }
            if (init) {
                initFilter(filter);
            }
            this.filters.put(name, filter);
        }
    }

    @Override // org.apache.shiro.web.filter.mgt.FilterChainManager
    public void addToChain(String chainName, String filterName) {
        addToChain(chainName, filterName, null);
    }

    @Override // org.apache.shiro.web.filter.mgt.FilterChainManager
    public void addToChain(String chainName, String filterName, String chainSpecificFilterConfig) {
        if (!StringUtils.hasText(chainName)) {
            throw new IllegalArgumentException("chainName cannot be null or empty.");
        }
        Filter filter = getFilter(filterName);
        if (filter == null) {
            throw new IllegalArgumentException("There is no filter with name '" + filterName + "' to apply to chain [" + chainName + "] in the pool of available Filters.  Ensure a filter with that name/path has first been registered with the addFilter method(s).");
        }
        applyChainConfig(chainName, filter, chainSpecificFilterConfig);
        NamedFilterList chain = ensureChain(chainName);
        chain.add(filter);
    }

    @Override // org.apache.shiro.web.filter.mgt.FilterChainManager
    public void setGlobalFilters(List<String> globalFilterNames) throws ConfigurationException {
        if (!CollectionUtils.isEmpty(globalFilterNames)) {
            for (String filterName : globalFilterNames) {
                Filter filter = this.filters.get(filterName);
                if (filter == null) {
                    throw new ConfigurationException("There is no filter with name '" + filterName + "' to apply to the global filters in the pool of available Filters.  Ensure a filter with that name/path has first been registered with the addFilter method(s).");
                }
                this.globalFilterNames.add(filterName);
            }
        }
    }

    protected void applyChainConfig(String chainName, Filter filter, String chainSpecificFilterConfig) {
        if (log.isDebugEnabled()) {
            log.debug("Attempting to apply path [" + chainName + "] to filter [" + filter + "] with config [" + chainSpecificFilterConfig + "]");
        }
        if (filter instanceof PathConfigProcessor) {
            ((PathConfigProcessor) filter).processPathConfig(chainName, chainSpecificFilterConfig);
        } else if (StringUtils.hasText(chainSpecificFilterConfig)) {
            String msg = "chainSpecificFilterConfig was specified, but the underlying Filter instance is not an 'instanceof' " + PathConfigProcessor.class.getName() + ".  This is required if the filter is to accept chain-specific configuration.";
            throw new ConfigurationException(msg);
        }
    }

    protected NamedFilterList ensureChain(String chainName) {
        NamedFilterList chain = getChain(chainName);
        if (chain == null) {
            chain = new SimpleNamedFilterList(chainName);
            this.filterChains.put(chainName, chain);
        }
        return chain;
    }

    @Override // org.apache.shiro.web.filter.mgt.FilterChainManager
    public NamedFilterList getChain(String chainName) {
        return this.filterChains.get(chainName);
    }

    @Override // org.apache.shiro.web.filter.mgt.FilterChainManager
    public boolean hasChains() {
        return !CollectionUtils.isEmpty(this.filterChains);
    }

    @Override // org.apache.shiro.web.filter.mgt.FilterChainManager
    public Set<String> getChainNames() {
        return this.filterChains != null ? this.filterChains.keySet() : Collections.EMPTY_SET;
    }

    @Override // org.apache.shiro.web.filter.mgt.FilterChainManager
    public FilterChain proxy(FilterChain original, String chainName) {
        NamedFilterList configured = getChain(chainName);
        if (configured == null) {
            String msg = "There is no configured chain under the name/key [" + chainName + "].";
            throw new IllegalArgumentException(msg);
        }
        return configured.proxy(original);
    }

    protected void initFilter(Filter filter) {
        FilterConfig filterConfig = getFilterConfig();
        if (filterConfig == null) {
            throw new IllegalStateException("FilterConfig attribute has not been set.  This must occur before filter initialization can occur.");
        }
        try {
            filter.init(filterConfig);
        } catch (ServletException e) {
            throw new ConfigurationException(e);
        }
    }

    protected void addDefaultFilters(boolean init) {
        for (DefaultFilter defaultFilter : DefaultFilter.values()) {
            addFilter(defaultFilter.name(), defaultFilter.newInstance(), init, false);
        }
    }
}
