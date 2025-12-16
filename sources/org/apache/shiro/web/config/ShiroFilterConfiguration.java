package org.apache.shiro.web.config;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-web-1.13.0.jar:org/apache/shiro/web/config/ShiroFilterConfiguration.class */
public class ShiroFilterConfiguration {
    private boolean filterOncePerRequest = false;
    private boolean staticSecurityManagerEnabled = false;

    public boolean isFilterOncePerRequest() {
        return this.filterOncePerRequest;
    }

    public void setFilterOncePerRequest(boolean filterOncePerRequest) {
        this.filterOncePerRequest = filterOncePerRequest;
    }

    public boolean isStaticSecurityManagerEnabled() {
        return this.staticSecurityManagerEnabled;
    }

    public ShiroFilterConfiguration setStaticSecurityManagerEnabled(boolean staticSecurityManagerEnabled) {
        this.staticSecurityManagerEnabled = staticSecurityManagerEnabled;
        return this;
    }
}
