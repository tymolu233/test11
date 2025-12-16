package org.apache.fontbox;

import java.io.IOException;
import org.apache.fontbox.encoding.Encoding;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/fontbox-2.0.30.jar:org/apache/fontbox/EncodedFont.class */
public interface EncodedFont {
    Encoding getEncoding() throws IOException;
}
