package org.apache.shiro.realm.text;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Enumeration;
import java.util.Properties;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.apache.shiro.ShiroException;
import org.apache.shiro.p006io.ResourceUtils;
import org.apache.shiro.util.Destroyable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/realm/text/PropertiesRealm.class */
public class PropertiesRealm extends TextConfigurationRealm implements Destroyable, Runnable {
    private static final int DEFAULT_RELOAD_INTERVAL_SECONDS = 10;
    private static final String USERNAME_PREFIX = "user.";
    private static final String ROLENAME_PREFIX = "role.";
    private static final String DEFAULT_RESOURCE_PATH = "classpath:shiro-users.properties";
    private static final Logger log = LoggerFactory.getLogger((Class<?>) PropertiesRealm.class);
    protected long fileLastModified;
    protected ExecutorService scheduler = null;
    protected boolean useXmlFormat = false;
    protected String resourcePath = DEFAULT_RESOURCE_PATH;
    protected int reloadIntervalSeconds = 10;

    public void setUseXmlFormat(boolean useXmlFormat) {
        this.useXmlFormat = useXmlFormat;
    }

    public void setResourcePath(String resourcePath) {
        this.resourcePath = resourcePath;
    }

    public void setReloadIntervalSeconds(int reloadIntervalSeconds) {
        this.reloadIntervalSeconds = reloadIntervalSeconds;
    }

    @Override // org.apache.shiro.realm.text.TextConfigurationRealm, org.apache.shiro.realm.AuthorizingRealm, org.apache.shiro.realm.AuthenticatingRealm
    public void onInit() throws IOException {
        super.onInit();
        afterRoleCacheSet();
    }

    protected void afterRoleCacheSet() throws IOException {
        loadProperties();
        if (this.resourcePath.startsWith("file:") && this.scheduler == null) {
            startReloadThread();
        }
    }

    @Override // org.apache.shiro.util.Destroyable
    public void destroy() {
        try {
            if (this.scheduler != null) {
                this.scheduler.shutdown();
            }
        } catch (Exception e) {
            if (log.isInfoEnabled()) {
                log.info("Unable to cleanly shutdown Scheduler.  Ignoring (shutting down)...", (Throwable) e);
            }
        } finally {
            this.scheduler = null;
        }
    }

    protected void startReloadThread() {
        if (this.reloadIntervalSeconds > 0) {
            this.scheduler = Executors.newSingleThreadScheduledExecutor();
            ((ScheduledExecutorService) this.scheduler).scheduleAtFixedRate(this, this.reloadIntervalSeconds, this.reloadIntervalSeconds, TimeUnit.SECONDS);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            reloadPropertiesIfNecessary();
        } catch (Exception e) {
            if (log.isErrorEnabled()) {
                log.error("Error while reloading property files for realm.", (Throwable) e);
            }
        }
    }

    private void loadProperties() throws IOException {
        if (this.resourcePath == null || this.resourcePath.length() == 0) {
            throw new IllegalStateException("The resourcePath property is not set.  It must be set prior to this realm being initialized.");
        }
        if (log.isDebugEnabled()) {
            log.debug("Loading user security information from file [" + this.resourcePath + "]...");
        }
        Properties properties = loadProperties(this.resourcePath);
        createRealmEntitiesFromProperties(properties);
    }

    private Properties loadProperties(String resourcePath) throws IOException {
        Properties props = new Properties();
        InputStream is = null;
        try {
            try {
                if (log.isDebugEnabled()) {
                    log.debug("Opening input stream for path [" + resourcePath + "]...");
                }
                is = ResourceUtils.getInputStreamForPath(resourcePath);
                if (this.useXmlFormat) {
                    if (log.isDebugEnabled()) {
                        log.debug("Loading properties from path [" + resourcePath + "] in XML format...");
                    }
                    props.loadFromXML(is);
                } else {
                    if (log.isDebugEnabled()) {
                        log.debug("Loading properties from path [" + resourcePath + "]...");
                    }
                    props.load(is);
                }
                return props;
            } catch (IOException e) {
                throw new ShiroException("Error reading properties path [" + resourcePath + "].  Initializing of the realm from this file failed.", e);
            }
        } finally {
            ResourceUtils.close(is);
        }
    }

    private void reloadPropertiesIfNecessary() {
        if (isSourceModified()) {
            restart();
        }
    }

    private boolean isSourceModified() {
        return this.resourcePath.startsWith("file:") && isFileModified();
    }

    private boolean isFileModified() {
        String fileNameWithoutPrefix = this.resourcePath.substring(this.resourcePath.indexOf(":") + 1);
        File propertyFile = new File(fileNameWithoutPrefix);
        long currentLastModified = propertyFile.lastModified();
        if (currentLastModified > this.fileLastModified) {
            this.fileLastModified = currentLastModified;
            return true;
        }
        return false;
    }

    private void restart() {
        if (this.resourcePath == null || this.resourcePath.length() == 0) {
            throw new IllegalStateException("The resourcePath property is not set.  It must be set prior to this realm being initialized.");
        }
        if (log.isDebugEnabled()) {
            log.debug("Loading user security information from file [" + this.resourcePath + "]...");
        }
        try {
            destroy();
        } catch (Exception e) {
        }
        init();
    }

    private void createRealmEntitiesFromProperties(Properties properties) {
        StringBuilder userDefs = new StringBuilder();
        StringBuilder roleDefs = new StringBuilder();
        Enumeration<?> enumerationPropertyNames = properties.propertyNames();
        while (enumerationPropertyNames.hasMoreElements()) {
            String key = ((String) enumerationPropertyNames.nextElement()).trim();
            String value = properties.getProperty(key).trim();
            if (log.isTraceEnabled()) {
                log.trace("Processing properties line - key: [" + key + "], value: [" + value + "].");
            }
            if (isUsername(key)) {
                String username = getUsername(key);
                userDefs.append(username).append(" = ").append(value).append("\n");
            } else if (isRolename(key)) {
                String rolename = getRolename(key);
                roleDefs.append(rolename).append(" = ").append(value).append("\n");
            } else {
                throw new IllegalStateException("Encountered unexpected key/value pair.  All keys must be prefixed with either 'user.' or 'role.'.");
            }
        }
        setUserDefinitions(userDefs.toString());
        setRoleDefinitions(roleDefs.toString());
        processDefinitions();
    }

    protected String getName(String key, String prefix) {
        return key.substring(prefix.length(), key.length());
    }

    protected boolean isUsername(String key) {
        return key != null && key.startsWith(USERNAME_PREFIX);
    }

    protected boolean isRolename(String key) {
        return key != null && key.startsWith(ROLENAME_PREFIX);
    }

    protected String getUsername(String key) {
        return getName(key, USERNAME_PREFIX);
    }

    protected String getRolename(String key) {
        return getName(key, ROLENAME_PREFIX);
    }
}
