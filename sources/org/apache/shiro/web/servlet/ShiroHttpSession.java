package org.apache.shiro.web.servlet;

import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import javax.servlet.http.HttpSessionBindingEvent;
import javax.servlet.http.HttpSessionBindingListener;
import org.apache.shiro.session.InvalidSessionException;
import org.apache.shiro.session.Session;
import org.apache.shiro.web.session.HttpServletSession;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-web-1.13.0.jar:org/apache/shiro/web/servlet/ShiroHttpSession.class */
public class ShiroHttpSession implements HttpSession {
    public static final String DEFAULT_SESSION_ID_NAME = "JSESSIONID";
    private static final Enumeration EMPTY_ENUMERATION = new Enumeration() { // from class: org.apache.shiro.web.servlet.ShiroHttpSession.1
        @Override // java.util.Enumeration
        public boolean hasMoreElements() {
            return false;
        }

        @Override // java.util.Enumeration
        public Object nextElement() {
            return null;
        }
    };
    private static final javax.servlet.http.HttpSessionContext HTTP_SESSION_CONTEXT = new javax.servlet.http.HttpSessionContext() { // from class: org.apache.shiro.web.servlet.ShiroHttpSession.2
        @Override // javax.servlet.http.HttpSessionContext
        public HttpSession getSession(String s) {
            return null;
        }

        @Override // javax.servlet.http.HttpSessionContext
        public Enumeration getIds() {
            return ShiroHttpSession.EMPTY_ENUMERATION;
        }
    };
    protected ServletContext servletContext;
    protected HttpServletRequest currentRequest;
    protected Session session;

    public ShiroHttpSession(Session session, HttpServletRequest currentRequest, ServletContext servletContext) {
        this.servletContext = null;
        this.currentRequest = null;
        this.session = null;
        if (session instanceof HttpServletSession) {
            throw new IllegalArgumentException("Session constructor argument cannot be an instance of HttpServletSession.  This is enforced to prevent circular dependencies and infinite loops.");
        }
        this.session = session;
        this.currentRequest = currentRequest;
        this.servletContext = servletContext;
    }

    public Session getSession() {
        return this.session;
    }

    @Override // javax.servlet.http.HttpSession, org.apache.catalina.Session
    public long getCreationTime() {
        try {
            return getSession().getStartTimestamp().getTime();
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    @Override // javax.servlet.http.HttpSession, org.apache.catalina.Session
    public String getId() {
        return getSession().getId().toString();
    }

    @Override // javax.servlet.http.HttpSession, org.apache.catalina.Session
    public long getLastAccessedTime() {
        return getSession().getLastAccessTime().getTime();
    }

    @Override // javax.servlet.http.HttpSession
    public ServletContext getServletContext() {
        return this.servletContext;
    }

    @Override // javax.servlet.http.HttpSession, org.apache.catalina.Session
    public void setMaxInactiveInterval(int i) {
        try {
            getSession().setTimeout(i * 1000);
        } catch (InvalidSessionException e) {
            throw new IllegalStateException(e);
        }
    }

    @Override // javax.servlet.http.HttpSession, org.apache.catalina.Session
    public int getMaxInactiveInterval() {
        try {
            return new Long(getSession().getTimeout() / 1000).intValue();
        } catch (InvalidSessionException e) {
            throw new IllegalStateException(e);
        }
    }

    @Override // javax.servlet.http.HttpSession
    public javax.servlet.http.HttpSessionContext getSessionContext() {
        return HTTP_SESSION_CONTEXT;
    }

    @Override // javax.servlet.http.HttpSession
    public Object getAttribute(String s) {
        try {
            return getSession().getAttribute(s);
        } catch (InvalidSessionException e) {
            throw new IllegalStateException(e);
        }
    }

    @Override // javax.servlet.http.HttpSession
    public Object getValue(String s) {
        return getAttribute(s);
    }

    protected Set<String> getKeyNames() {
        Set<String> keyNames;
        try {
            Collection<Object> keySet = getSession().getAttributeKeys();
            if (keySet != null && !keySet.isEmpty()) {
                keyNames = new HashSet(keySet.size());
                for (Object o : keySet) {
                    keyNames.add(o.toString());
                }
            } else {
                keyNames = Collections.EMPTY_SET;
            }
            return keyNames;
        } catch (InvalidSessionException e) {
            throw new IllegalStateException(e);
        }
    }

    @Override // javax.servlet.http.HttpSession
    public Enumeration getAttributeNames() {
        Set<String> keyNames = getKeyNames();
        final Iterator iterator = keyNames.iterator();
        return new Enumeration() { // from class: org.apache.shiro.web.servlet.ShiroHttpSession.3
            @Override // java.util.Enumeration
            public boolean hasMoreElements() {
                return iterator.hasNext();
            }

            @Override // java.util.Enumeration
            public Object nextElement() {
                return iterator.next();
            }
        };
    }

    @Override // javax.servlet.http.HttpSession
    public String[] getValueNames() {
        Set<String> keyNames = getKeyNames();
        String[] array = new String[keyNames.size()];
        if (keyNames.size() > 0) {
            array = (String[]) keyNames.toArray(array);
        }
        return array;
    }

    protected void afterBound(String s, Object o) {
        if (o instanceof HttpSessionBindingListener) {
            HttpSessionBindingListener listener = (HttpSessionBindingListener) o;
            HttpSessionBindingEvent event = new HttpSessionBindingEvent(this, s, o);
            listener.valueBound(event);
        }
    }

    protected void afterUnbound(String s, Object o) {
        if (o instanceof HttpSessionBindingListener) {
            HttpSessionBindingListener listener = (HttpSessionBindingListener) o;
            HttpSessionBindingEvent event = new HttpSessionBindingEvent(this, s, o);
            listener.valueUnbound(event);
        }
    }

    @Override // javax.servlet.http.HttpSession
    public void setAttribute(String s, Object o) {
        try {
            getSession().setAttribute(s, o);
            afterBound(s, o);
        } catch (InvalidSessionException e) {
            try {
                afterUnbound(s, o);
                throw new IllegalStateException(e);
            } catch (Throwable th) {
                throw new IllegalStateException(e);
            }
        }
    }

    @Override // javax.servlet.http.HttpSession
    public void putValue(String s, Object o) {
        setAttribute(s, o);
    }

    @Override // javax.servlet.http.HttpSession
    public void removeAttribute(String s) {
        try {
            Object attribute = getSession().removeAttribute(s);
            afterUnbound(s, attribute);
        } catch (InvalidSessionException e) {
            throw new IllegalStateException(e);
        }
    }

    @Override // javax.servlet.http.HttpSession
    public void removeValue(String s) {
        removeAttribute(s);
    }

    @Override // javax.servlet.http.HttpSession
    public void invalidate() {
        try {
            getSession().stop();
        } catch (InvalidSessionException e) {
            throw new IllegalStateException(e);
        }
    }

    @Override // javax.servlet.http.HttpSession
    public boolean isNew() {
        Boolean value = (Boolean) this.currentRequest.getAttribute(ShiroHttpServletRequest.REFERENCED_SESSION_IS_NEW);
        return value != null && value.equals(Boolean.TRUE);
    }
}
