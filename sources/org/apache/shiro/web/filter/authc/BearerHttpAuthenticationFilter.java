package org.apache.shiro.web.filter.authc;

import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import org.apache.shiro.authc.AuthenticationToken;
import org.apache.shiro.authc.BearerToken;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-web-1.13.0.jar:org/apache/shiro/web/filter/authc/BearerHttpAuthenticationFilter.class */
public class BearerHttpAuthenticationFilter extends HttpAuthenticationFilter {
    private static final Logger log = LoggerFactory.getLogger((Class<?>) BearerHttpAuthenticationFilter.class);
    private static final String BEARER = "Bearer";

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

    public BearerHttpAuthenticationFilter() {
        setAuthcScheme(BEARER);
        setAuthzScheme(BEARER);
    }

    @Override // org.apache.shiro.web.filter.authc.HttpAuthenticationFilter, org.apache.shiro.web.filter.authc.AuthenticatingFilter
    protected AuthenticationToken createToken(ServletRequest request, ServletResponse response) {
        String authorizationHeader = getAuthzHeader(request);
        if (authorizationHeader == null || authorizationHeader.length() == 0) {
            return createBearerToken("", request);
        }
        log.debug("Attempting to execute login with auth header");
        String[] prinCred = getPrincipalsAndCredentials(authorizationHeader, request);
        if (prinCred == null || prinCred.length < 1) {
            return createBearerToken("", request);
        }
        String token = prinCred[0] != null ? prinCred[0] : "";
        return createBearerToken(token, request);
    }

    @Override // org.apache.shiro.web.filter.authc.HttpAuthenticationFilter
    protected String[] getPrincipalsAndCredentials(String scheme, String token) {
        return new String[]{token};
    }

    protected AuthenticationToken createBearerToken(String token, ServletRequest request) {
        return new BearerToken(token, request.getRemoteHost());
    }
}
