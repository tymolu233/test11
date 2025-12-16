package org.apache.shiro.util;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/util/RegExPatternMatcher.class */
public class RegExPatternMatcher implements PatternMatcher {
    private static final int DEFAULT = 32;
    private static final int CASE_INSENSITIVE = 34;
    private boolean caseInsensitive = false;

    @Override // org.apache.shiro.util.PatternMatcher
    public boolean matches(String pattern, String source) {
        if (pattern == null) {
            throw new IllegalArgumentException("pattern argument cannot be null.");
        }
        Pattern p = Pattern.compile(pattern, this.caseInsensitive ? 34 : 32);
        Matcher m = p.matcher(source);
        return m.matches();
    }

    public boolean isCaseInsensitive() {
        return this.caseInsensitive;
    }

    public void setCaseInsensitive(boolean caseInsensitive) {
        this.caseInsensitive = caseInsensitive;
    }
}
