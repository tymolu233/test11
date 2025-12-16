package org.apache.shiro.config;

import org.apache.commons.configuration2.interpol.ConfigurationInterpolator;
import org.apache.commons.configuration2.interpol.ConstantLookup;
import org.apache.commons.configuration2.interpol.EnvironmentLookup;
import org.apache.commons.configuration2.interpol.SystemPropertiesLookup;

/* JADX WARN: Classes with same name are omitted:
  DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-config-ogdl-1.13.0.jar:org/apache/shiro/config/CommonsInterpolator.class
 */
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/config/CommonsInterpolator.class */
public class CommonsInterpolator implements Interpolator {
    private final ConfigurationInterpolator interpolator = new ConfigurationInterpolator();

    public CommonsInterpolator() {
        this.interpolator.registerLookup("const", new ConstantLookup());
        this.interpolator.addDefaultLookup(new SystemPropertiesLookup());
        this.interpolator.addDefaultLookup(new EnvironmentLookup());
    }

    @Override // org.apache.shiro.config.Interpolator
    public String interpolate(String value) {
        return (String) this.interpolator.interpolate(value);
    }

    public ConfigurationInterpolator getConfigurationInterpolator() {
        return this.interpolator;
    }
}
