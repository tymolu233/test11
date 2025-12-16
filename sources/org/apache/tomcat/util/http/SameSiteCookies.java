package org.apache.tomcat.util.http;

import org.apache.tomcat.util.res.StringManager;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/tomcat-embed-core-9.0.68.jar:org/apache/tomcat/util/http/SameSiteCookies.class */
public enum SameSiteCookies {
    UNSET("Unset"),
    NONE("None"),
    LAX("Lax"),
    STRICT("Strict");


    /* renamed from: sm */
    private static final StringManager f511sm = StringManager.getManager((Class<?>) SameSiteCookies.class);
    private final String value;

    SameSiteCookies(String value) {
        this.value = value;
    }

    public String getValue() {
        return this.value;
    }

    public static SameSiteCookies fromString(String value) {
        for (SameSiteCookies sameSiteCookies : values()) {
            if (sameSiteCookies.getValue().equalsIgnoreCase(value)) {
                return sameSiteCookies;
            }
        }
        throw new IllegalStateException(f511sm.getString("cookies.invalidSameSiteCookies", value));
    }
}
