package org.apache.shiro.web.env;

import javax.servlet.ServletContext;
import org.apache.shiro.env.DefaultEnvironment;
import org.apache.shiro.mgt.SecurityManager;
import org.apache.shiro.web.config.ShiroFilterConfiguration;
import org.apache.shiro.web.filter.mgt.FilterChainResolver;
import org.apache.shiro.web.mgt.WebSecurityManager;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-web-1.13.0.jar:org/apache/shiro/web/env/DefaultWebEnvironment.class */
public class DefaultWebEnvironment extends DefaultEnvironment implements MutableWebEnvironment {
    private static final String DEFAULT_FILTER_CHAIN_RESOLVER_NAME = "filterChainResolver";
    private static final String SHIRO_FILTER_CONFIG_NAME = "shiroFilter";
    private ServletContext servletContext;

    @Override // org.apache.shiro.web.env.WebEnvironment
    public FilterChainResolver getFilterChainResolver() {
        return (FilterChainResolver) getObject("filterChainResolver", FilterChainResolver.class);
    }

    @Override // org.apache.shiro.web.env.MutableWebEnvironment
    public void setFilterChainResolver(FilterChainResolver filterChainResolver) {
        setObject("filterChainResolver", filterChainResolver);
    }

    @Override // org.apache.shiro.env.DefaultEnvironment, org.apache.shiro.env.Environment
    public SecurityManager getSecurityManager() throws IllegalStateException {
        return getWebSecurityManager();
    }

    @Override // org.apache.shiro.env.DefaultEnvironment
    public void setSecurityManager(SecurityManager securityManager) {
        assertWebSecurityManager(securityManager);
        super.setSecurityManager(securityManager);
    }

    @Override // org.apache.shiro.web.env.WebEnvironment
    public WebSecurityManager getWebSecurityManager() throws IllegalStateException {
        SecurityManager sm = super.getSecurityManager();
        assertWebSecurityManager(sm);
        return (WebSecurityManager) sm;
    }

    @Override // org.apache.shiro.web.env.MutableWebEnvironment
    public void setWebSecurityManager(WebSecurityManager wsm) {
        super.setSecurityManager(wsm);
    }

    private void assertWebSecurityManager(SecurityManager sm) {
        if (!(sm instanceof WebSecurityManager)) {
            String msg = "SecurityManager instance must be a " + WebSecurityManager.class.getName() + " instance.";
            throw new IllegalStateException(msg);
        }
    }

    @Override // org.apache.shiro.web.env.WebEnvironment
    public ServletContext getServletContext() {
        return this.servletContext;
    }

    @Override // org.apache.shiro.web.env.MutableWebEnvironment
    public void setServletContext(ServletContext servletContext) {
        this.servletContext = servletContext;
    }

    @Override // org.apache.shiro.web.env.MutableWebEnvironment
    public void setShiroFilterConfiguration(ShiroFilterConfiguration filterConfiguration) {
        setObject("shiroFilter", filterConfiguration);
    }

    @Override // org.apache.shiro.web.env.WebEnvironment
    public ShiroFilterConfiguration getShiroFilterConfiguration() {
        ShiroFilterConfiguration config = (ShiroFilterConfiguration) getObject("shiroFilter", ShiroFilterConfiguration.class);
        if (config == null) {
            config = super.getShiroFilterConfiguration();
            setShiroFilterConfiguration(config);
        }
        return config;
    }
}
