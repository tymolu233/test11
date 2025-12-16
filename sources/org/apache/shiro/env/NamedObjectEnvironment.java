package org.apache.shiro.env;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/env/NamedObjectEnvironment.class */
public interface NamedObjectEnvironment extends Environment {
    <T> T getObject(String str, Class<T> cls) throws RequiredTypeException;
}
