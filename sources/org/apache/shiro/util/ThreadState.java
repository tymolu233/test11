package org.apache.shiro.util;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/util/ThreadState.class */
public interface ThreadState {
    void bind();

    void restore();

    void clear();
}
