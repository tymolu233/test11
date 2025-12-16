package org.apache.shiro.realm.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import javax.sql.DataSource;
import org.apache.shiro.authc.AccountException;
import org.apache.shiro.authc.AuthenticationException;
import org.apache.shiro.authc.AuthenticationInfo;
import org.apache.shiro.authc.AuthenticationToken;
import org.apache.shiro.authc.SimpleAuthenticationInfo;
import org.apache.shiro.authc.UnknownAccountException;
import org.apache.shiro.authc.UsernamePasswordToken;
import org.apache.shiro.authz.AuthorizationException;
import org.apache.shiro.authz.AuthorizationInfo;
import org.apache.shiro.authz.SimpleAuthorizationInfo;
import org.apache.shiro.codec.Base64;
import org.apache.shiro.config.ConfigurationException;
import org.apache.shiro.realm.AuthorizingRealm;
import org.apache.shiro.subject.PrincipalCollection;
import org.apache.shiro.util.ByteSource;
import org.apache.shiro.util.JdbcUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/realm/jdbc/JdbcRealm.class */
public class JdbcRealm extends AuthorizingRealm {
    protected static final String DEFAULT_AUTHENTICATION_QUERY = "select password from users where username = ?";
    protected static final String DEFAULT_SALTED_AUTHENTICATION_QUERY = "select password, password_salt from users where username = ?";
    protected static final String DEFAULT_USER_ROLES_QUERY = "select role_name from user_roles where username = ?";
    protected static final String DEFAULT_PERMISSIONS_QUERY = "select permission from roles_permissions where role_name = ?";
    private static final Logger log = LoggerFactory.getLogger((Class<?>) JdbcRealm.class);
    protected DataSource dataSource;
    protected String authenticationQuery = DEFAULT_AUTHENTICATION_QUERY;
    protected String userRolesQuery = DEFAULT_USER_ROLES_QUERY;
    protected String permissionsQuery = DEFAULT_PERMISSIONS_QUERY;
    protected boolean permissionsLookupEnabled = false;
    protected SaltStyle saltStyle = SaltStyle.NO_SALT;
    protected boolean saltIsBase64Encoded = true;

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/realm/jdbc/JdbcRealm$SaltStyle.class */
    public enum SaltStyle {
        NO_SALT,
        CRYPT,
        COLUMN,
        EXTERNAL
    }

    public void setDataSource(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public void setAuthenticationQuery(String authenticationQuery) {
        this.authenticationQuery = authenticationQuery;
    }

    public void setUserRolesQuery(String userRolesQuery) {
        this.userRolesQuery = userRolesQuery;
    }

    public void setPermissionsQuery(String permissionsQuery) {
        this.permissionsQuery = permissionsQuery;
    }

    public void setPermissionsLookupEnabled(boolean permissionsLookupEnabled) {
        this.permissionsLookupEnabled = permissionsLookupEnabled;
    }

    public void setSaltStyle(SaltStyle saltStyle) {
        this.saltStyle = saltStyle;
        if (saltStyle == SaltStyle.COLUMN && this.authenticationQuery.equals(DEFAULT_AUTHENTICATION_QUERY)) {
            this.authenticationQuery = DEFAULT_SALTED_AUTHENTICATION_QUERY;
        }
    }

    public void setSaltIsBase64Encoded(boolean saltIsBase64Encoded) {
        this.saltIsBase64Encoded = saltIsBase64Encoded;
    }

    @Override // org.apache.shiro.realm.AuthenticatingRealm
    protected AuthenticationInfo doGetAuthenticationInfo(AuthenticationToken token) throws AuthenticationException {
        UsernamePasswordToken upToken = (UsernamePasswordToken) token;
        String username = upToken.getUsername();
        if (username == null) {
            throw new AccountException("Null usernames are not allowed by this realm.");
        }
        Connection conn = null;
        try {
            try {
                conn = this.dataSource.getConnection();
                String password = null;
                String salt = null;
                switch (this.saltStyle) {
                    case NO_SALT:
                        password = getPasswordForUser(conn, username)[0];
                        break;
                    case CRYPT:
                        throw new ConfigurationException("Not implemented yet");
                    case COLUMN:
                        String[] queryResults = getPasswordForUser(conn, username);
                        password = queryResults[0];
                        salt = queryResults[1];
                        break;
                    case EXTERNAL:
                        password = getPasswordForUser(conn, username)[0];
                        salt = getSaltForUser(username);
                        break;
                }
                if (password == null) {
                    throw new UnknownAccountException("No account found for user [" + username + "]");
                }
                SimpleAuthenticationInfo info = new SimpleAuthenticationInfo(username, password.toCharArray(), getName());
                if (salt != null) {
                    if (this.saltStyle == SaltStyle.COLUMN && this.saltIsBase64Encoded) {
                        info.setCredentialsSalt(ByteSource.Util.bytes(Base64.decode(salt)));
                    } else {
                        info.setCredentialsSalt(ByteSource.Util.bytes(salt));
                    }
                }
                return info;
            } catch (SQLException e) {
                String message = "There was a SQL error while authenticating user [" + username + "]";
                if (log.isErrorEnabled()) {
                    log.error(message, (Throwable) e);
                }
                throw new AuthenticationException(message, e);
            }
        } finally {
            JdbcUtils.closeConnection(conn);
        }
    }

    private String[] getPasswordForUser(Connection conn, String username) throws SQLException {
        String[] result;
        boolean returningSeparatedSalt = false;
        switch (this.saltStyle) {
            case NO_SALT:
            case CRYPT:
            case EXTERNAL:
                result = new String[1];
                break;
            case COLUMN:
            default:
                result = new String[2];
                returningSeparatedSalt = true;
                break;
        }
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            ps = conn.prepareStatement(this.authenticationQuery);
            ps.setString(1, username);
            rs = ps.executeQuery();
            boolean foundResult = false;
            while (rs.next()) {
                if (foundResult) {
                    throw new AuthenticationException("More than one user row found for user [" + username + "]. Usernames must be unique.");
                }
                result[0] = rs.getString(1);
                if (returningSeparatedSalt) {
                    result[1] = rs.getString(2);
                }
                foundResult = true;
            }
            JdbcUtils.closeResultSet(rs);
            JdbcUtils.closeStatement(ps);
            return result;
        } catch (Throwable th) {
            JdbcUtils.closeResultSet(rs);
            JdbcUtils.closeStatement(ps);
            throw th;
        }
    }

    /* JADX WARN: Finally extract failed */
    @Override // org.apache.shiro.realm.AuthorizingRealm
    protected AuthorizationInfo doGetAuthorizationInfo(PrincipalCollection principals) {
        if (principals == null) {
            throw new AuthorizationException("PrincipalCollection method argument cannot be null.");
        }
        String username = (String) getAvailablePrincipal(principals);
        Connection conn = null;
        Set<String> permissions = null;
        try {
            try {
                conn = this.dataSource.getConnection();
                Set<String> roleNames = getRoleNamesForUser(conn, username);
                if (this.permissionsLookupEnabled) {
                    permissions = getPermissions(conn, username, roleNames);
                }
                JdbcUtils.closeConnection(conn);
                SimpleAuthorizationInfo info = new SimpleAuthorizationInfo(roleNames);
                info.setStringPermissions(permissions);
                return info;
            } catch (SQLException e) {
                String message = "There was a SQL error while authorizing user [" + username + "]";
                if (log.isErrorEnabled()) {
                    log.error(message, (Throwable) e);
                }
                throw new AuthorizationException(message, e);
            }
        } catch (Throwable th) {
            JdbcUtils.closeConnection(conn);
            throw th;
        }
    }

    protected Set<String> getRoleNamesForUser(Connection conn, String username) throws SQLException {
        PreparedStatement ps = null;
        ResultSet rs = null;
        Set<String> roleNames = new LinkedHashSet<>();
        try {
            ps = conn.prepareStatement(this.userRolesQuery);
            ps.setString(1, username);
            rs = ps.executeQuery();
            while (rs.next()) {
                String roleName = rs.getString(1);
                if (roleName != null) {
                    roleNames.add(roleName);
                } else if (log.isWarnEnabled()) {
                    log.warn("Null role name found while retrieving role names for user [" + username + "]");
                }
            }
            JdbcUtils.closeResultSet(rs);
            JdbcUtils.closeStatement(ps);
            return roleNames;
        } catch (Throwable th) {
            JdbcUtils.closeResultSet(rs);
            JdbcUtils.closeStatement(ps);
            throw th;
        }
    }

    protected Set<String> getPermissions(Connection conn, String username, Collection<String> roleNames) throws SQLException {
        PreparedStatement ps = null;
        Set<String> permissions = new LinkedHashSet<>();
        try {
            ps = conn.prepareStatement(this.permissionsQuery);
            for (String roleName : roleNames) {
                ps.setString(1, roleName);
                ResultSet rs = null;
                try {
                    rs = ps.executeQuery();
                    while (rs.next()) {
                        String permissionString = rs.getString(1);
                        permissions.add(permissionString);
                    }
                    JdbcUtils.closeResultSet(rs);
                } finally {
                }
            }
            JdbcUtils.closeStatement(ps);
            return permissions;
        } catch (Throwable th) {
            JdbcUtils.closeStatement(ps);
            throw th;
        }
    }

    protected String getSaltForUser(String username) {
        return username;
    }
}
