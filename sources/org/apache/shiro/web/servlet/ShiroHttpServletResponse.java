package org.apache.shiro.web.servlet;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLEncoder;
import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpServletResponseWrapper;
import javax.servlet.http.HttpSession;
import org.apache.shiro.config.Ini;
import org.apache.shiro.web.filter.authz.SslFilter;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-web-1.13.0.jar:org/apache/shiro/web/servlet/ShiroHttpServletResponse.class */
public class ShiroHttpServletResponse extends HttpServletResponseWrapper {
    private static final String DEFAULT_SESSION_ID_PARAMETER_NAME = "JSESSIONID";
    private ServletContext context;
    private ShiroHttpServletRequest request;

    public ShiroHttpServletResponse(HttpServletResponse wrapped, ServletContext context, ShiroHttpServletRequest request) {
        super(wrapped);
        this.context = null;
        this.request = null;
        this.context = context;
        this.request = request;
    }

    public ServletContext getContext() {
        return this.context;
    }

    public void setContext(ServletContext context) {
        this.context = context;
    }

    public ShiroHttpServletRequest getRequest() {
        return this.request;
    }

    public void setRequest(ShiroHttpServletRequest request) {
        this.request = request;
    }

    @Override // javax.servlet.http.HttpServletResponseWrapper, javax.servlet.http.HttpServletResponse
    public String encodeRedirectURL(String url) {
        if (isEncodeable(toAbsolute(url))) {
            return toEncoded(url, this.request.getSession().getId());
        }
        return url;
    }

    @Override // javax.servlet.http.HttpServletResponseWrapper, javax.servlet.http.HttpServletResponse
    public String encodeRedirectUrl(String s) {
        return encodeRedirectURL(s);
    }

    @Override // javax.servlet.http.HttpServletResponseWrapper, javax.servlet.http.HttpServletResponse
    public String encodeURL(String url) throws UnsupportedEncodingException {
        String absolute = toAbsolute(url);
        if (isEncodeable(absolute)) {
            if (url.equalsIgnoreCase("")) {
                url = absolute;
            }
            return toEncoded(url, this.request.getSession().getId());
        }
        return url;
    }

    @Override // javax.servlet.http.HttpServletResponseWrapper, javax.servlet.http.HttpServletResponse
    public String encodeUrl(String s) {
        return encodeURL(s);
    }

    protected boolean isEncodeable(String location) {
        HttpServletRequest hreq;
        HttpSession session;
        if (Boolean.FALSE.equals(this.request.getAttribute(ShiroHttpServletRequest.SESSION_ID_URL_REWRITING_ENABLED)) || location == null || location.startsWith("#") || (session = (hreq = this.request).getSession(false)) == null || hreq.isRequestedSessionIdFromCookie()) {
            return false;
        }
        return doIsEncodeable(hreq, session, location);
    }

    private boolean doIsEncodeable(HttpServletRequest hreq, HttpSession session, String location) {
        try {
            URL url = new URL(location);
            if (!hreq.getScheme().equalsIgnoreCase(url.getProtocol()) || !hreq.getServerName().equalsIgnoreCase(url.getHost())) {
                return false;
            }
            int serverPort = hreq.getServerPort();
            if (serverPort == -1) {
                if (SslFilter.HTTPS_SCHEME.equals(hreq.getScheme())) {
                    serverPort = 443;
                } else {
                    serverPort = 80;
                }
            }
            int urlPort = url.getPort();
            if (urlPort == -1) {
                if (SslFilter.HTTPS_SCHEME.equals(url.getProtocol())) {
                    urlPort = 443;
                } else {
                    urlPort = 80;
                }
            }
            if (serverPort != urlPort) {
                return false;
            }
            String contextPath = getRequest().getContextPath();
            if (contextPath != null) {
                String file = url.getFile();
                if (file == null || !file.startsWith(contextPath)) {
                    return false;
                }
                String tok = ";JSESSIONID=" + session.getId();
                if (file.indexOf(tok, contextPath.length()) >= 0) {
                    return false;
                }
                return true;
            }
            return true;
        } catch (MalformedURLException e) {
            return false;
        }
    }

    private String toAbsolute(String location) throws UnsupportedEncodingException {
        if (location == null) {
            return location;
        }
        boolean leadingSlash = location.startsWith("/");
        if (leadingSlash || !hasScheme(location)) {
            StringBuilder buf = new StringBuilder();
            String scheme = this.request.getScheme();
            String name = this.request.getServerName();
            int port = this.request.getServerPort();
            try {
                buf.append(scheme).append("://").append(name);
                if ((scheme.equals("http") && port != 80) || (scheme.equals(SslFilter.HTTPS_SCHEME) && port != 443)) {
                    buf.append(':').append(port);
                }
                if (!leadingSlash) {
                    String relativePath = this.request.getRequestURI();
                    int pos = relativePath.lastIndexOf(47);
                    String encodedURI = URLEncoder.encode(relativePath.substring(0, pos), getCharacterEncoding());
                    buf.append(encodedURI).append('/');
                }
                buf.append(location);
                return buf.toString();
            } catch (IOException e) {
                IllegalArgumentException iae = new IllegalArgumentException(location);
                iae.initCause(e);
                throw iae;
            }
        }
        return location;
    }

    public static boolean isSchemeChar(char c) {
        return Character.isLetterOrDigit(c) || c == '+' || c == '-' || c == '.';
    }

    private boolean hasScheme(String uri) {
        int len = uri.length();
        int i = 0;
        while (i < len) {
            char c = uri.charAt(i);
            if (c == ':') {
                return i > 0;
            }
            if (isSchemeChar(c)) {
                i++;
            } else {
                return false;
            }
        }
        return false;
    }

    protected String toEncoded(String url, String sessionId) {
        if (url == null || sessionId == null) {
            return url;
        }
        String path = url;
        String query = "";
        String anchor = "";
        int question = url.indexOf(63);
        if (question >= 0) {
            path = url.substring(0, question);
            query = url.substring(question);
        }
        int pound = path.indexOf(35);
        if (pound >= 0) {
            anchor = path.substring(pound);
            path = path.substring(0, pound);
        }
        StringBuilder sb = new StringBuilder(path);
        if (sb.length() > 0) {
            sb.append(Ini.COMMENT_SEMICOLON);
            sb.append("JSESSIONID");
            sb.append("=");
            sb.append(sessionId);
        }
        sb.append(anchor);
        sb.append(query);
        return sb.toString();
    }
}
