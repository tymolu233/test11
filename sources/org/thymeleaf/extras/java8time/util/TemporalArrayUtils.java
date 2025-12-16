package org.thymeleaf.extras.java8time.util;

import java.lang.reflect.Array;
import java.time.ZoneId;
import java.util.Locale;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Stream;
import org.thymeleaf.util.Validate;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/thymeleaf-extras-java8time-3.0.4.RELEASE.jar:org/thymeleaf/extras/java8time/util/TemporalArrayUtils.class */
public final class TemporalArrayUtils {
    private final TemporalFormattingUtils temporalFormattingUtils;

    public TemporalArrayUtils(Locale locale, ZoneId defaultZoneId) {
        Validate.notNull(locale, "Locale cannot be null");
        Validate.notNull(defaultZoneId, "ZoneId cannot be null");
        this.temporalFormattingUtils = new TemporalFormattingUtils(locale, defaultZoneId);
    }

    public String[] arrayFormat(Object[] target) {
        TemporalFormattingUtils temporalFormattingUtils = this.temporalFormattingUtils;
        Objects.requireNonNull(temporalFormattingUtils);
        return (String[]) arrayFormat(target, temporalFormattingUtils::format, String.class);
    }

    public String[] arrayFormat(Object[] target, Locale locale) {
        return (String[]) arrayFormat(target, time -> {
            return this.temporalFormattingUtils.format(time, locale);
        }, String.class);
    }

    public String[] arrayFormat(Object[] target, String pattern) {
        return (String[]) arrayFormat(target, time -> {
            return this.temporalFormattingUtils.format(time, pattern);
        }, String.class);
    }

    public String[] arrayFormat(Object[] target, String pattern, Locale locale) {
        return (String[]) arrayFormat(target, time -> {
            return this.temporalFormattingUtils.format(time, pattern, locale);
        }, String.class);
    }

    public Integer[] arrayDay(Object[] target) {
        TemporalFormattingUtils temporalFormattingUtils = this.temporalFormattingUtils;
        Objects.requireNonNull(temporalFormattingUtils);
        return (Integer[]) arrayFormat(target, temporalFormattingUtils::day, Integer.class);
    }

    public Integer[] arrayMonth(Object[] target) {
        TemporalFormattingUtils temporalFormattingUtils = this.temporalFormattingUtils;
        Objects.requireNonNull(temporalFormattingUtils);
        return (Integer[]) arrayFormat(target, temporalFormattingUtils::month, Integer.class);
    }

    public String[] arrayMonthName(Object[] target) {
        TemporalFormattingUtils temporalFormattingUtils = this.temporalFormattingUtils;
        Objects.requireNonNull(temporalFormattingUtils);
        return (String[]) arrayFormat(target, temporalFormattingUtils::monthName, String.class);
    }

    public String[] arrayMonthNameShort(Object[] target) {
        TemporalFormattingUtils temporalFormattingUtils = this.temporalFormattingUtils;
        Objects.requireNonNull(temporalFormattingUtils);
        return (String[]) arrayFormat(target, temporalFormattingUtils::monthNameShort, String.class);
    }

    public Integer[] arrayYear(Object[] target) {
        TemporalFormattingUtils temporalFormattingUtils = this.temporalFormattingUtils;
        Objects.requireNonNull(temporalFormattingUtils);
        return (Integer[]) arrayFormat(target, temporalFormattingUtils::year, Integer.class);
    }

    public Integer[] arrayDayOfWeek(Object[] target) {
        TemporalFormattingUtils temporalFormattingUtils = this.temporalFormattingUtils;
        Objects.requireNonNull(temporalFormattingUtils);
        return (Integer[]) arrayFormat(target, temporalFormattingUtils::dayOfWeek, Integer.class);
    }

    public String[] arrayDayOfWeekName(Object[] target) {
        TemporalFormattingUtils temporalFormattingUtils = this.temporalFormattingUtils;
        Objects.requireNonNull(temporalFormattingUtils);
        return (String[]) arrayFormat(target, temporalFormattingUtils::dayOfWeekName, String.class);
    }

    public String[] arrayDayOfWeekNameShort(Object[] target) {
        TemporalFormattingUtils temporalFormattingUtils = this.temporalFormattingUtils;
        Objects.requireNonNull(temporalFormattingUtils);
        return (String[]) arrayFormat(target, temporalFormattingUtils::dayOfWeekNameShort, String.class);
    }

    public Integer[] arrayHour(Object[] target) {
        TemporalFormattingUtils temporalFormattingUtils = this.temporalFormattingUtils;
        Objects.requireNonNull(temporalFormattingUtils);
        return (Integer[]) arrayFormat(target, temporalFormattingUtils::hour, Integer.class);
    }

    public Integer[] arrayMinute(Object[] target) {
        TemporalFormattingUtils temporalFormattingUtils = this.temporalFormattingUtils;
        Objects.requireNonNull(temporalFormattingUtils);
        return (Integer[]) arrayFormat(target, temporalFormattingUtils::minute, Integer.class);
    }

    public Integer[] arraySecond(Object[] target) {
        TemporalFormattingUtils temporalFormattingUtils = this.temporalFormattingUtils;
        Objects.requireNonNull(temporalFormattingUtils);
        return (Integer[]) arrayFormat(target, temporalFormattingUtils::second, Integer.class);
    }

    public Integer[] arrayNanosecond(Object[] target) {
        TemporalFormattingUtils temporalFormattingUtils = this.temporalFormattingUtils;
        Objects.requireNonNull(temporalFormattingUtils);
        return (Integer[]) arrayFormat(target, temporalFormattingUtils::nanosecond, Integer.class);
    }

    public String[] arrayFormatISO(Object[] target) {
        TemporalFormattingUtils temporalFormattingUtils = this.temporalFormattingUtils;
        Objects.requireNonNull(temporalFormattingUtils);
        return (String[]) arrayFormat(target, temporalFormattingUtils::formatISO, String.class);
    }

    private <R> R[] arrayFormat(Object[] objArr, Function<Object, R> function, Class<R> cls) {
        Validate.notNull(objArr, "Target cannot be null");
        return (R[]) Stream.of(objArr).map(time -> {
            return function.apply(time);
        }).toArray(length -> {
            return (Object[]) Array.newInstance((Class<?>) cls, length);
        });
    }
}
