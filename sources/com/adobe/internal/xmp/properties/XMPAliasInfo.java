package com.adobe.internal.xmp.properties;

import com.adobe.internal.xmp.options.AliasOptions;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/xmpcore-6.1.11.jar:com/adobe/internal/xmp/properties/XMPAliasInfo.class */
public interface XMPAliasInfo {
    String getNamespace();

    String getPrefix();

    String getPropName();

    AliasOptions getAliasForm();
}
