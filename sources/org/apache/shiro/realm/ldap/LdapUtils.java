package org.apache.shiro.realm.ldap;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import javax.naming.NamingEnumeration;
import javax.naming.NamingException;
import javax.naming.directory.Attribute;
import javax.naming.ldap.LdapContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/realm/ldap/LdapUtils.class */
public final class LdapUtils {
    private static final Logger log = LoggerFactory.getLogger((Class<?>) LdapUtils.class);

    public static void closeContext(LdapContext ctx) {
        if (ctx != null) {
            try {
                ctx.close();
            } catch (NamingException e) {
                log.error("Exception while closing LDAP context. ", e);
            }
        }
    }

    public static Collection<String> getAllAttributeValues(Attribute attr) throws NamingException {
        Set<String> values = new HashSet<>();
        NamingEnumeration ne = null;
        try {
            ne = attr.getAll();
            while (ne.hasMore()) {
                String value = (String) ne.next();
                values.add(value);
            }
            closeEnumeration(ne);
            return values;
        } catch (Throwable th) {
            closeEnumeration(ne);
            throw th;
        }
    }

    public static void closeEnumeration(NamingEnumeration ne) {
        if (ne != null) {
            try {
                ne.close();
            } catch (NamingException e) {
                log.error("Exception while closing NamingEnumeration: ", e);
            }
        }
    }
}
