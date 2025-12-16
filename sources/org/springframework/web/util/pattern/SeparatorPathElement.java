package org.springframework.web.util.pattern;

import org.springframework.web.util.pattern.PathPattern;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-web-5.3.23.jar:org/springframework/web/util/pattern/SeparatorPathElement.class */
class SeparatorPathElement extends PathElement {
    SeparatorPathElement(int pos, char separator) {
        super(pos, separator);
    }

    @Override // org.springframework.web.util.pattern.PathElement
    public boolean matches(int pathIndex, PathPattern.MatchingContext matchingContext) {
        if (pathIndex < matchingContext.pathLength && matchingContext.isSeparator(pathIndex)) {
            if (!isNoMorePattern()) {
                return this.next != null && this.next.matches(pathIndex + 1, matchingContext);
            }
            if (!matchingContext.determineRemainingPath) {
                return pathIndex + 1 == matchingContext.pathLength;
            }
            matchingContext.remainingPathIndex = pathIndex + 1;
            return true;
        }
        return false;
    }

    @Override // org.springframework.web.util.pattern.PathElement
    public int getNormalizedLength() {
        return 1;
    }

    @Override // org.springframework.web.util.pattern.PathElement
    public char[] getChars() {
        return new char[]{this.separator};
    }

    public String toString() {
        return "Separator(" + this.separator + ")";
    }
}
