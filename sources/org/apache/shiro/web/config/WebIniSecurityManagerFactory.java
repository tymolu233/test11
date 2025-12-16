package org.apache.shiro.web.config;

import java.util.Map;
import javax.servlet.Filter;
import org.apache.shiro.config.Ini;
import org.apache.shiro.config.IniSecurityManagerFactory;
import org.apache.shiro.mgt.SecurityManager;
import org.apache.shiro.web.filter.mgt.DefaultFilter;
import org.apache.shiro.web.mgt.DefaultWebSecurityManager;

@Deprecated
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-web-1.13.0.jar:org/apache/shiro/web/config/WebIniSecurityManagerFactory.class */
public class WebIniSecurityManagerFactory extends IniSecurityManagerFactory {
    public WebIniSecurityManagerFactory() {
    }

    public WebIniSecurityManagerFactory(Ini config) {
        super(config);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // org.apache.shiro.config.IniSecurityManagerFactory, org.apache.shiro.config.IniFactorySupport
    public SecurityManager createDefaultInstance() {
        return new DefaultWebSecurityManager();
    }

    @Override // org.apache.shiro.config.IniSecurityManagerFactory
    protected Map<String, ?> createDefaults(Ini ini, Ini.Section mainSection) {
        Map defaults = super.createDefaults(ini, mainSection);
        Map<String, Filter> defaultFilters = DefaultFilter.createInstanceMap(null);
        defaults.putAll(defaultFilters);
        return defaults;
    }
}
