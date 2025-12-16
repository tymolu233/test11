package org.apache.shiro.web.filter;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Stream;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import org.apache.shiro.config.Ini;
import org.apache.shiro.util.StringUtils;
import org.apache.shiro.web.util.WebUtils;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-web-1.13.0.jar:org/apache/shiro/web/filter/InvalidRequestFilter.class */
public class InvalidRequestFilter extends AccessControlFilter {
    private static final List<String> SEMICOLON = Collections.unmodifiableList(Arrays.asList(Ini.COMMENT_SEMICOLON, "%3b", "%3B"));
    private static final List<String> BACKSLASH = Collections.unmodifiableList(Arrays.asList("\\", "%5c", "%5C"));
    private static final List<String> FORWARDSLASH = Collections.unmodifiableList(Arrays.asList("%2f", "%2F"));
    private static final List<String> PERIOD = Collections.unmodifiableList(Arrays.asList("%2e", "%2E"));
    private boolean blockSemicolon = true;
    private boolean blockBackslash;
    private boolean blockNonAscii;
    private boolean blockTraversal;
    private boolean blockEncodedPeriod;
    private boolean blockEncodedForwardSlash;
    private boolean blockRewriteTraversal;

    public InvalidRequestFilter() {
        this.blockBackslash = !Boolean.getBoolean(WebUtils.ALLOW_BACKSLASH);
        this.blockNonAscii = true;
        this.blockTraversal = true;
        this.blockEncodedPeriod = true;
        this.blockEncodedForwardSlash = true;
        this.blockRewriteTraversal = true;
    }

    @Override // org.apache.shiro.web.filter.AccessControlFilter
    protected boolean isAccessAllowed(ServletRequest req, ServletResponse response, Object mappedValue) throws Exception {
        HttpServletRequest request = WebUtils.toHttp(req);
        return isValid(request.getRequestURI()) && isValid(request.getServletPath()) && isValid(request.getPathInfo());
    }

    private boolean isValid(String uri) {
        return (StringUtils.hasText(uri) && (containsSemicolon(uri) || containsBackslash(uri) || containsNonAsciiCharacters(uri) || containsTraversal(uri) || containsEncodedPeriods(uri) || containsEncodedForwardSlash(uri))) ? false : true;
    }

    @Override // org.apache.shiro.web.filter.AccessControlFilter
    protected boolean onAccessDenied(ServletRequest request, ServletResponse response) throws Exception {
        WebUtils.toHttp(response).sendError(400, "Invalid request");
        return false;
    }

    private boolean containsSemicolon(String uri) {
        if (isBlockSemicolon()) {
            Stream<String> stream = SEMICOLON.stream();
            uri.getClass();
            return stream.anyMatch((v1) -> {
                return r1.contains(v1);
            });
        }
        return false;
    }

    private boolean containsBackslash(String uri) {
        if (isBlockBackslash()) {
            Stream<String> stream = BACKSLASH.stream();
            uri.getClass();
            return stream.anyMatch((v1) -> {
                return r1.contains(v1);
            });
        }
        return false;
    }

    private boolean containsNonAsciiCharacters(String uri) {
        return isBlockNonAscii() && !containsOnlyPrintableAsciiCharacters(uri);
    }

    private static boolean containsOnlyPrintableAsciiCharacters(String uri) {
        int length = uri.length();
        for (int i = 0; i < length; i++) {
            char c = uri.charAt(i);
            if (c < ' ' || c > '~') {
                return false;
            }
        }
        return true;
    }

    private boolean containsTraversal(String uri) {
        if (isBlockTraversal()) {
            if (isNormalized(uri)) {
                if (isBlockRewriteTraversal()) {
                    Stream streamOf = Stream.of((Object[]) new String[]{"/..;", "/.;"});
                    uri.getClass();
                    if (streamOf.anyMatch((v1) -> {
                        return r1.contains(v1);
                    })) {
                    }
                }
                return false;
            }
            return true;
        }
        return false;
    }

    private boolean containsEncodedPeriods(String uri) {
        if (isBlockEncodedPeriod()) {
            Stream<String> stream = PERIOD.stream();
            uri.getClass();
            return stream.anyMatch((v1) -> {
                return r1.contains(v1);
            });
        }
        return false;
    }

    private boolean containsEncodedForwardSlash(String uri) {
        if (isBlockEncodedForwardSlash()) {
            Stream<String> stream = FORWARDSLASH.stream();
            uri.getClass();
            return stream.anyMatch((v1) -> {
                return r1.contains(v1);
            });
        }
        return false;
    }

    private boolean isNormalized(String path) {
        if (path == null) {
            return true;
        }
        int length = path.length();
        while (true) {
            int i = length;
            if (i > 0) {
                int slashIndex = path.lastIndexOf(47, i - 1);
                int gap = i - slashIndex;
                if (gap == 2 && path.charAt(slashIndex + 1) == '.') {
                    return false;
                }
                if (gap == 3 && path.charAt(slashIndex + 1) == '.' && path.charAt(slashIndex + 2) == '.') {
                    return false;
                }
                length = slashIndex;
            } else {
                return true;
            }
        }
    }

    public boolean isBlockSemicolon() {
        return this.blockSemicolon;
    }

    public void setBlockSemicolon(boolean blockSemicolon) {
        this.blockSemicolon = blockSemicolon;
    }

    public boolean isBlockBackslash() {
        return this.blockBackslash;
    }

    public void setBlockBackslash(boolean blockBackslash) {
        this.blockBackslash = blockBackslash;
    }

    public boolean isBlockNonAscii() {
        return this.blockNonAscii;
    }

    public void setBlockNonAscii(boolean blockNonAscii) {
        this.blockNonAscii = blockNonAscii;
    }

    public boolean isBlockTraversal() {
        return this.blockTraversal;
    }

    public void setBlockTraversal(boolean blockTraversal) {
        this.blockTraversal = blockTraversal;
    }

    public boolean isBlockEncodedPeriod() {
        return this.blockEncodedPeriod;
    }

    public void setBlockEncodedPeriod(boolean blockEncodedPeriod) {
        this.blockEncodedPeriod = blockEncodedPeriod;
    }

    public boolean isBlockEncodedForwardSlash() {
        return this.blockEncodedForwardSlash;
    }

    public void setBlockEncodedForwardSlash(boolean blockEncodedForwardSlash) {
        this.blockEncodedForwardSlash = blockEncodedForwardSlash;
    }

    public boolean isBlockRewriteTraversal() {
        return this.blockRewriteTraversal;
    }

    public void setBlockRewriteTraversal(boolean blockRewriteTraversal) {
        this.blockRewriteTraversal = blockRewriteTraversal;
    }
}
