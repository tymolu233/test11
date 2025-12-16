package org.springframework.core.style;

import org.springframework.lang.Nullable;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-core-5.3.23.jar:org/springframework/core/style/ToStringStyler.class */
public interface ToStringStyler {
    void styleStart(StringBuilder buffer, Object obj);

    void styleEnd(StringBuilder buffer, Object obj);

    void styleField(StringBuilder buffer, String fieldName, @Nullable Object value);

    void styleValue(StringBuilder buffer, Object value);

    void styleFieldSeparator(StringBuilder buffer);
}
