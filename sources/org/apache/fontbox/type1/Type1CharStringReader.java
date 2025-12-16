package org.apache.fontbox.type1;

import java.io.IOException;
import org.apache.fontbox.cff.Type1CharString;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/fontbox-2.0.30.jar:org/apache/fontbox/type1/Type1CharStringReader.class */
public interface Type1CharStringReader {
    Type1CharString getType1CharString(String str) throws IOException;
}
