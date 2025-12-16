package org.apache.shiro.web.util;

import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-web-1.13.0.jar:org/apache/shiro/web/util/RequestPairSource.class */
public interface RequestPairSource {
    ServletRequest getServletRequest();

    ServletResponse getServletResponse();
}
