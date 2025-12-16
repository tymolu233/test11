package com.drew.metadata.xmp;

import com.adobe.internal.xmp.XMPException;
import com.adobe.internal.xmp.XMPIterator;
import com.adobe.internal.xmp.XMPMeta;
import com.adobe.internal.xmp.impl.XMPMetaImpl;
import com.adobe.internal.xmp.options.IteratorOptions;
import com.adobe.internal.xmp.properties.XMPPropertyInfo;
import com.drew.lang.annotations.NotNull;
import com.drew.lang.annotations.Nullable;
import com.drew.metadata.Directory;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/xmp/XmpDirectory.class */
public class XmpDirectory extends Directory {
    public static final int TAG_XMP_VALUE_COUNT = 65535;

    @NotNull
    private static final HashMap<Integer, String> _tagNameMap = new HashMap<>();

    @Nullable
    private XMPMeta _xmpMeta;

    static {
        _tagNameMap.put(65535, "XMP Value Count");
    }

    public XmpDirectory() {
        setDescriptor(new XmpDescriptor(this));
    }

    @Override // com.drew.metadata.Directory
    @NotNull
    public String getName() {
        return "XMP";
    }

    @Override // com.drew.metadata.Directory
    @NotNull
    protected HashMap<Integer, String> getTagNameMap() {
        return _tagNameMap;
    }

    @NotNull
    public Map<String, String> getXmpProperties() {
        Map<String, String> propertyValueByPath = new HashMap<>();
        if (this._xmpMeta != null) {
            try {
                IteratorOptions options = new IteratorOptions().setJustLeafnodes(true);
                XMPIterator i = this._xmpMeta.iterator(options);
                while (i.hasNext()) {
                    XMPPropertyInfo prop = (XMPPropertyInfo) i.next();
                    String path = prop.getPath();
                    String value = prop.getValue();
                    if (path != null && value != null) {
                        propertyValueByPath.put(path, value);
                    }
                }
            } catch (XMPException e) {
            }
        }
        return Collections.unmodifiableMap(propertyValueByPath);
    }

    public void setXMPMeta(@NotNull XMPMeta xmpMeta) {
        this._xmpMeta = xmpMeta;
        try {
            int valueCount = 0;
            IteratorOptions options = new IteratorOptions().setJustLeafnodes(true);
            XMPIterator i = this._xmpMeta.iterator(options);
            while (i.hasNext()) {
                XMPPropertyInfo prop = (XMPPropertyInfo) i.next();
                if (prop.getPath() != null) {
                    valueCount++;
                }
            }
            setInt(65535, valueCount);
        } catch (XMPException e) {
        }
    }

    @NotNull
    public XMPMeta getXMPMeta() {
        if (this._xmpMeta == null) {
            this._xmpMeta = new XMPMetaImpl();
        }
        return this._xmpMeta;
    }
}
