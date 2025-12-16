package org.apache.shiro.spring.security.interceptor;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import org.aopalliance.intercept.MethodInterceptor;
import org.apache.shiro.aop.AnnotationResolver;
import org.apache.shiro.aop.MethodInvocation;
import org.apache.shiro.authz.aop.AnnotationsAuthorizingMethodInterceptor;
import org.apache.shiro.authz.aop.AuthenticatedAnnotationMethodInterceptor;
import org.apache.shiro.authz.aop.AuthorizingAnnotationMethodInterceptor;
import org.apache.shiro.authz.aop.GuestAnnotationMethodInterceptor;
import org.apache.shiro.authz.aop.PermissionAnnotationMethodInterceptor;
import org.apache.shiro.authz.aop.RoleAnnotationMethodInterceptor;
import org.apache.shiro.authz.aop.UserAnnotationMethodInterceptor;
import org.apache.shiro.spring.aop.SpringAnnotationResolver;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-spring-1.13.0.jar:org/apache/shiro/spring/security/interceptor/AopAllianceAnnotationsAuthorizingMethodInterceptor.class */
public class AopAllianceAnnotationsAuthorizingMethodInterceptor extends AnnotationsAuthorizingMethodInterceptor implements MethodInterceptor {
    public AopAllianceAnnotationsAuthorizingMethodInterceptor() {
        List<AuthorizingAnnotationMethodInterceptor> interceptors = new ArrayList<>(5);
        AnnotationResolver resolver = new SpringAnnotationResolver();
        interceptors.add(new RoleAnnotationMethodInterceptor(resolver));
        interceptors.add(new PermissionAnnotationMethodInterceptor(resolver));
        interceptors.add(new AuthenticatedAnnotationMethodInterceptor(resolver));
        interceptors.add(new UserAnnotationMethodInterceptor(resolver));
        interceptors.add(new GuestAnnotationMethodInterceptor(resolver));
        setMethodInterceptors(interceptors);
    }

    protected MethodInvocation createMethodInvocation(Object implSpecificMethodInvocation) {
        org.aopalliance.intercept.MethodInvocation mi = (org.aopalliance.intercept.MethodInvocation) implSpecificMethodInvocation;
        return new MethodInvocation() { // from class: org.apache.shiro.spring.security.interceptor.AopAllianceAnnotationsAuthorizingMethodInterceptor.1
            final /* synthetic */ org.aopalliance.intercept.MethodInvocation val$mi;

            C03541(org.aopalliance.intercept.MethodInvocation mi2) {
                methodInvocation = mi2;
            }

            @Override // org.apache.shiro.aop.MethodInvocation
            public Method getMethod() {
                return methodInvocation.getMethod();
            }

            @Override // org.apache.shiro.aop.MethodInvocation
            public Object[] getArguments() {
                return methodInvocation.getArguments();
            }

            public String toString() {
                return "Method invocation [" + methodInvocation.getMethod() + "]";
            }

            @Override // org.apache.shiro.aop.MethodInvocation
            public Object proceed() throws Throwable {
                return methodInvocation.proceed();
            }

            @Override // org.apache.shiro.aop.MethodInvocation
            public Object getThis() {
                return methodInvocation.getThis();
            }
        };
    }

    /* renamed from: org.apache.shiro.spring.security.interceptor.AopAllianceAnnotationsAuthorizingMethodInterceptor$1 */
    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-spring-1.13.0.jar:org/apache/shiro/spring/security/interceptor/AopAllianceAnnotationsAuthorizingMethodInterceptor$1.class */
    class C03541 implements MethodInvocation {
        final /* synthetic */ org.aopalliance.intercept.MethodInvocation val$mi;

        C03541(org.aopalliance.intercept.MethodInvocation mi2) {
            methodInvocation = mi2;
        }

        @Override // org.apache.shiro.aop.MethodInvocation
        public Method getMethod() {
            return methodInvocation.getMethod();
        }

        @Override // org.apache.shiro.aop.MethodInvocation
        public Object[] getArguments() {
            return methodInvocation.getArguments();
        }

        public String toString() {
            return "Method invocation [" + methodInvocation.getMethod() + "]";
        }

        @Override // org.apache.shiro.aop.MethodInvocation
        public Object proceed() throws Throwable {
            return methodInvocation.proceed();
        }

        @Override // org.apache.shiro.aop.MethodInvocation
        public Object getThis() {
            return methodInvocation.getThis();
        }
    }

    protected Object continueInvocation(Object aopAllianceMethodInvocation) throws Throwable {
        org.aopalliance.intercept.MethodInvocation mi = (org.aopalliance.intercept.MethodInvocation) aopAllianceMethodInvocation;
        return mi.proceed();
    }

    @Override // org.aopalliance.intercept.MethodInterceptor
    public Object invoke(org.aopalliance.intercept.MethodInvocation methodInvocation) throws Throwable {
        MethodInvocation mi = createMethodInvocation(methodInvocation);
        return super.invoke(mi);
    }
}
