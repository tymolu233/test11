package org.springframework.asm;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-core-5.3.23.jar:org/springframework/asm/ModuleVisitor.class */
public abstract class ModuleVisitor {
    protected final int api;

    /* renamed from: mv */
    protected ModuleVisitor f651mv;

    protected ModuleVisitor(final int api) {
        this(api, null);
    }

    protected ModuleVisitor(final int api, final ModuleVisitor moduleVisitor) {
        if (api != 589824 && api != 524288 && api != 458752 && api != 393216 && api != 327680 && api != 262144 && api != 17432576) {
            throw new IllegalArgumentException("Unsupported api " + api);
        }
        this.api = api;
        this.f651mv = moduleVisitor;
    }

    public void visitMainClass(final String mainClass) {
        if (this.f651mv != null) {
            this.f651mv.visitMainClass(mainClass);
        }
    }

    public void visitPackage(final String packaze) {
        if (this.f651mv != null) {
            this.f651mv.visitPackage(packaze);
        }
    }

    public void visitRequire(final String module, final int access, final String version) {
        if (this.f651mv != null) {
            this.f651mv.visitRequire(module, access, version);
        }
    }

    public void visitExport(final String packaze, final int access, final String... modules) {
        if (this.f651mv != null) {
            this.f651mv.visitExport(packaze, access, modules);
        }
    }

    public void visitOpen(final String packaze, final int access, final String... modules) {
        if (this.f651mv != null) {
            this.f651mv.visitOpen(packaze, access, modules);
        }
    }

    public void visitUse(final String service) {
        if (this.f651mv != null) {
            this.f651mv.visitUse(service);
        }
    }

    public void visitProvide(final String service, final String... providers) {
        if (this.f651mv != null) {
            this.f651mv.visitProvide(service, providers);
        }
    }

    public void visitEnd() {
        if (this.f651mv != null) {
            this.f651mv.visitEnd();
        }
    }
}
