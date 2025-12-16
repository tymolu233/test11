package org.springframework.asm;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-core-5.3.23.jar:org/springframework/asm/AnnotationVisitor.class */
public abstract class AnnotationVisitor {
    protected final int api;

    /* renamed from: av */
    protected AnnotationVisitor f645av;

    protected AnnotationVisitor(final int api) {
        this(api, null);
    }

    protected AnnotationVisitor(final int api, final AnnotationVisitor annotationVisitor) {
        if (api != 589824 && api != 524288 && api != 458752 && api != 393216 && api != 327680 && api != 262144 && api != 17432576) {
            throw new IllegalArgumentException("Unsupported api " + api);
        }
        this.api = api;
        this.f645av = annotationVisitor;
    }

    public void visit(final String name, final Object value) {
        if (this.f645av != null) {
            this.f645av.visit(name, value);
        }
    }

    public void visitEnum(final String name, final String descriptor, final String value) {
        if (this.f645av != null) {
            this.f645av.visitEnum(name, descriptor, value);
        }
    }

    public AnnotationVisitor visitAnnotation(final String name, final String descriptor) {
        if (this.f645av != null) {
            return this.f645av.visitAnnotation(name, descriptor);
        }
        return null;
    }

    public AnnotationVisitor visitArray(final String name) {
        if (this.f645av != null) {
            return this.f645av.visitArray(name);
        }
        return null;
    }

    public void visitEnd() {
        if (this.f645av != null) {
            this.f645av.visitEnd();
        }
    }
}
