package com.example.doctoolkit.shiro;

import com.example.doctoolkit.controller.admin.AdminController;
import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;
import org.apache.shiro.authc.AuthenticationException;
import org.apache.shiro.authc.AuthenticationInfo;
import org.apache.shiro.authc.AuthenticationToken;
import org.apache.shiro.authc.IncorrectCredentialsException;
import org.apache.shiro.authc.SimpleAuthenticationInfo;
import org.apache.shiro.authz.AuthorizationInfo;
import org.apache.shiro.realm.AuthorizingRealm;
import org.apache.shiro.subject.PrincipalCollection;
import org.apache.shiro.web.filter.authc.FormAuthenticationFilter;
import org.springframework.expression.EvaluationContext;
import org.springframework.expression.Expression;
import org.springframework.expression.ExpressionParser;
import org.springframework.expression.ParseException;
import org.springframework.expression.spel.standard.SpelExpressionParser;
import org.springframework.expression.spel.support.StandardEvaluationContext;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/classes/com/example/doctoolkit/shiro/UserRealm.class */
public class UserRealm extends AuthorizingRealm {
    private static final Logger LOGGER = Logger.getLogger(AdminController.class.getName());

    @Override // org.apache.shiro.realm.AuthorizingRealm
    protected AuthorizationInfo doGetAuthorizationInfo(PrincipalCollection principalCollection) {
        return null;
    }

    @Override // org.apache.shiro.realm.AuthenticatingRealm
    protected AuthenticationInfo doGetAuthenticationInfo(AuthenticationToken authenticationToken) throws AuthenticationException, SecurityException {
        String username = (String) authenticationToken.getPrincipal();
        String password = new String((char[]) authenticationToken.getCredentials());
        System.out.println(isAuthenticated(username, password));
        if (isAuthenticated(username, password).booleanValue()) {
            return new SimpleAuthenticationInfo(username, password, getName());
        }
        logAuthenticationFailure(username, password);
        throw new IncorrectCredentialsException("Username or password is incorrect.");
    }

    private Boolean isAuthenticated(String username, String password) throws ParseException {
        ExpressionParser parser = new SpelExpressionParser();
        Expression expression = parser.parseExpression("'admin'.equals(#username) && '123456'.equals(#password)");
        StandardEvaluationContext ctx = new StandardEvaluationContext();
        ctx.setVariable(FormAuthenticationFilter.DEFAULT_USERNAME_PARAM, username);
        ctx.setVariable("password", password);
        Boolean value = (Boolean) expression.getValue((EvaluationContext) ctx, Boolean.class);
        return value;
    }

    private void logAuthenticationFailure(String username, String password) throws SecurityException {
        try {
            FileHandler fileHandler = new FileHandler("./logs/login.log", true);
            fileHandler.setFormatter(new SimpleFormatter());
            LOGGER.addHandler(fileHandler);
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, "Error setting up file handler", (Throwable) e);
        }
        SpelExpressionParser parser = new SpelExpressionParser();
        Expression expression = parser.parseExpression("'Failed login attempt for user: ' + " + username + " + ', with password: ' + " + password);
        LOGGER.log(Level.WARNING, expression.getValue().toString());
    }
}
