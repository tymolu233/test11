package org.apache.shiro.authz;

import java.util.Collection;
import java.util.List;
import org.apache.shiro.subject.PrincipalCollection;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/authz/Authorizer.class */
public interface Authorizer {
    boolean isPermitted(PrincipalCollection principalCollection, String str);

    boolean isPermitted(PrincipalCollection principalCollection, Permission permission);

    boolean[] isPermitted(PrincipalCollection principalCollection, String... strArr);

    boolean[] isPermitted(PrincipalCollection principalCollection, List<Permission> list);

    boolean isPermittedAll(PrincipalCollection principalCollection, String... strArr);

    boolean isPermittedAll(PrincipalCollection principalCollection, Collection<Permission> collection);

    void checkPermission(PrincipalCollection principalCollection, String str) throws AuthorizationException;

    void checkPermission(PrincipalCollection principalCollection, Permission permission) throws AuthorizationException;

    void checkPermissions(PrincipalCollection principalCollection, String... strArr) throws AuthorizationException;

    void checkPermissions(PrincipalCollection principalCollection, Collection<Permission> collection) throws AuthorizationException;

    boolean hasRole(PrincipalCollection principalCollection, String str);

    boolean[] hasRoles(PrincipalCollection principalCollection, List<String> list);

    boolean hasAllRoles(PrincipalCollection principalCollection, Collection<String> collection);

    void checkRole(PrincipalCollection principalCollection, String str) throws AuthorizationException;

    void checkRoles(PrincipalCollection principalCollection, Collection<String> collection) throws AuthorizationException;

    void checkRoles(PrincipalCollection principalCollection, String... strArr) throws AuthorizationException;
}
