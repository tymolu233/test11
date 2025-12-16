package org.springframework.format;

import java.util.Locale;

@FunctionalInterface
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-context-5.3.23.jar:org/springframework/format/Printer.class */
public interface Printer<T> {
    String print(T object, Locale locale);
}
