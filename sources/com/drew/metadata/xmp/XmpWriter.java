package com.drew.metadata.xmp;

import com.adobe.internal.xmp.XMPException;
import com.adobe.internal.xmp.XMPMeta;
import com.adobe.internal.xmp.XMPMetaFactory;
import com.adobe.internal.xmp.options.SerializeOptions;
import com.drew.metadata.Metadata;
import java.io.OutputStream;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/xmp/XmpWriter.class */
public class XmpWriter {
    public static boolean write(OutputStream os, Metadata data) throws XMPException {
        XmpDirectory dir = (XmpDirectory) data.getFirstDirectoryOfType(XmpDirectory.class);
        if (dir == null) {
            return false;
        }
        XMPMeta meta = dir.getXMPMeta();
        SerializeOptions so = new SerializeOptions().setOmitPacketWrapper(true);
        XMPMetaFactory.serialize(meta, os, so);
        return true;
    }
}
