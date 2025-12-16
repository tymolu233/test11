package org.apache.shiro.spring.web;

import javax.servlet.http.HttpServletRequest;
import org.apache.shiro.web.util.WebUtils;
import org.springframework.web.util.UrlPathHelper;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-spring-1.13.0.jar:org/apache/shiro/spring/web/ShiroUrlPathHelper.class */
public class ShiroUrlPathHelper extends UrlPathHelper {
    @Override // org.springframework.web.util.UrlPathHelper
    public String getPathWithinApplication(HttpServletRequest request) {
        return WebUtils.getPathWithinApplication(request);
    }

    @Override // org.springframework.web.util.UrlPathHelper
    public String getPathWithinServletMapping(HttpServletRequest request) {
        return WebUtils.getPathWithinApplication(request);
    }
}
