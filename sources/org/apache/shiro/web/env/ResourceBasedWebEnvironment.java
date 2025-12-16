package org.apache.shiro.web.env;

import org.apache.shiro.config.ResourceConfigurable;
import org.apache.shiro.util.StringUtils;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-web-1.13.0.jar:org/apache/shiro/web/env/ResourceBasedWebEnvironment.class */
public abstract class ResourceBasedWebEnvironment extends DefaultWebEnvironment implements ResourceConfigurable {
    private String[] configLocations;

    public String[] getConfigLocations() {
        return this.configLocations;
    }

    @Override // org.apache.shiro.config.ResourceConfigurable
    public void setConfigLocations(String locations) {
        if (!StringUtils.hasText(locations)) {
            throw new IllegalArgumentException("Null/empty locations argument not allowed.");
        }
        String[] arr = StringUtils.split(locations);
        setConfigLocations(arr);
    }

    @Override // org.apache.shiro.config.ResourceConfigurable
    public void setConfigLocations(String[] configLocations) {
        this.configLocations = configLocations;
    }
}
