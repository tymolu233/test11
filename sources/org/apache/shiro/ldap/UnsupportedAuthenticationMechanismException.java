package org.apache.shiro.ldap;

import org.apache.shiro.dao.InvalidResourceUsageException;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/ldap/UnsupportedAuthenticationMechanismException.class */
public class UnsupportedAuthenticationMechanismException extends InvalidResourceUsageException {
    public UnsupportedAuthenticationMechanismException(String message) {
        super(message);
    }

    public UnsupportedAuthenticationMechanismException(String message, Throwable cause) {
        super(message, cause);
    }
}
