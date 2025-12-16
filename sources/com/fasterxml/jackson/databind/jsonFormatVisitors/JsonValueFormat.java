package com.fasterxml.jackson.databind.jsonFormatVisitors;

import com.drew.metadata.mp4.Mp4BoxTypes;
import com.fasterxml.jackson.annotation.JsonValue;
import org.owasp.encoder.Encoders;
import org.thymeleaf.spring5.processor.SpringInputGeneralFieldTagProcessor;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/jackson-databind-2.13.4.2.jar:com/fasterxml/jackson/databind/jsonFormatVisitors/JsonValueFormat.class */
public enum JsonValueFormat {
    COLOR(SpringInputGeneralFieldTagProcessor.COLOR_INPUT_TYPE_ATTR_VALUE),
    DATE(SpringInputGeneralFieldTagProcessor.DATE_INPUT_TYPE_ATTR_VALUE),
    DATE_TIME("date-time"),
    EMAIL(SpringInputGeneralFieldTagProcessor.EMAIL_INPUT_TYPE_ATTR_VALUE),
    HOST_NAME("host-name"),
    IP_ADDRESS("ip-address"),
    IPV6("ipv6"),
    PHONE("phone"),
    REGEX("regex"),
    STYLE("style"),
    TIME(SpringInputGeneralFieldTagProcessor.TIME_INPUT_TYPE_ATTR_VALUE),
    URI(Encoders.URI),
    UTC_MILLISEC("utc-millisec"),
    UUID(Mp4BoxTypes.BOX_USER_DEFINED);

    private final String _desc;

    JsonValueFormat(String desc) {
        this._desc = desc;
    }

    @Override // java.lang.Enum
    @JsonValue
    public String toString() {
        return this._desc;
    }
}
