package org.apache.shiro.realm.ldap;

import javax.naming.NamingException;
import javax.naming.ldap.LdapContext;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/realm/ldap/LdapContextFactory.class */
public interface LdapContextFactory {
    LdapContext getSystemLdapContext() throws NamingException;

    @Deprecated
    LdapContext getLdapContext(String str, String str2) throws NamingException;

    LdapContext getLdapContext(Object obj, Object obj2) throws NamingException;
}
