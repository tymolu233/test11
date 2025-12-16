package org.apache.shiro.web.tags;

import org.apache.shiro.subject.Subject;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-web-1.13.0.jar:org/apache/shiro/web/tags/HasAnyRolesTag.class */
public class HasAnyRolesTag extends RoleTag {
    private static final String ROLE_NAMES_DELIMETER = ",";

    @Override // org.apache.shiro.web.tags.RoleTag
    protected boolean showTagBody(String roleNames) {
        boolean hasAnyRole = false;
        Subject subject = getSubject();
        if (subject != null) {
            String[] strArrSplit = roleNames.split(",");
            int length = strArrSplit.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                String role = strArrSplit[i];
                if (!subject.hasRole(role.trim())) {
                    i++;
                } else {
                    hasAnyRole = true;
                    break;
                }
            }
        }
        return hasAnyRole;
    }
}
