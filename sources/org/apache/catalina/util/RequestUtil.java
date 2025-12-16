package org.apache.catalina.util;

import javax.servlet.http.HttpServletRequest;
import org.apache.shiro.web.filter.authz.SslFilter;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/tomcat-embed-core-9.0.68.jar:org/apache/catalina/util/RequestUtil.class */
public final class RequestUtil {
    public static StringBuffer getRequestURL(HttpServletRequest request) {
        StringBuffer url = new StringBuffer();
        String scheme = request.getScheme();
        int port = request.getServerPort();
        if (port < 0) {
            port = 80;
        }
        url.append(scheme);
        url.append("://");
        url.append(request.getServerName());
        if ((scheme.equals("http") && port != 80) || (scheme.equals(SslFilter.HTTPS_SCHEME) && port != 443)) {
            url.append(':');
            url.append(port);
        }
        url.append(request.getRequestURI());
        return url;
    }
}
