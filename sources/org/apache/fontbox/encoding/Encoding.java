package org.apache.fontbox.encoding;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.thymeleaf.standard.processor.StandardSwitchTagProcessor;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/fontbox-2.0.30.jar:org/apache/fontbox/encoding/Encoding.class */
public abstract class Encoding {
    protected Map<Integer, String> codeToName = new HashMap(StandardSwitchTagProcessor.PRECEDENCE);
    protected Map<String, Integer> nameToCode = new HashMap(StandardSwitchTagProcessor.PRECEDENCE);

    protected void addCharacterEncoding(int code, String name) {
        this.codeToName.put(Integer.valueOf(code), name);
        this.nameToCode.put(name, Integer.valueOf(code));
    }

    public Integer getCode(String name) {
        return this.nameToCode.get(name);
    }

    public String getName(int code) {
        String name = this.codeToName.get(Integer.valueOf(code));
        if (name != null) {
            return name;
        }
        return ".notdef";
    }

    public Map<Integer, String> getCodeToNameMap() {
        return Collections.unmodifiableMap(this.codeToName);
    }
}
