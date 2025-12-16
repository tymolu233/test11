package org.apache.shiro.jndi;

import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Properties;
import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NameNotFoundException;
import javax.naming.NamingException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/jndi/JndiTemplate.class */
public class JndiTemplate {
    private static final Logger log = LoggerFactory.getLogger((Class<?>) JndiTemplate.class);
    private Properties environment;

    public JndiTemplate() {
    }

    public JndiTemplate(Properties environment) {
        this.environment = environment;
    }

    public void setEnvironment(Properties environment) {
        this.environment = environment;
    }

    public Properties getEnvironment() {
        return this.environment;
    }

    public Object execute(JndiCallback contextCallback) throws NamingException {
        Context ctx = createInitialContext();
        try {
            return contextCallback.doInContext(ctx);
        } finally {
            try {
                ctx.close();
            } catch (NamingException e) {
                log.debug("Could not close JNDI InitialContext", e);
            }
        }
    }

    protected Context createInitialContext() throws NamingException {
        Properties env = getEnvironment();
        Hashtable icEnv = null;
        if (env != null) {
            icEnv = new Hashtable(env.size());
            Enumeration en = env.propertyNames();
            while (en.hasMoreElements()) {
                String key = (String) en.nextElement();
                icEnv.put(key, env.getProperty(key));
            }
        }
        return new InitialContext(icEnv);
    }

    /* renamed from: org.apache.shiro.jndi.JndiTemplate$1 */
    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/jndi/JndiTemplate$1.class */
    class C03461 implements JndiCallback {
        final /* synthetic */ String val$name;

        C03461(String str) {
            str = str;
        }

        @Override // org.apache.shiro.jndi.JndiCallback
        public Object doInContext(Context ctx) throws NamingException, NameNotFoundException {
            Object located = ctx.lookup(str);
            if (located == null) {
                throw new NameNotFoundException("JNDI object with [" + str + "] not found: JNDI implementation returned null");
            }
            return located;
        }
    }

    public Object lookup(String name) throws NamingException {
        log.debug("Looking up JNDI object with name '{}'", name);
        return execute(new JndiCallback() { // from class: org.apache.shiro.jndi.JndiTemplate.1
            final /* synthetic */ String val$name;

            C03461(String name2) {
                str = name2;
            }

            @Override // org.apache.shiro.jndi.JndiCallback
            public Object doInContext(Context ctx) throws NamingException, NameNotFoundException {
                Object located = ctx.lookup(str);
                if (located == null) {
                    throw new NameNotFoundException("JNDI object with [" + str + "] not found: JNDI implementation returned null");
                }
                return located;
            }
        });
    }

    public Object lookup(String name, Class requiredType) throws NamingException {
        Object jndiObject = lookup(name);
        if (requiredType != null && !requiredType.isInstance(jndiObject)) {
            String msg = "Jndi object acquired under name '" + name + "' is of type [" + jndiObject.getClass().getName() + "] and not assignable to the required type [" + requiredType.getName() + "].";
            throw new NamingException(msg);
        }
        return jndiObject;
    }

    /* renamed from: org.apache.shiro.jndi.JndiTemplate$2 */
    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/jndi/JndiTemplate$2.class */
    class C03472 implements JndiCallback {
        final /* synthetic */ String val$name;
        final /* synthetic */ Object val$object;

        C03472(String str, Object obj) {
            str = str;
            obj = obj;
        }

        @Override // org.apache.shiro.jndi.JndiCallback
        public Object doInContext(Context ctx) throws NamingException {
            ctx.bind(str, obj);
            return null;
        }
    }

    public void bind(String name, Object object) throws NamingException {
        log.debug("Binding JNDI object with name '{}'", name);
        execute(new JndiCallback() { // from class: org.apache.shiro.jndi.JndiTemplate.2
            final /* synthetic */ String val$name;
            final /* synthetic */ Object val$object;

            C03472(String name2, Object object2) {
                str = name2;
                obj = object2;
            }

            @Override // org.apache.shiro.jndi.JndiCallback
            public Object doInContext(Context ctx) throws NamingException {
                ctx.bind(str, obj);
                return null;
            }
        });
    }

    /* renamed from: org.apache.shiro.jndi.JndiTemplate$3 */
    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/jndi/JndiTemplate$3.class */
    class C03483 implements JndiCallback {
        final /* synthetic */ String val$name;
        final /* synthetic */ Object val$object;

        C03483(String str, Object obj) {
            str = str;
            obj = obj;
        }

        @Override // org.apache.shiro.jndi.JndiCallback
        public Object doInContext(Context ctx) throws NamingException {
            ctx.rebind(str, obj);
            return null;
        }
    }

    public void rebind(String name, Object object) throws NamingException {
        log.debug("Rebinding JNDI object with name '{}'", name);
        execute(new JndiCallback() { // from class: org.apache.shiro.jndi.JndiTemplate.3
            final /* synthetic */ String val$name;
            final /* synthetic */ Object val$object;

            C03483(String name2, Object object2) {
                str = name2;
                obj = object2;
            }

            @Override // org.apache.shiro.jndi.JndiCallback
            public Object doInContext(Context ctx) throws NamingException {
                ctx.rebind(str, obj);
                return null;
            }
        });
    }

    /* renamed from: org.apache.shiro.jndi.JndiTemplate$4 */
    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/jndi/JndiTemplate$4.class */
    class C03494 implements JndiCallback {
        final /* synthetic */ String val$name;

        C03494(String str) {
            str = str;
        }

        @Override // org.apache.shiro.jndi.JndiCallback
        public Object doInContext(Context ctx) throws NamingException {
            ctx.unbind(str);
            return null;
        }
    }

    public void unbind(String name) throws NamingException {
        log.debug("Unbinding JNDI object with name '{}'", name);
        execute(new JndiCallback() { // from class: org.apache.shiro.jndi.JndiTemplate.4
            final /* synthetic */ String val$name;

            C03494(String name2) {
                str = name2;
            }

            @Override // org.apache.shiro.jndi.JndiCallback
            public Object doInContext(Context ctx) throws NamingException {
                ctx.unbind(str);
                return null;
            }
        });
    }
}
