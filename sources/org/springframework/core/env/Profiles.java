package org.springframework.core.env;

import java.util.function.Predicate;

@FunctionalInterface
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-core-5.3.23.jar:org/springframework/core/env/Profiles.class */
public interface Profiles {
    boolean matches(Predicate<String> activeProfiles);

    /* renamed from: of */
    static Profiles m83of(String... profiles) {
        return ProfilesParser.parse(profiles);
    }
}
