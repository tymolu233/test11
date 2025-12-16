package org.apache.catalina.users;

import org.apache.catalina.UserDatabase;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/tomcat-embed-core-9.0.68.jar:org/apache/catalina/users/SparseUserDatabase.class */
public abstract class SparseUserDatabase implements UserDatabase {
    @Override // org.apache.catalina.UserDatabase
    public boolean isSparse() {
        return true;
    }
}
