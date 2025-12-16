package org.apache.commons.collections.buffer;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Collection;
import org.apache.commons.collections.Buffer;
import org.apache.commons.collections.BufferUnderflowException;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/buffer/BlockingBuffer.class */
public class BlockingBuffer extends SynchronizedBuffer {
    private static final long serialVersionUID = 1719328905017860541L;
    private final long timeout;

    public static Buffer decorate(Buffer buffer) {
        return new BlockingBuffer(buffer);
    }

    public static Buffer decorate(Buffer buffer, long timeoutMillis) {
        return new BlockingBuffer(buffer, timeoutMillis);
    }

    protected BlockingBuffer(Buffer buffer) {
        super(buffer);
        this.timeout = 0L;
    }

    protected BlockingBuffer(Buffer buffer, long timeoutMillis) {
        super(buffer);
        this.timeout = timeoutMillis < 0 ? 0L : timeoutMillis;
    }

    @Override // org.apache.commons.collections.collection.SynchronizedCollection, java.util.Collection
    public boolean add(Object o) {
        boolean result;
        synchronized (this.lock) {
            result = this.collection.add(o);
            this.lock.notifyAll();
        }
        return result;
    }

    @Override // org.apache.commons.collections.collection.SynchronizedCollection, java.util.Collection
    public boolean addAll(Collection c) {
        boolean result;
        synchronized (this.lock) {
            result = this.collection.addAll(c);
            this.lock.notifyAll();
        }
        return result;
    }

    @Override // org.apache.commons.collections.buffer.SynchronizedBuffer, org.apache.commons.collections.Buffer
    public Object get() {
        synchronized (this.lock) {
            while (this.collection.isEmpty()) {
                try {
                    if (this.timeout <= 0) {
                        this.lock.wait();
                    } else {
                        return get(this.timeout);
                    }
                } catch (InterruptedException e) {
                    PrintWriter out = new PrintWriter(new StringWriter());
                    e.printStackTrace(out);
                    throw new BufferUnderflowException(new StringBuffer().append("Caused by InterruptedException: ").append(out.toString()).toString());
                }
            }
            return getBuffer().get();
        }
    }

    public Object get(long timeout) {
        Object obj;
        synchronized (this.lock) {
            long expiration = System.currentTimeMillis() + timeout;
            for (long timeLeft = expiration - System.currentTimeMillis(); timeLeft > 0 && this.collection.isEmpty(); timeLeft = expiration - System.currentTimeMillis()) {
                try {
                    this.lock.wait(timeLeft);
                } catch (InterruptedException e) {
                    PrintWriter out = new PrintWriter(new StringWriter());
                    e.printStackTrace(out);
                    throw new BufferUnderflowException(new StringBuffer().append("Caused by InterruptedException: ").append(out.toString()).toString());
                }
            }
            if (this.collection.isEmpty()) {
                throw new BufferUnderflowException("Timeout expired");
            }
            obj = getBuffer().get();
        }
        return obj;
    }

    @Override // org.apache.commons.collections.buffer.SynchronizedBuffer, org.apache.commons.collections.Buffer
    public Object remove() {
        synchronized (this.lock) {
            while (this.collection.isEmpty()) {
                try {
                    if (this.timeout <= 0) {
                        this.lock.wait();
                    } else {
                        return remove(this.timeout);
                    }
                } catch (InterruptedException e) {
                    PrintWriter out = new PrintWriter(new StringWriter());
                    e.printStackTrace(out);
                    throw new BufferUnderflowException(new StringBuffer().append("Caused by InterruptedException: ").append(out.toString()).toString());
                }
            }
            return getBuffer().remove();
        }
    }

    public Object remove(long timeout) {
        Object objRemove;
        synchronized (this.lock) {
            long expiration = System.currentTimeMillis() + timeout;
            for (long timeLeft = expiration - System.currentTimeMillis(); timeLeft > 0 && this.collection.isEmpty(); timeLeft = expiration - System.currentTimeMillis()) {
                try {
                    this.lock.wait(timeLeft);
                } catch (InterruptedException e) {
                    PrintWriter out = new PrintWriter(new StringWriter());
                    e.printStackTrace(out);
                    throw new BufferUnderflowException(new StringBuffer().append("Caused by InterruptedException: ").append(out.toString()).toString());
                }
            }
            if (this.collection.isEmpty()) {
                throw new BufferUnderflowException("Timeout expired");
            }
            objRemove = getBuffer().remove();
        }
        return objRemove;
    }
}
