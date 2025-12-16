package org.apache.shiro.session.mgt;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.text.DateFormat;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import org.apache.shiro.session.ExpiredSessionException;
import org.apache.shiro.session.InvalidSessionException;
import org.apache.shiro.session.StoppedSessionException;
import org.apache.shiro.util.CollectionUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/session/mgt/SimpleSession.class */
public class SimpleSession implements ValidatingSession, Serializable {
    private static final long serialVersionUID = -7125642695178165650L;
    private static final transient Logger log = LoggerFactory.getLogger((Class<?>) SimpleSession.class);
    protected static final long MILLIS_PER_SECOND = 1000;
    protected static final long MILLIS_PER_MINUTE = 60000;
    protected static final long MILLIS_PER_HOUR = 3600000;
    static int bitIndexCounter;
    private static final int ID_BIT_MASK;
    private static final int START_TIMESTAMP_BIT_MASK;
    private static final int STOP_TIMESTAMP_BIT_MASK;
    private static final int LAST_ACCESS_TIME_BIT_MASK;
    private static final int TIMEOUT_BIT_MASK;
    private static final int EXPIRED_BIT_MASK;
    private static final int HOST_BIT_MASK;
    private static final int ATTRIBUTES_BIT_MASK;

    /* renamed from: id */
    private transient Serializable f469id;
    private transient Date startTimestamp;
    private transient Date stopTimestamp;
    private transient Date lastAccessTime;
    private transient long timeout;
    private transient boolean expired;
    private transient String host;
    private transient Map<Object, Object> attributes;

    static {
        bitIndexCounter = 0;
        int i = bitIndexCounter;
        bitIndexCounter = i + 1;
        ID_BIT_MASK = 1 << i;
        int i2 = bitIndexCounter;
        bitIndexCounter = i2 + 1;
        START_TIMESTAMP_BIT_MASK = 1 << i2;
        int i3 = bitIndexCounter;
        bitIndexCounter = i3 + 1;
        STOP_TIMESTAMP_BIT_MASK = 1 << i3;
        int i4 = bitIndexCounter;
        bitIndexCounter = i4 + 1;
        LAST_ACCESS_TIME_BIT_MASK = 1 << i4;
        int i5 = bitIndexCounter;
        bitIndexCounter = i5 + 1;
        TIMEOUT_BIT_MASK = 1 << i5;
        int i6 = bitIndexCounter;
        bitIndexCounter = i6 + 1;
        EXPIRED_BIT_MASK = 1 << i6;
        int i7 = bitIndexCounter;
        bitIndexCounter = i7 + 1;
        HOST_BIT_MASK = 1 << i7;
        int i8 = bitIndexCounter;
        bitIndexCounter = i8 + 1;
        ATTRIBUTES_BIT_MASK = 1 << i8;
    }

    public SimpleSession() {
        this.timeout = AbstractSessionManager.DEFAULT_GLOBAL_SESSION_TIMEOUT;
        this.startTimestamp = new Date();
        this.lastAccessTime = this.startTimestamp;
    }

    public SimpleSession(String host) {
        this();
        this.host = host;
    }

    @Override // org.apache.shiro.session.Session
    public Serializable getId() {
        return this.f469id;
    }

    public void setId(Serializable id) {
        this.f469id = id;
    }

    @Override // org.apache.shiro.session.Session
    public Date getStartTimestamp() {
        return this.startTimestamp;
    }

    public void setStartTimestamp(Date startTimestamp) {
        this.startTimestamp = startTimestamp;
    }

    public Date getStopTimestamp() {
        return this.stopTimestamp;
    }

    public void setStopTimestamp(Date stopTimestamp) {
        this.stopTimestamp = stopTimestamp;
    }

    @Override // org.apache.shiro.session.Session
    public Date getLastAccessTime() {
        return this.lastAccessTime;
    }

    public void setLastAccessTime(Date lastAccessTime) {
        this.lastAccessTime = lastAccessTime;
    }

    public boolean isExpired() {
        return this.expired;
    }

    public void setExpired(boolean expired) {
        this.expired = expired;
    }

    @Override // org.apache.shiro.session.Session
    public long getTimeout() {
        return this.timeout;
    }

    @Override // org.apache.shiro.session.Session
    public void setTimeout(long timeout) {
        this.timeout = timeout;
    }

    @Override // org.apache.shiro.session.Session
    public String getHost() {
        return this.host;
    }

    public void setHost(String host) {
        this.host = host;
    }

    public Map<Object, Object> getAttributes() {
        return this.attributes;
    }

    public void setAttributes(Map<Object, Object> attributes) {
        this.attributes = attributes;
    }

    @Override // org.apache.shiro.session.Session
    public void touch() {
        this.lastAccessTime = new Date();
    }

    @Override // org.apache.shiro.session.Session
    public void stop() {
        if (this.stopTimestamp == null) {
            this.stopTimestamp = new Date();
        }
    }

    protected boolean isStopped() {
        return getStopTimestamp() != null;
    }

    protected void expire() {
        stop();
        this.expired = true;
    }

    @Override // org.apache.shiro.session.mgt.ValidatingSession
    public boolean isValid() {
        return (isStopped() || isExpired()) ? false : true;
    }

    protected boolean isTimedOut() {
        if (isExpired()) {
            return true;
        }
        long timeout = getTimeout();
        if (timeout >= 0) {
            Date lastAccessTime = getLastAccessTime();
            if (lastAccessTime == null) {
                String msg = "session.lastAccessTime for session with id [" + getId() + "] is null.  This value must be set at least once, preferably at least upon instantiation.  Please check the " + getClass().getName() + " implementation and ensure this value will be set (perhaps in the constructor?)";
                throw new IllegalStateException(msg);
            }
            long expireTimeMillis = System.currentTimeMillis() - timeout;
            Date expireTime = new Date(expireTimeMillis);
            return lastAccessTime.before(expireTime);
        }
        if (log.isTraceEnabled()) {
            log.trace("No timeout for session with id [" + getId() + "].  Session is not considered expired.");
            return false;
        }
        return false;
    }

    @Override // org.apache.shiro.session.mgt.ValidatingSession
    public void validate() throws InvalidSessionException {
        if (isStopped()) {
            throw new StoppedSessionException("Session with id [" + getId() + "] has been explicitly stopped.  No further interaction under this session is allowed.");
        }
        if (isTimedOut()) {
            expire();
            Date lastAccessTime = getLastAccessTime();
            long timeout = getTimeout();
            Serializable sessionId = getId();
            DateFormat df = DateFormat.getInstance();
            String msg = "Session with id [" + sessionId + "] has expired. Last access time: " + df.format(lastAccessTime) + ".  Current time: " + df.format(new Date()) + ".  Session timeout is set to " + (timeout / 1000) + " seconds (" + (timeout / 60000) + " minutes)";
            if (log.isTraceEnabled()) {
                log.trace(msg);
            }
            throw new ExpiredSessionException(msg);
        }
    }

    private Map<Object, Object> getAttributesLazy() {
        Map<Object, Object> attributes = getAttributes();
        if (attributes == null) {
            attributes = new HashMap();
            setAttributes(attributes);
        }
        return attributes;
    }

    @Override // org.apache.shiro.session.Session
    public Collection<Object> getAttributeKeys() throws InvalidSessionException {
        Map<Object, Object> attributes = getAttributes();
        if (attributes == null) {
            return Collections.emptySet();
        }
        return attributes.keySet();
    }

    @Override // org.apache.shiro.session.Session
    public Object getAttribute(Object key) {
        Map<Object, Object> attributes = getAttributes();
        if (attributes == null) {
            return null;
        }
        return attributes.get(key);
    }

    @Override // org.apache.shiro.session.Session
    public void setAttribute(Object key, Object value) {
        if (value == null) {
            removeAttribute(key);
        } else {
            getAttributesLazy().put(key, value);
        }
    }

    @Override // org.apache.shiro.session.Session
    public Object removeAttribute(Object key) {
        Map<Object, Object> attributes = getAttributes();
        if (attributes == null) {
            return null;
        }
        return attributes.remove(key);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SimpleSession) {
            SimpleSession other = (SimpleSession) obj;
            Serializable thisId = getId();
            Serializable otherId = other.getId();
            if (thisId != null && otherId != null) {
                return thisId.equals(otherId);
            }
            return onEquals(other);
        }
        return false;
    }

    protected boolean onEquals(SimpleSession ss) {
        if (getStartTimestamp() == null ? ss.getStartTimestamp() == null : getStartTimestamp().equals(ss.getStartTimestamp())) {
            if (getStopTimestamp() == null ? ss.getStopTimestamp() == null : getStopTimestamp().equals(ss.getStopTimestamp())) {
                if (getLastAccessTime() == null ? ss.getLastAccessTime() == null : getLastAccessTime().equals(ss.getLastAccessTime())) {
                    if (getTimeout() == ss.getTimeout() && isExpired() == ss.isExpired() && (getHost() == null ? ss.getHost() == null : getHost().equals(ss.getHost())) && (getAttributes() == null ? ss.getAttributes() == null : getAttributes().equals(ss.getAttributes()))) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public int hashCode() {
        Serializable id = getId();
        if (id != null) {
            return id.hashCode();
        }
        int hashCode = getStartTimestamp() != null ? getStartTimestamp().hashCode() : 0;
        return (31 * ((31 * ((31 * ((31 * ((31 * ((31 * hashCode) + (getStopTimestamp() != null ? getStopTimestamp().hashCode() : 0))) + (getLastAccessTime() != null ? getLastAccessTime().hashCode() : 0))) + Long.valueOf(Math.max(getTimeout(), 0L)).hashCode())) + Boolean.valueOf(isExpired()).hashCode())) + (getHost() != null ? getHost().hashCode() : 0))) + (getAttributes() != null ? getAttributes().hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getName()).append(",id=").append(getId());
        return sb.toString();
    }

    private void writeObject(ObjectOutputStream out) throws IOException {
        out.defaultWriteObject();
        short alteredFieldsBitMask = getAlteredFieldsBitMask();
        out.writeShort(alteredFieldsBitMask);
        if (this.f469id != null) {
            out.writeObject(this.f469id);
        }
        if (this.startTimestamp != null) {
            out.writeObject(this.startTimestamp);
        }
        if (this.stopTimestamp != null) {
            out.writeObject(this.stopTimestamp);
        }
        if (this.lastAccessTime != null) {
            out.writeObject(this.lastAccessTime);
        }
        if (this.timeout != 0) {
            out.writeLong(this.timeout);
        }
        if (this.expired) {
            out.writeBoolean(this.expired);
        }
        if (this.host != null) {
            out.writeUTF(this.host);
        }
        if (!CollectionUtils.isEmpty(this.attributes)) {
            out.writeObject(this.attributes);
        }
    }

    private void readObject(ObjectInputStream in) throws ClassNotFoundException, IOException {
        in.defaultReadObject();
        short bitMask = in.readShort();
        if (isFieldPresent(bitMask, ID_BIT_MASK)) {
            this.f469id = (Serializable) in.readObject();
        }
        if (isFieldPresent(bitMask, START_TIMESTAMP_BIT_MASK)) {
            this.startTimestamp = (Date) in.readObject();
        }
        if (isFieldPresent(bitMask, STOP_TIMESTAMP_BIT_MASK)) {
            this.stopTimestamp = (Date) in.readObject();
        }
        if (isFieldPresent(bitMask, LAST_ACCESS_TIME_BIT_MASK)) {
            this.lastAccessTime = (Date) in.readObject();
        }
        if (isFieldPresent(bitMask, TIMEOUT_BIT_MASK)) {
            this.timeout = in.readLong();
        }
        if (isFieldPresent(bitMask, EXPIRED_BIT_MASK)) {
            this.expired = in.readBoolean();
        }
        if (isFieldPresent(bitMask, HOST_BIT_MASK)) {
            this.host = in.readUTF();
        }
        if (isFieldPresent(bitMask, ATTRIBUTES_BIT_MASK)) {
            this.attributes = (Map) in.readObject();
        }
    }

    private short getAlteredFieldsBitMask() {
        int bitMask = this.f469id != null ? 0 | ID_BIT_MASK : 0;
        int bitMask2 = this.startTimestamp != null ? bitMask | START_TIMESTAMP_BIT_MASK : bitMask;
        int bitMask3 = this.stopTimestamp != null ? bitMask2 | STOP_TIMESTAMP_BIT_MASK : bitMask2;
        int bitMask4 = this.lastAccessTime != null ? bitMask3 | LAST_ACCESS_TIME_BIT_MASK : bitMask3;
        int bitMask5 = this.timeout != 0 ? bitMask4 | TIMEOUT_BIT_MASK : bitMask4;
        int bitMask6 = this.expired ? bitMask5 | EXPIRED_BIT_MASK : bitMask5;
        int bitMask7 = this.host != null ? bitMask6 | HOST_BIT_MASK : bitMask6;
        return (short) (!CollectionUtils.isEmpty(this.attributes) ? bitMask7 | ATTRIBUTES_BIT_MASK : bitMask7);
    }

    private static boolean isFieldPresent(short bitMask, int fieldBitMask) {
        return (bitMask & fieldBitMask) != 0;
    }
}
