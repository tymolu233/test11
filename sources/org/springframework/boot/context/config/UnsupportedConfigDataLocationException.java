package org.springframework.boot.context.config;

import org.apache.pdfbox.contentstream.operator.OperatorName;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-2.6.13.jar:org/springframework/boot/context/config/UnsupportedConfigDataLocationException.class */
public class UnsupportedConfigDataLocationException extends ConfigDataException {
    private final ConfigDataLocation location;

    UnsupportedConfigDataLocationException(ConfigDataLocation location) {
        super("Unsupported config data location '" + location + OperatorName.SHOW_TEXT_LINE, null);
        this.location = location;
    }

    public ConfigDataLocation getLocation() {
        return this.location;
    }
}
