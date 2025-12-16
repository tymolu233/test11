package org.apache.commons.beanutils.converters;

import java.util.Calendar;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-beanutils-1.9.4.jar:org/apache/commons/beanutils/converters/CalendarConverter.class */
public final class CalendarConverter extends DateTimeConverter {
    public CalendarConverter() {
    }

    public CalendarConverter(Object defaultValue) {
        super(defaultValue);
    }

    @Override // org.apache.commons.beanutils.converters.AbstractConverter
    protected Class<?> getDefaultType() {
        return Calendar.class;
    }
}
