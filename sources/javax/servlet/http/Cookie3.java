package javax.servlet.http;

import java.text.MessageFormat;

/* compiled from: Cookie.java */
/* renamed from: javax.servlet.http.RFC2109Validator, reason: use source file name */
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/tomcat-embed-core-9.0.68.jar:javax/servlet/http/RFC2109Validator.class */
class Cookie3 extends Cookie4 {
    Cookie3(boolean allowSlash) {
        if (allowSlash) {
            this.allowed.set(47);
        }
    }

    @Override // javax.servlet.http.Cookie2
    void validate(String name) {
        super.validate(name);
        if (name.charAt(0) == '$') {
            String errMsg = lStrings.getString("err.cookie_name_is_token");
            throw new IllegalArgumentException(MessageFormat.format(errMsg, name));
        }
    }
}
