package org.apache.commons.beanutils.converters;

import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.springframework.beans.propertyeditors.CustomBooleanEditor;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-beanutils-1.9.4.jar:org/apache/commons/beanutils/converters/BooleanConverter.class */
public final class BooleanConverter extends AbstractConverter {

    @Deprecated
    public static final Object NO_DEFAULT = new Object();
    private String[] trueStrings;
    private String[] falseStrings;

    public BooleanConverter() {
        this.trueStrings = new String[]{"true", CustomBooleanEditor.VALUE_YES, OperatorName.CURVE_TO_REPLICATE_FINAL_POINT, "on", CustomBooleanEditor.VALUE_1};
        this.falseStrings = new String[]{"false", "no", OperatorName.ENDPATH, "off", "0"};
    }

    public BooleanConverter(Object defaultValue) {
        this.trueStrings = new String[]{"true", CustomBooleanEditor.VALUE_YES, OperatorName.CURVE_TO_REPLICATE_FINAL_POINT, "on", CustomBooleanEditor.VALUE_1};
        this.falseStrings = new String[]{"false", "no", OperatorName.ENDPATH, "off", "0"};
        if (defaultValue != NO_DEFAULT) {
            setDefaultValue(defaultValue);
        }
    }

    public BooleanConverter(String[] trueStrings, String[] falseStrings) {
        this.trueStrings = new String[]{"true", CustomBooleanEditor.VALUE_YES, OperatorName.CURVE_TO_REPLICATE_FINAL_POINT, "on", CustomBooleanEditor.VALUE_1};
        this.falseStrings = new String[]{"false", "no", OperatorName.ENDPATH, "off", "0"};
        this.trueStrings = copyStrings(trueStrings);
        this.falseStrings = copyStrings(falseStrings);
    }

    public BooleanConverter(String[] trueStrings, String[] falseStrings, Object defaultValue) {
        this.trueStrings = new String[]{"true", CustomBooleanEditor.VALUE_YES, OperatorName.CURVE_TO_REPLICATE_FINAL_POINT, "on", CustomBooleanEditor.VALUE_1};
        this.falseStrings = new String[]{"false", "no", OperatorName.ENDPATH, "off", "0"};
        this.trueStrings = copyStrings(trueStrings);
        this.falseStrings = copyStrings(falseStrings);
        if (defaultValue != NO_DEFAULT) {
            setDefaultValue(defaultValue);
        }
    }

    @Override // org.apache.commons.beanutils.converters.AbstractConverter
    protected Class<Boolean> getDefaultType() {
        return Boolean.class;
    }

    @Override // org.apache.commons.beanutils.converters.AbstractConverter
    protected <T> T convertToType(Class<T> type, Object value) throws Throwable {
        if (Boolean.class.equals(type) || Boolean.TYPE.equals(type)) {
            String stringValue = value.toString().toLowerCase();
            for (String trueString : this.trueStrings) {
                if (trueString.equals(stringValue)) {
                    return type.cast(Boolean.TRUE);
                }
            }
            for (String falseString : this.falseStrings) {
                if (falseString.equals(stringValue)) {
                    return type.cast(Boolean.FALSE);
                }
            }
        }
        throw conversionException(type, value);
    }

    private static String[] copyStrings(String[] src) {
        String[] dst = new String[src.length];
        for (int i = 0; i < src.length; i++) {
            dst[i] = src[i].toLowerCase();
        }
        return dst;
    }
}
