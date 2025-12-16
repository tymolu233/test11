package org.apache.commons.beanutils.converters;

import java.sql.Date;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-beanutils-1.9.4.jar:org/apache/commons/beanutils/converters/SqlDateConverter.class */
public final class SqlDateConverter extends DateTimeConverter {
    public SqlDateConverter() {
    }

    public SqlDateConverter(Object defaultValue) {
        super(defaultValue);
    }

    @Override // org.apache.commons.beanutils.converters.AbstractConverter
    protected Class<?> getDefaultType() {
        return Date.class;
    }
}
