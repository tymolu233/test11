package org.springframework.boot.autoconfigure.influx;

import org.influxdb.InfluxDB;

@FunctionalInterface
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-autoconfigure-2.6.13.jar:org/springframework/boot/autoconfigure/influx/InfluxDbCustomizer.class */
public interface InfluxDbCustomizer {
    void customize(InfluxDB influxDb);
}
