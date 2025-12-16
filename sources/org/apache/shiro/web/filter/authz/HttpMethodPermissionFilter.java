package org.apache.shiro.web.filter.authz;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import org.apache.shiro.util.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-web-1.13.0.jar:org/apache/shiro/web/filter/authz/HttpMethodPermissionFilter.class */
public class HttpMethodPermissionFilter extends PermissionsAuthorizationFilter {
    private static final Logger log = LoggerFactory.getLogger((Class<?>) HttpMethodPermissionFilter.class);
    private final Map<String, String> httpMethodActions = new HashMap();
    private static final String CREATE_ACTION = "create";
    private static final String READ_ACTION = "read";
    private static final String UPDATE_ACTION = "update";
    private static final String DELETE_ACTION = "delete";

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-web-1.13.0.jar:org/apache/shiro/web/filter/authz/HttpMethodPermissionFilter$HttpMethodAction.class */
    private enum HttpMethodAction {
        DELETE(HttpMethodPermissionFilter.DELETE_ACTION),
        GET(HttpMethodPermissionFilter.READ_ACTION),
        HEAD(HttpMethodPermissionFilter.READ_ACTION),
        MKCOL(HttpMethodPermissionFilter.CREATE_ACTION),
        OPTIONS(HttpMethodPermissionFilter.READ_ACTION),
        POST(HttpMethodPermissionFilter.CREATE_ACTION),
        PUT(HttpMethodPermissionFilter.UPDATE_ACTION),
        TRACE(HttpMethodPermissionFilter.READ_ACTION);

        private final String action;

        HttpMethodAction(String action) {
            this.action = action;
        }

        public String getAction() {
            return this.action;
        }
    }

    public HttpMethodPermissionFilter() {
        for (HttpMethodAction methodAction : HttpMethodAction.values()) {
            this.httpMethodActions.put(methodAction.name().toLowerCase(), methodAction.getAction());
        }
    }

    protected Map<String, String> getHttpMethodActions() {
        return this.httpMethodActions;
    }

    protected String getHttpMethodAction(ServletRequest request) {
        String method = ((HttpServletRequest) request).getMethod();
        return getHttpMethodAction(method);
    }

    protected String getHttpMethodAction(String method) {
        String lc = method.toLowerCase();
        String resolved = getHttpMethodActions().get(lc);
        return resolved != null ? resolved : method;
    }

    protected String[] buildPermissions(HttpServletRequest request, String[] configuredPerms, String action) {
        return buildPermissions(configuredPerms, action);
    }

    protected String[] buildPermissions(String[] configuredPerms, String action) {
        if (configuredPerms == null || configuredPerms.length <= 0 || !StringUtils.hasText(action)) {
            return configuredPerms;
        }
        String[] mappedPerms = new String[configuredPerms.length];
        for (int i = 0; i < configuredPerms.length; i++) {
            mappedPerms[i] = configuredPerms[i] + ":" + action;
        }
        if (log.isTraceEnabled()) {
            StringBuilder sb = new StringBuilder();
            for (int i2 = 0; i2 < mappedPerms.length; i2++) {
                if (i2 > 0) {
                    sb.append(", ");
                }
                sb.append(mappedPerms[i2]);
            }
            log.trace("MAPPED '{}' action to permission(s) '{}'", action, sb);
        }
        return mappedPerms;
    }

    @Override // org.apache.shiro.web.filter.authz.PermissionsAuthorizationFilter, org.apache.shiro.web.filter.AccessControlFilter
    public boolean isAccessAllowed(ServletRequest request, ServletResponse response, Object mappedValue) throws IOException {
        String[] perms = (String[]) mappedValue;
        String action = getHttpMethodAction(request);
        String[] resolvedPerms = buildPermissions(perms, action);
        return super.isAccessAllowed(request, response, resolvedPerms);
    }
}
