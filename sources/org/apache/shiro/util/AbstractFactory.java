package org.apache.shiro.util;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/util/AbstractFactory.class */
public abstract class AbstractFactory<T> implements Factory<T> {
    private boolean singleton = true;
    private T singletonInstance;

    protected abstract T createInstance();

    public boolean isSingleton() {
        return this.singleton;
    }

    public void setSingleton(boolean singleton) {
        this.singleton = singleton;
    }

    @Override // org.apache.shiro.util.Factory
    public T getInstance() {
        T instance;
        if (isSingleton()) {
            if (this.singletonInstance == null) {
                this.singletonInstance = createInstance();
            }
            instance = this.singletonInstance;
        } else {
            instance = createInstance();
        }
        if (instance == null) {
            throw new IllegalStateException("Factory 'createInstance' implementation returned a null object.");
        }
        return instance;
    }
}
