package org.apache.shiro.web.env;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import javax.servlet.ServletContext;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.apache.shiro.config.ConfigurationException;
import org.apache.shiro.config.Ini;
import org.apache.shiro.config.IniFactorySupport;
import org.apache.shiro.p006io.ResourceUtils;
import org.apache.shiro.util.CollectionUtils;
import org.apache.shiro.util.Destroyable;
import org.apache.shiro.util.Factory;
import org.apache.shiro.util.Initializable;
import org.apache.shiro.util.StringUtils;
import org.apache.shiro.web.config.IniFilterChainResolverFactory;
import org.apache.shiro.web.config.ShiroFilterConfiguration;
import org.apache.shiro.web.config.WebIniSecurityManagerFactory;
import org.apache.shiro.web.filter.mgt.FilterChainResolver;
import org.apache.shiro.web.mgt.WebSecurityManager;
import org.apache.shiro.web.util.WebUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-web-1.13.0.jar:org/apache/shiro/web/env/IniWebEnvironment.class */
public class IniWebEnvironment extends ResourceBasedWebEnvironment implements Initializable, Destroyable {
    public static final String DEFAULT_WEB_INI_RESOURCE_PATH = "/WEB-INF/shiro.ini";
    public static final String FILTER_CHAIN_RESOLVER_NAME = "filterChainResolver";
    public static final String SHIRO_FILTER_CONFIG_NAME = "shiroFilter";
    private static final Logger log = LoggerFactory.getLogger((Class<?>) IniWebEnvironment.class);
    private Ini ini;
    private WebIniSecurityManagerFactory factory = new WebIniSecurityManagerFactory();

    @Override // org.apache.shiro.util.Initializable
    public void init() {
        setIni(parseConfig());
        configure();
    }

    protected Ini parseConfig() throws ConfigurationException {
        Ini ini = getIni();
        String[] configLocations = getConfigLocations();
        if (log.isWarnEnabled() && !CollectionUtils.isEmpty(ini) && configLocations != null && configLocations.length > 0) {
            log.warn("Explicit INI instance has been provided, but configuration locations have also been specified.  The {} implementation does not currently support multiple Ini config, but this may be supported in the future. Only the INI instance will be used for configuration.", IniWebEnvironment.class.getName());
        }
        if (CollectionUtils.isEmpty(ini)) {
            log.debug("Checking any specified config locations.");
            ini = getSpecifiedIni(configLocations);
        }
        if (CollectionUtils.isEmpty(ini)) {
            log.debug("No INI instance or config locations specified.  Trying default config locations.");
            ini = getDefaultIni();
        }
        Ini ini2 = mergeIni(getFrameworkIni(), ini);
        if (CollectionUtils.isEmpty(ini2)) {
            throw new ConfigurationException("Shiro INI configuration was either not found or discovered to be empty/unconfigured.");
        }
        return ini2;
    }

    protected void configure() {
        this.objects.clear();
        WebSecurityManager securityManager = createWebSecurityManager();
        setWebSecurityManager(securityManager);
        ShiroFilterConfiguration filterConfiguration = createFilterConfiguration();
        setShiroFilterConfiguration(filterConfiguration);
        FilterChainResolver resolver = createFilterChainResolver();
        if (resolver != null) {
            setFilterChainResolver(resolver);
        }
    }

    protected Ini getFrameworkIni() {
        return null;
    }

    protected Ini getSpecifiedIni(String[] configLocations) throws ConfigurationException {
        Ini ini = null;
        if (configLocations != null && configLocations.length > 0) {
            if (configLocations.length > 1) {
                log.warn("More than one Shiro .ini config location has been specified.  Only the first will be used for configuration as the {} implementation does not currently support multiple files.  This may be supported in the future however.", IniWebEnvironment.class.getName());
            }
            ini = createIni(configLocations[0], true);
        }
        return ini;
    }

    protected Ini mergeIni(Ini ini1, Ini ini2) {
        if (ini1 == null) {
            return ini2;
        }
        if (ini2 == null) {
            return ini1;
        }
        Ini iniResult = new Ini(ini1);
        iniResult.merge(ini2);
        return iniResult;
    }

    protected Ini getDefaultIni() throws ConfigurationException {
        Ini ini = null;
        String[] configLocations = getDefaultConfigLocations();
        if (configLocations != null) {
            int length = configLocations.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                String location = configLocations[i];
                ini = createIni(location, false);
                if (CollectionUtils.isEmpty(ini)) {
                    i++;
                } else {
                    log.debug("Discovered non-empty INI configuration at location '{}'.  Using for configuration.", location);
                    break;
                }
            }
        }
        return ini;
    }

    protected Ini createIni(String configLocation, boolean required) throws ConfigurationException {
        Ini ini = null;
        if (configLocation != null) {
            ini = convertPathToIni(configLocation, required);
        }
        if (required && CollectionUtils.isEmpty(ini)) {
            String msg = "Required configuration location '" + configLocation + "' does not exist or did not contain any INI configuration.";
            throw new ConfigurationException(msg);
        }
        return ini;
    }

    protected ShiroFilterConfiguration createFilterConfiguration() {
        return (ShiroFilterConfiguration) this.objects.get(SHIRO_FILTER_CONFIG_NAME);
    }

    protected FilterChainResolver createFilterChainResolver() {
        FilterChainResolver resolver = null;
        Ini ini = getIni();
        if (!CollectionUtils.isEmpty(ini)) {
            Factory<FilterChainResolver> factory = (Factory) this.objects.get(FILTER_CHAIN_RESOLVER_NAME);
            if (factory instanceof IniFactorySupport) {
                IniFactorySupport iniFactory = (IniFactorySupport) factory;
                iniFactory.setIni(ini);
                iniFactory.setDefaults(this.objects);
            }
            resolver = factory.getInstance();
        }
        return resolver;
    }

    protected WebSecurityManager createWebSecurityManager() {
        Ini ini = getIni();
        if (!CollectionUtils.isEmpty(ini)) {
            this.factory.setIni(ini);
        }
        Map<String, Object> defaults = getDefaults();
        if (!CollectionUtils.isEmpty(defaults)) {
            this.factory.setDefaults(defaults);
        }
        WebSecurityManager wsm = (WebSecurityManager) this.factory.getInstance();
        Map<String, ?> beans = this.factory.getBeans();
        if (!CollectionUtils.isEmpty(beans)) {
            this.objects.putAll(beans);
        }
        return wsm;
    }

    protected String[] getDefaultConfigLocations() {
        return new String[]{"/WEB-INF/shiro.ini", IniFactorySupport.DEFAULT_INI_RESOURCE_PATH};
    }

    private Ini convertPathToIni(String path, boolean required) throws ConfigurationException {
        Ini ini = null;
        if (StringUtils.hasText(path)) {
            InputStream is = null;
            if (!ResourceUtils.hasResourcePrefix(path)) {
                is = getServletContextResourceStream(path);
            } else {
                try {
                    is = ResourceUtils.getInputStreamForPath(path);
                } catch (IOException e) {
                    if (required) {
                        throw new ConfigurationException(e);
                    }
                    if (log.isDebugEnabled()) {
                        log.debug("Unable to load optional path '" + path + "'.", (Throwable) e);
                    }
                }
            }
            if (is != null) {
                ini = new Ini();
                ini.load(is);
            } else if (required) {
                throw new ConfigurationException("Unable to load resource path '" + path + OperatorName.SHOW_TEXT_LINE);
            }
        }
        return ini;
    }

    private InputStream getServletContextResourceStream(String path) {
        InputStream is = null;
        String path2 = WebUtils.normalize(path);
        ServletContext sc = getServletContext();
        if (sc != null) {
            is = sc.getResourceAsStream(path2);
        }
        return is;
    }

    public Ini getIni() {
        return this.ini;
    }

    public void setIni(Ini ini) {
        this.ini = ini;
    }

    protected Map<String, Object> getDefaults() {
        Map<String, Object> defaults = new HashMap<>();
        defaults.put(FILTER_CHAIN_RESOLVER_NAME, new IniFilterChainResolverFactory());
        defaults.put(SHIRO_FILTER_CONFIG_NAME, new ShiroFilterConfiguration());
        return defaults;
    }

    protected WebIniSecurityManagerFactory getSecurityManagerFactory() {
        return this.factory;
    }

    protected void setSecurityManagerFactory(WebIniSecurityManagerFactory factory) {
        this.factory = factory;
    }
}
