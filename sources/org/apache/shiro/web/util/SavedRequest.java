package org.apache.shiro.web.util;

import ch.qos.logback.classic.spi.CallerData;
import java.io.Serializable;
import javax.servlet.http.HttpServletRequest;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-web-1.13.0.jar:org/apache/shiro/web/util/SavedRequest.class */
public class SavedRequest implements Serializable {
    private String method;
    private String queryString;
    private String requestURI;

    public SavedRequest(HttpServletRequest request) {
        this.method = request.getMethod();
        this.queryString = request.getQueryString();
        this.requestURI = request.getRequestURI();
    }

    public String getMethod() {
        return this.method;
    }

    public String getQueryString() {
        return this.queryString;
    }

    public String getRequestURI() {
        return this.requestURI;
    }

    public String getRequestUrl() {
        StringBuilder requestUrl = new StringBuilder(getRequestURI());
        while (requestUrl.length() > 1 && requestUrl.charAt(1) == '/') {
            requestUrl.deleteCharAt(0);
        }
        if (getQueryString() != null) {
            requestUrl.append(CallerData.f4NA).append(getQueryString());
        }
        return requestUrl.toString();
    }
}
