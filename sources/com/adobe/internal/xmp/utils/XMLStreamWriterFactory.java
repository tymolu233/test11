package com.adobe.internal.xmp.utils;

import com.adobe.internal.xmp.options.SerializeOptions;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.io.Writer;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/xmpcore-6.1.11.jar:com/adobe/internal/xmp/utils/XMLStreamWriterFactory.class */
public class XMLStreamWriterFactory {
    public static XMLStreamWriterImpl create(Writer writer, SerializeOptions options) {
        return new XMLStreamWriterImpl(writer, options);
    }

    public static XMLStreamWriterImpl create(OutputStream stream, SerializeOptions options) throws IOException {
        try {
            return create(new BufferedWriter(new OutputStreamWriter(stream, options.getEncoding()), 4096), options);
        } catch (UnsupportedEncodingException e) {
            throw new IOException("Unsupported encoding " + options.getEncoding());
        }
    }
}
