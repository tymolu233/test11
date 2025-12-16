package org.apache.commons.beanutils.converters;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-beanutils-1.9.4.jar:org/apache/commons/beanutils/converters/ByteConverter.class */
public final class ByteConverter extends NumberConverter {
    public ByteConverter() {
        super(false);
    }

    public ByteConverter(Object defaultValue) {
        super(false, defaultValue);
    }

    @Override // org.apache.commons.beanutils.converters.AbstractConverter
    protected Class<Byte> getDefaultType() {
        return Byte.class;
    }
}
