package ch.qos.logback.core.joran.conditional;

import ch.qos.logback.core.spi.PropertyContainer;
import ch.qos.logback.core.util.OptionHelper;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/logback-core-1.2.11.jar:ch/qos/logback/core/joran/conditional/PropertyWrapperForScripts.class */
public class PropertyWrapperForScripts {
    PropertyContainer local;
    PropertyContainer context;

    public void setPropertyContainers(PropertyContainer local, PropertyContainer context) {
        this.local = local;
        this.context = context;
    }

    public boolean isNull(String k) {
        String val = OptionHelper.propertyLookup(k, this.local, this.context);
        return val == null;
    }

    public boolean isDefined(String k) {
        String val = OptionHelper.propertyLookup(k, this.local, this.context);
        return val != null;
    }

    /* renamed from: p */
    public String m0p(String k) {
        return property(k);
    }

    public String property(String k) {
        String val = OptionHelper.propertyLookup(k, this.local, this.context);
        if (val != null) {
            return val;
        }
        return "";
    }
}
