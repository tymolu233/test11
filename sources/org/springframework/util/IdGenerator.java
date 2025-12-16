package org.springframework.util;

import java.util.UUID;

@FunctionalInterface
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-core-5.3.23.jar:org/springframework/util/IdGenerator.class */
public interface IdGenerator {
    UUID generateId();
}
