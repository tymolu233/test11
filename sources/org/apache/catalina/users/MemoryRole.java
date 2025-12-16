package org.apache.catalina.users;

import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.apache.tomcat.util.security.Escape;

@Deprecated
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/tomcat-embed-core-9.0.68.jar:org/apache/catalina/users/MemoryRole.class */
public class MemoryRole extends GenericRole<MemoryUserDatabase> {
    MemoryRole(MemoryUserDatabase database, String rolename, String description) {
        super(database, rolename, description);
    }

    @Override // java.security.Principal
    public String toString() {
        StringBuilder sb = new StringBuilder("<role rolename=\"");
        sb.append(Escape.xml(this.rolename));
        sb.append(OperatorName.SHOW_TEXT_LINE_AND_SPACE);
        if (this.description != null) {
            sb.append(" description=\"");
            sb.append(Escape.xml(this.description));
            sb.append(OperatorName.SHOW_TEXT_LINE_AND_SPACE);
        }
        sb.append("/>");
        return sb.toString();
    }
}
