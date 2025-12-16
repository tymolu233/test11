package org.apache.shiro.web.env;

import javax.servlet.ServletContext;
import org.apache.shiro.env.Environment;
import org.apache.shiro.web.config.ShiroFilterConfiguration;
import org.apache.shiro.web.filter.mgt.FilterChainResolver;
import org.apache.shiro.web.mgt.WebSecurityManager;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-web-1.13.0.jar:org/apache/shiro/web/env/WebEnvironment.class */
public interface WebEnvironment extends Environment {
    FilterChainResolver getFilterChainResolver();

    ServletContext getServletContext();

    WebSecurityManager getWebSecurityManager();

    default ShiroFilterConfiguration getShiroFilterConfiguration() {
        return new ShiroFilterConfiguration();
    }
}
