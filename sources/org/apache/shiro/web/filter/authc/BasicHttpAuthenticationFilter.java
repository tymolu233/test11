package org.apache.shiro.web.filter.authc;

import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import org.apache.shiro.authc.AuthenticationToken;
import org.apache.shiro.codec.Base64;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-web-1.13.0.jar:org/apache/shiro/web/filter/authc/BasicHttpAuthenticationFilter.class */
public class BasicHttpAuthenticationFilter extends HttpAuthenticationFilter {
    private static final Logger log = LoggerFactory.getLogger((Class<?>) BasicHttpAuthenticationFilter.class);

    @Override // org.apache.shiro.web.filter.authc.HttpAuthenticationFilter
    public /* bridge */ /* synthetic */ void setAuthcScheme(String str) {
        super.setAuthcScheme(str);
    }

    @Override // org.apache.shiro.web.filter.authc.HttpAuthenticationFilter
    public /* bridge */ /* synthetic */ String getAuthcScheme() {
        return super.getAuthcScheme();
    }

    @Override // org.apache.shiro.web.filter.authc.HttpAuthenticationFilter
    public /* bridge */ /* synthetic */ void setAuthzScheme(String str) {
        super.setAuthzScheme(str);
    }

    @Override // org.apache.shiro.web.filter.authc.HttpAuthenticationFilter
    public /* bridge */ /* synthetic */ String getAuthzScheme() {
        return super.getAuthzScheme();
    }

    @Override // org.apache.shiro.web.filter.authc.HttpAuthenticationFilter
    public /* bridge */ /* synthetic */ void setApplicationName(String str) {
        super.setApplicationName(str);
    }

    @Override // org.apache.shiro.web.filter.authc.HttpAuthenticationFilter
    public /* bridge */ /* synthetic */ String getApplicationName() {
        return super.getApplicationName();
    }

    public BasicHttpAuthenticationFilter() {
        setAuthcScheme(HttpServletRequest.BASIC_AUTH);
        setAuthzScheme(HttpServletRequest.BASIC_AUTH);
    }

    @Override // org.apache.shiro.web.filter.authc.HttpAuthenticationFilter, org.apache.shiro.web.filter.authc.AuthenticatingFilter
    protected AuthenticationToken createToken(ServletRequest request, ServletResponse response) {
        String authorizationHeader = getAuthzHeader(request);
        if (authorizationHeader == null || authorizationHeader.length() == 0) {
            return createToken("", "", request, response);
        }
        log.debug("Attempting to execute login with auth header");
        String[] prinCred = getPrincipalsAndCredentials(authorizationHeader, request);
        if (prinCred == null || prinCred.length < 2) {
            String username = (prinCred == null || prinCred.length == 0) ? "" : prinCred[0];
            return createToken(username, "", request, response);
        }
        String username2 = prinCred[0];
        String password = prinCred[1];
        return createToken(username2, password, request, response);
    }

    @Override // org.apache.shiro.web.filter.authc.HttpAuthenticationFilter
    protected String[] getPrincipalsAndCredentials(String scheme, String encoded) {
        String decoded = Base64.decodeToString(encoded);
        return decoded.split(":", 2);
    }
}
