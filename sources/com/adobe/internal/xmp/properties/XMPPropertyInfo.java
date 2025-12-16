package com.adobe.internal.xmp.properties;

import com.adobe.internal.xmp.options.PropertyOptions;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/xmpcore-6.1.11.jar:com/adobe/internal/xmp/properties/XMPPropertyInfo.class */
public interface XMPPropertyInfo extends XMPProperty {
    String getNamespace();

    String getPath();

    @Override // com.adobe.internal.xmp.properties.XMPProperty
    String getValue();

    @Override // com.adobe.internal.xmp.properties.XMPProperty
    PropertyOptions getOptions();
}
