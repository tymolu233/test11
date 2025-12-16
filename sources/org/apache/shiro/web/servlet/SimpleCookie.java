package org.apache.shiro.web.servlet;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.shiro.util.StringUtils;
import org.apache.shiro.web.servlet.Cookie;
import org.owasp.encoder.Encode;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-web-1.13.0.jar:org/apache/shiro/web/servlet/SimpleCookie.class */
public class SimpleCookie implements Cookie {
    public static final int DEFAULT_MAX_AGE = -1;
    public static final int DEFAULT_VERSION = -1;
    protected static final String NAME_VALUE_DELIMITER = "=";
    protected static final String ATTRIBUTE_DELIMITER = "; ";
    protected static final long DAY_MILLIS = 86400000;
    protected static final String GMT_TIME_ZONE_ID = "GMT";
    protected static final String COOKIE_DATE_FORMAT_STRING = "EEE, dd-MMM-yyyy HH:mm:ss z";
    protected static final String COOKIE_HEADER_NAME = "Set-Cookie";
    protected static final String PATH_ATTRIBUTE_NAME = "Path";
    protected static final String EXPIRES_ATTRIBUTE_NAME = "Expires";
    protected static final String MAXAGE_ATTRIBUTE_NAME = "Max-Age";
    protected static final String DOMAIN_ATTRIBUTE_NAME = "Domain";
    protected static final String VERSION_ATTRIBUTE_NAME = "Version";
    protected static final String COMMENT_ATTRIBUTE_NAME = "Comment";
    protected static final String SECURE_ATTRIBUTE_NAME = "Secure";
    protected static final String HTTP_ONLY_ATTRIBUTE_NAME = "HttpOnly";
    protected static final String SAME_SITE_ATTRIBUTE_NAME = "SameSite";
    private static final transient Logger log = LoggerFactory.getLogger((Class<?>) SimpleCookie.class);
    private String name;
    private String value;
    private String comment;
    private String domain;
    private String path;
    private int maxAge;
    private int version;
    private boolean secure;
    private boolean httpOnly;
    private Cookie.SameSiteOptions sameSite;

    public SimpleCookie() {
        this.maxAge = -1;
        this.version = -1;
        this.httpOnly = true;
        this.sameSite = Cookie.SameSiteOptions.LAX;
    }

    public SimpleCookie(String name) {
        this();
        this.name = name;
    }

    public SimpleCookie(Cookie cookie) {
        this.name = cookie.getName();
        this.value = cookie.getValue();
        this.comment = cookie.getComment();
        this.domain = cookie.getDomain();
        this.path = cookie.getPath();
        this.maxAge = Math.max(-1, cookie.getMaxAge());
        this.version = Math.max(-1, cookie.getVersion());
        this.secure = cookie.isSecure();
        this.httpOnly = cookie.isHttpOnly();
        this.sameSite = cookie.getSameSite();
    }

    @Override // org.apache.shiro.web.servlet.Cookie
    public String getName() {
        return this.name;
    }

    @Override // org.apache.shiro.web.servlet.Cookie
    public void setName(String name) {
        if (!StringUtils.hasText(name)) {
            throw new IllegalArgumentException("Name cannot be null/empty.");
        }
        this.name = name;
    }

    @Override // org.apache.shiro.web.servlet.Cookie
    public String getValue() {
        return this.value;
    }

    @Override // org.apache.shiro.web.servlet.Cookie
    public void setValue(String value) {
        this.value = value;
    }

    @Override // org.apache.shiro.web.servlet.Cookie
    public String getComment() {
        return this.comment;
    }

    @Override // org.apache.shiro.web.servlet.Cookie
    public void setComment(String comment) {
        this.comment = comment;
    }

    @Override // org.apache.shiro.web.servlet.Cookie
    public String getDomain() {
        return this.domain;
    }

    @Override // org.apache.shiro.web.servlet.Cookie
    public void setDomain(String domain) {
        this.domain = domain;
    }

    @Override // org.apache.shiro.web.servlet.Cookie
    public String getPath() {
        return this.path;
    }

    @Override // org.apache.shiro.web.servlet.Cookie
    public void setPath(String path) {
        this.path = path;
    }

    @Override // org.apache.shiro.web.servlet.Cookie
    public int getMaxAge() {
        return this.maxAge;
    }

    @Override // org.apache.shiro.web.servlet.Cookie
    public void setMaxAge(int maxAge) {
        this.maxAge = Math.max(-1, maxAge);
    }

    @Override // org.apache.shiro.web.servlet.Cookie
    public int getVersion() {
        return this.version;
    }

    @Override // org.apache.shiro.web.servlet.Cookie
    public void setVersion(int version) {
        this.version = Math.max(-1, version);
    }

    @Override // org.apache.shiro.web.servlet.Cookie
    public boolean isSecure() {
        return this.secure;
    }

    @Override // org.apache.shiro.web.servlet.Cookie
    public void setSecure(boolean secure) {
        this.secure = secure;
    }

    @Override // org.apache.shiro.web.servlet.Cookie
    public boolean isHttpOnly() {
        return this.httpOnly;
    }

    @Override // org.apache.shiro.web.servlet.Cookie
    public void setHttpOnly(boolean httpOnly) {
        this.httpOnly = httpOnly;
    }

    @Override // org.apache.shiro.web.servlet.Cookie
    public Cookie.SameSiteOptions getSameSite() {
        return this.sameSite;
    }

    @Override // org.apache.shiro.web.servlet.Cookie
    public void setSameSite(Cookie.SameSiteOptions sameSite) {
        this.sameSite = sameSite;
        if (this.sameSite == Cookie.SameSiteOptions.NONE) {
            setSecure(true);
        }
    }

    private String calculatePath(HttpServletRequest request) {
        String path = StringUtils.clean(getPath());
        if (!StringUtils.hasText(path)) {
            path = StringUtils.clean(request.getContextPath());
        }
        if (path == null) {
            path = "/";
        }
        log.trace("calculated path: {}", path);
        return path;
    }

    @Override // org.apache.shiro.web.servlet.Cookie
    public void saveTo(HttpServletRequest request, HttpServletResponse response) {
        String name = getName();
        String value = getValue();
        String comment = getComment();
        String domain = getDomain();
        String path = calculatePath(request);
        int maxAge = getMaxAge();
        int version = getVersion();
        boolean secure = isSecure();
        boolean httpOnly = isHttpOnly();
        Cookie.SameSiteOptions sameSite = getSameSite();
        addCookieHeader(response, name, value, comment, domain, path, maxAge, version, secure, httpOnly, sameSite);
    }

    private void addCookieHeader(HttpServletResponse response, String name, String value, String comment, String domain, String path, int maxAge, int version, boolean secure, boolean httpOnly, Cookie.SameSiteOptions sameSite) {
        String headerValue = buildHeaderValue(name, value, comment, domain, path, maxAge, version, secure, httpOnly, sameSite);
        response.addHeader("Set-Cookie", headerValue);
        if (log.isDebugEnabled()) {
            log.debug("Added HttpServletResponse Cookie [{}]", headerValue);
        }
    }

    protected String buildHeaderValue(String name, String value, String comment, String domain, String path, int maxAge, int version, boolean secure, boolean httpOnly) {
        return buildHeaderValue(name, value, comment, domain, path, maxAge, version, secure, httpOnly, getSameSite());
    }

    protected String buildHeaderValue(String name, String value, String comment, String domain, String path, int maxAge, int version, boolean secure, boolean httpOnly, Cookie.SameSiteOptions sameSite) {
        if (!StringUtils.hasText(name)) {
            throw new IllegalStateException("Cookie name cannot be null/empty.");
        }
        StringBuilder sb = new StringBuilder(name).append(NAME_VALUE_DELIMITER);
        if (StringUtils.hasText(value)) {
            sb.append(value);
        }
        appendComment(sb, comment);
        appendDomain(sb, domain);
        appendPath(sb, path);
        appendExpires(sb, maxAge);
        appendVersion(sb, version);
        appendSecure(sb, secure);
        appendHttpOnly(sb, httpOnly);
        appendSameSite(sb, sameSite);
        return sb.toString();
    }

    private void appendComment(StringBuilder sb, String comment) {
        if (StringUtils.hasText(comment)) {
            sb.append(ATTRIBUTE_DELIMITER);
            sb.append("Comment").append(NAME_VALUE_DELIMITER).append(comment);
        }
    }

    private void appendDomain(StringBuilder sb, String domain) {
        if (StringUtils.hasText(domain)) {
            sb.append(ATTRIBUTE_DELIMITER);
            sb.append(DOMAIN_ATTRIBUTE_NAME).append(NAME_VALUE_DELIMITER).append(domain);
        }
    }

    private void appendPath(StringBuilder sb, String path) {
        if (StringUtils.hasText(path)) {
            sb.append(ATTRIBUTE_DELIMITER);
            sb.append(PATH_ATTRIBUTE_NAME).append(NAME_VALUE_DELIMITER).append(path);
        }
    }

    private void appendExpires(StringBuilder sb, int maxAge) {
        Date expires;
        if (maxAge >= 0) {
            sb.append(ATTRIBUTE_DELIMITER);
            sb.append(MAXAGE_ATTRIBUTE_NAME).append(NAME_VALUE_DELIMITER).append(maxAge);
            sb.append(ATTRIBUTE_DELIMITER);
            if (maxAge == 0) {
                expires = new Date(System.currentTimeMillis() - 86400000);
            } else {
                Calendar cal = Calendar.getInstance();
                cal.add(13, maxAge);
                expires = cal.getTime();
            }
            String formatted = toCookieDate(expires);
            sb.append("Expires").append(NAME_VALUE_DELIMITER).append(formatted);
        }
    }

    private void appendVersion(StringBuilder sb, int version) {
        if (version > -1) {
            sb.append(ATTRIBUTE_DELIMITER);
            sb.append("Version").append(NAME_VALUE_DELIMITER).append(version);
        }
    }

    private void appendSecure(StringBuilder sb, boolean secure) {
        if (secure) {
            sb.append(ATTRIBUTE_DELIMITER);
            sb.append(SECURE_ATTRIBUTE_NAME);
        }
    }

    private void appendHttpOnly(StringBuilder sb, boolean httpOnly) {
        if (httpOnly) {
            sb.append(ATTRIBUTE_DELIMITER);
            sb.append(HTTP_ONLY_ATTRIBUTE_NAME);
        }
    }

    private void appendSameSite(StringBuilder sb, Cookie.SameSiteOptions sameSite) {
        if (sameSite != null) {
            sb.append(ATTRIBUTE_DELIMITER);
            sb.append(SAME_SITE_ATTRIBUTE_NAME).append(NAME_VALUE_DELIMITER).append(sameSite.toString().toLowerCase(Locale.ENGLISH));
        }
    }

    private boolean pathMatches(String cookiePath, String requestPath) {
        if (requestPath.startsWith(cookiePath)) {
            return requestPath.length() == cookiePath.length() || cookiePath.charAt(cookiePath.length() - 1) == '/' || requestPath.charAt(cookiePath.length()) == '/';
        }
        return false;
    }

    private static String toCookieDate(Date date) {
        TimeZone tz = TimeZone.getTimeZone(GMT_TIME_ZONE_ID);
        DateFormat fmt = new SimpleDateFormat(COOKIE_DATE_FORMAT_STRING, Locale.US);
        fmt.setTimeZone(tz);
        return fmt.format(date);
    }

    @Override // org.apache.shiro.web.servlet.Cookie
    public void removeFrom(HttpServletRequest request, HttpServletResponse response) {
        String name = getName();
        String domain = getDomain();
        String path = calculatePath(request);
        int version = getVersion();
        boolean secure = isSecure();
        Cookie.SameSiteOptions sameSite = getSameSite();
        addCookieHeader(response, name, Cookie.DELETED_COOKIE_VALUE, null, domain, path, 0, version, secure, false, sameSite);
        log.trace("Removed '{}' cookie by setting maxAge=0", name);
    }

    @Override // org.apache.shiro.web.servlet.Cookie
    public String readValue(HttpServletRequest request, HttpServletResponse ignored) {
        String name = getName();
        String value = null;
        javax.servlet.http.Cookie cookie = getCookie(request, name);
        if (cookie != null) {
            String path = StringUtils.clean(getPath());
            if (path != null && !pathMatches(path, request.getRequestURI())) {
                log.warn("Found '{}' cookie at path '{}', but should be only used for '{}'", name, Encode.forHtml(request.getRequestURI()), path);
            } else {
                value = cookie.getValue();
                log.debug("Found '{}' cookie value [{}]", name, Encode.forHtml(value));
            }
        } else {
            log.trace("No '{}' cookie value", name);
        }
        return value;
    }

    private static javax.servlet.http.Cookie getCookie(HttpServletRequest request, String cookieName) {
        javax.servlet.http.Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            for (javax.servlet.http.Cookie cookie : cookies) {
                if (cookie.getName().equals(cookieName)) {
                    return cookie;
                }
            }
            return null;
        }
        return null;
    }
}
