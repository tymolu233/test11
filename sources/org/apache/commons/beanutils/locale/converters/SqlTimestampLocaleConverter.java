package org.apache.commons.beanutils.locale.converters;

import java.sql.Timestamp;
import java.text.ParseException;
import java.util.Date;
import java.util.Locale;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-beanutils-1.9.4.jar:org/apache/commons/beanutils/locale/converters/SqlTimestampLocaleConverter.class */
public class SqlTimestampLocaleConverter extends DateLocaleConverter {
    public SqlTimestampLocaleConverter() {
        this(false);
    }

    public SqlTimestampLocaleConverter(boolean locPattern) {
        this(Locale.getDefault(), locPattern);
    }

    public SqlTimestampLocaleConverter(Locale locale) {
        this(locale, (String) null);
    }

    public SqlTimestampLocaleConverter(Locale locale, boolean locPattern) {
        this(locale, (String) null);
    }

    public SqlTimestampLocaleConverter(Locale locale, String pattern) {
        this(locale, pattern, false);
    }

    public SqlTimestampLocaleConverter(Locale locale, String pattern, boolean locPattern) {
        super(locale, pattern, locPattern);
    }

    public SqlTimestampLocaleConverter(Object defaultValue) {
        this(defaultValue, false);
    }

    public SqlTimestampLocaleConverter(Object defaultValue, boolean locPattern) {
        this(defaultValue, Locale.getDefault(), locPattern);
    }

    public SqlTimestampLocaleConverter(Object defaultValue, Locale locale) {
        this(defaultValue, locale, false);
    }

    public SqlTimestampLocaleConverter(Object defaultValue, Locale locale, boolean locPattern) {
        this(defaultValue, locale, null, locPattern);
    }

    public SqlTimestampLocaleConverter(Object defaultValue, Locale locale, String pattern) {
        this(defaultValue, locale, pattern, false);
    }

    public SqlTimestampLocaleConverter(Object defaultValue, Locale locale, String pattern, boolean locPattern) {
        super(defaultValue, locale, pattern, locPattern);
    }

    @Override // org.apache.commons.beanutils.locale.converters.DateLocaleConverter, org.apache.commons.beanutils.locale.BaseLocaleConverter
    protected Object parse(Object value, String pattern) throws ParseException {
        return new Timestamp(((Date) super.parse(value, pattern)).getTime());
    }
}
