package javax.servlet.http;

/* compiled from: Cookie.java */
/* renamed from: javax.servlet.http.RFC6265Validator, reason: use source file name */
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/tomcat-embed-core-9.0.68.jar:javax/servlet/http/RFC6265Validator.class */
class Cookie4 extends Cookie2 {
    private static final String RFC2616_SEPARATORS = "()<>@,;:\\\"/[]?={} \t";

    Cookie4() {
        super(RFC2616_SEPARATORS);
    }
}
