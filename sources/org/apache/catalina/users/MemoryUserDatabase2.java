package org.apache.catalina.users;

import org.apache.catalina.Group;
import org.apache.catalina.Role;
import org.apache.shiro.realm.text.IniRealm;
import org.apache.tomcat.util.digester.AbstractObjectCreationFactory;
import org.xml.sax.Attributes;

/* compiled from: MemoryUserDatabase.java */
/* renamed from: org.apache.catalina.users.MemoryGroupCreationFactory */
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/tomcat-embed-core-9.0.68.jar:org/apache/catalina/users/MemoryGroupCreationFactory.class */
class MemoryUserDatabase2 extends AbstractObjectCreationFactory {
    private final MemoryUserDatabase database;

    public MemoryUserDatabase2(MemoryUserDatabase database) {
        this.database = database;
    }

    @Override // org.apache.tomcat.util.digester.AbstractObjectCreationFactory, org.apache.tomcat.util.digester.ObjectCreationFactory
    public Object createObject(Attributes attributes) {
        String rolename;
        String groupname = attributes.getValue("groupname");
        if (groupname == null) {
            groupname = attributes.getValue("name");
        }
        String description = attributes.getValue("description");
        String roles = attributes.getValue(IniRealm.ROLES_SECTION_NAME);
        Group group = this.database.findGroup(groupname);
        if (group == null) {
            group = this.database.createGroup(groupname, description);
        } else if (group.getDescription() == null) {
            group.setDescription(description);
        }
        if (roles != null) {
            while (roles.length() > 0) {
                int comma = roles.indexOf(44);
                if (comma >= 0) {
                    rolename = roles.substring(0, comma).trim();
                    roles = roles.substring(comma + 1);
                } else {
                    rolename = roles.trim();
                    roles = "";
                }
                if (rolename.length() > 0) {
                    Role role = this.database.findRole(rolename);
                    if (role == null) {
                        role = this.database.createRole(rolename, null);
                    }
                    group.addRole(role);
                }
            }
        }
        return group;
    }
}
