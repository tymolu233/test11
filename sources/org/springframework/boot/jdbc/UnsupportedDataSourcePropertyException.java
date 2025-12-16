package org.springframework.boot.jdbc;

import java.util.function.Supplier;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-2.6.13.jar:org/springframework/boot/jdbc/UnsupportedDataSourcePropertyException.class */
public class UnsupportedDataSourcePropertyException extends RuntimeException {
    UnsupportedDataSourcePropertyException(String message) {
        super(message);
    }

    static void throwIf(boolean test, Supplier<String> message) {
        if (test) {
            throw new UnsupportedDataSourcePropertyException(message.get());
        }
    }
}
