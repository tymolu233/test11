package com.adobe.internal.xmp;

import java.util.Calendar;
import java.util.TimeZone;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/xmpcore-6.1.11.jar:com/adobe/internal/xmp/XMPDateTime.class */
public interface XMPDateTime extends Comparable {
    int getYear();

    void setYear(int i);

    int getMonth();

    void setMonth(int i);

    int getDay();

    void setDay(int i);

    int getHour();

    void setHour(int i);

    int getMinute();

    void setMinute(int i);

    int getSecond();

    void setSecond(int i);

    int getNanoSecond();

    void setNanoSecond(int i);

    TimeZone getTimeZone();

    void setTimeZone(TimeZone timeZone);

    boolean hasDate();

    boolean hasTime();

    boolean hasTimeZone();

    Calendar getCalendar();

    String getISO8601String();
}
