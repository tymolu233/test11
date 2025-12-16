package org.springframework.boot;

import java.util.function.Supplier;
import org.springframework.context.ApplicationListener;
import org.springframework.util.Assert;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-2.6.13.jar:org/springframework/boot/BootstrapRegistry.class */
public interface BootstrapRegistry {

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-2.6.13.jar:org/springframework/boot/BootstrapRegistry$Scope.class */
    public enum Scope {
        SINGLETON,
        PROTOTYPE
    }

    <T> void register(Class<T> type, InstanceSupplier<T> instanceSupplier);

    <T> void registerIfAbsent(Class<T> type, InstanceSupplier<T> instanceSupplier);

    <T> boolean isRegistered(Class<T> type);

    <T> InstanceSupplier<T> getRegisteredInstanceSupplier(Class<T> type);

    void addCloseListener(ApplicationListener<BootstrapContextClosedEvent> listener);

    @FunctionalInterface
    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-2.6.13.jar:org/springframework/boot/BootstrapRegistry$InstanceSupplier.class */
    public interface InstanceSupplier<T> {
        T get(BootstrapContext context);

        default Scope getScope() {
            return Scope.SINGLETON;
        }

        default InstanceSupplier<T> withScope(Scope scope) {
            Assert.notNull(scope, "Scope must not be null");
            return new InstanceSupplier<T>() { // from class: org.springframework.boot.BootstrapRegistry.InstanceSupplier.1
                final /* synthetic */ InstanceSupplier val$parent;
                final /* synthetic */ Scope val$scope;

                C04631(InstanceSupplier this, Scope scope2) {
                    val$scope = this;
                    val$parent = scope2;
                }

                @Override // org.springframework.boot.BootstrapRegistry.InstanceSupplier
                public T get(BootstrapContext bootstrapContext) {
                    return (T) val$scope.get(bootstrapContext);
                }

                @Override // org.springframework.boot.BootstrapRegistry.InstanceSupplier
                public Scope getScope() {
                    return val$parent;
                }
            };
        }

        /* renamed from: org.springframework.boot.BootstrapRegistry$InstanceSupplier$1 */
        /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-2.6.13.jar:org/springframework/boot/BootstrapRegistry$InstanceSupplier$1.class */
        class C04631 implements InstanceSupplier<T> {
            final /* synthetic */ InstanceSupplier val$parent;
            final /* synthetic */ Scope val$scope;

            C04631(InstanceSupplier this, Scope scope2) {
                val$scope = this;
                val$parent = scope2;
            }

            @Override // org.springframework.boot.BootstrapRegistry.InstanceSupplier
            public T get(BootstrapContext bootstrapContext) {
                return (T) val$scope.get(bootstrapContext);
            }

            @Override // org.springframework.boot.BootstrapRegistry.InstanceSupplier
            public Scope getScope() {
                return val$parent;
            }
        }

        /* renamed from: of */
        static <T> InstanceSupplier<T> m29of(T instance) {
            return registry -> {
                return instance;
            };
        }

        static <T> InstanceSupplier<T> from(Supplier<T> supplier) {
            return registry -> {
                if (supplier != null) {
                    return supplier.get();
                }
                return null;
            };
        }
    }
}
