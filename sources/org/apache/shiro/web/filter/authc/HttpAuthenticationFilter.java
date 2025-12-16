package org.apache.shiro.web.filter.authc;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.apache.shiro.authc.AuthenticationToken;
import org.apache.shiro.web.util.WebUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-web-1.13.0.jar:org/apache/shiro/web/filter/authc/HttpAuthenticationFilter.class */
abstract class HttpAuthenticationFilter extends AuthenticatingFilter {
    private static final Logger log = LoggerFactory.getLogger((Class<?>) HttpAuthenticationFilter.class);
    protected static final String AUTHORIZATION_HEADER = "Authorization";
    protected static final String AUTHENTICATE_HEADER = "WWW-Authenticate";
    private String applicationName = "application";
    private String authcScheme;
    private String authzScheme;

    abstract String[] getPrincipalsAndCredentials(String str, String str2);

    HttpAuthenticationFilter() {
    }

    public String getApplicationName() {
        return this.applicationName;
    }

    public void setApplicationName(String applicationName) {
        this.applicationName = applicationName;
    }

    public String getAuthzScheme() {
        return this.authzScheme;
    }

    public void setAuthzScheme(String authzScheme) {
        this.authzScheme = authzScheme;
    }

    public String getAuthcScheme() {
        return this.authcScheme;
    }

    public void setAuthcScheme(String authcScheme) {
        this.authcScheme = authcScheme;
    }

    @Override // org.apache.shiro.web.filter.authc.AuthenticatingFilter, org.apache.shiro.web.filter.authc.AuthenticationFilter, org.apache.shiro.web.filter.AccessControlFilter
    protected boolean isAccessAllowed(ServletRequest request, ServletResponse response, Object mappedValue) {
        HttpServletRequest httpRequest = WebUtils.toHttp(request);
        String httpMethod = httpRequest.getMethod();
        Set<String> methods = httpMethodsFromOptions((String[]) mappedValue);
        boolean authcRequired = methods.size() == 0;
        Iterator<String> it = methods.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String m = it.next();
            if (httpMethod.toUpperCase(Locale.ENGLISH).equals(m)) {
                authcRequired = true;
                break;
            }
        }
        if (authcRequired) {
            return super.isAccessAllowed(request, response, mappedValue);
        }
        return true;
    }

    private Set<String> httpMethodsFromOptions(String[] options) {
        Set<String> methods = new HashSet<>();
        if (options != null) {
            for (String option : options) {
                if (!option.equalsIgnoreCase(AuthenticatingFilter.PERMISSIVE)) {
                    methods.add(option.toUpperCase(Locale.ENGLISH));
                }
            }
        }
        return methods;
    }

    @Override // org.apache.shiro.web.filter.AccessControlFilter
    protected boolean onAccessDenied(ServletRequest request, ServletResponse response) throws Exception {
        boolean loggedIn = false;
        if (isLoginAttempt(request, response)) {
            loggedIn = executeLogin(request, response);
        }
        if (!loggedIn) {
            sendChallenge(request, response);
        }
        return loggedIn;
    }

    protected boolean isLoginAttempt(ServletRequest request, ServletResponse response) {
        String authzHeader = getAuthzHeader(request);
        return authzHeader != null && isLoginAttempt(authzHeader);
    }

    @Override // org.apache.shiro.web.filter.AccessControlFilter
    protected final boolean isLoginRequest(ServletRequest request, ServletResponse response) {
        return isLoginAttempt(request, response);
    }

    protected String getAuthzHeader(ServletRequest request) {
        HttpServletRequest httpRequest = WebUtils.toHttp(request);
        return httpRequest.getHeader("Authorization");
    }

    protected boolean isLoginAttempt(String authzHeader) {
        String authzScheme = getAuthzScheme().toLowerCase(Locale.ENGLISH);
        return authzHeader.toLowerCase(Locale.ENGLISH).startsWith(authzScheme);
    }

    protected boolean sendChallenge(ServletRequest request, ServletResponse response) {
        log.debug("Authentication required: sending 401 Authentication challenge response.");
        HttpServletResponse httpResponse = WebUtils.toHttp(response);
        httpResponse.setStatus(401);
        String authcHeader = getAuthcScheme() + " realm=\"" + getApplicationName() + OperatorName.SHOW_TEXT_LINE_AND_SPACE;
        httpResponse.setHeader("WWW-Authenticate", authcHeader);
        return false;
    }

    @Override // org.apache.shiro.web.filter.authc.AuthenticatingFilter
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

    protected String[] getPrincipalsAndCredentials(String authorizationHeader, ServletRequest request) {
        String[] authTokens;
        if (authorizationHeader == null || (authTokens = authorizationHeader.split(" ")) == null || authTokens.length < 2) {
            return null;
        }
        return getPrincipalsAndCredentials(authTokens[0], authTokens[1]);
    }
}
