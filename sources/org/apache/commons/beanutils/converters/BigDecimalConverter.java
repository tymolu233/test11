package org.apache.commons.beanutils.converters;

import java.math.BigDecimal;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-beanutils-1.9.4.jar:org/apache/commons/beanutils/converters/BigDecimalConverter.class */
public final class BigDecimalConverter extends NumberConverter {
    public BigDecimalConverter() {
        super(true);
    }

    public BigDecimalConverter(Object defaultValue) {
        super(true, defaultValue);
    }

    @Override // org.apache.commons.beanutils.converters.AbstractConverter
    protected Class<BigDecimal> getDefaultType() {
        return BigDecimal.class;
    }
}
