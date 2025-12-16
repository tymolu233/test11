package org.springframework.asm;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-core-5.3.23.jar:org/springframework/asm/FieldVisitor.class */
public abstract class FieldVisitor {
    protected final int api;

    /* renamed from: fv */
    protected FieldVisitor f648fv;

    protected FieldVisitor(final int api) {
        this(api, null);
    }

    protected FieldVisitor(final int api, final FieldVisitor fieldVisitor) {
        if (api != 589824 && api != 524288 && api != 458752 && api != 393216 && api != 327680 && api != 262144 && api != 17432576) {
            throw new IllegalArgumentException("Unsupported api " + api);
        }
        this.api = api;
        this.f648fv = fieldVisitor;
    }

    public AnnotationVisitor visitAnnotation(final String descriptor, final boolean visible) {
        if (this.f648fv != null) {
            return this.f648fv.visitAnnotation(descriptor, visible);
        }
        return null;
    }

    public AnnotationVisitor visitTypeAnnotation(final int typeRef, final TypePath typePath, final String descriptor, final boolean visible) {
        if (this.api < 327680) {
            throw new UnsupportedOperationException("This feature requires ASM5");
        }
        if (this.f648fv != null) {
            return this.f648fv.visitTypeAnnotation(typeRef, typePath, descriptor, visible);
        }
        return null;
    }

    public void visitAttribute(final Attribute attribute) {
        if (this.f648fv != null) {
            this.f648fv.visitAttribute(attribute);
        }
    }

    public void visitEnd() {
        if (this.f648fv != null) {
            this.f648fv.visitEnd();
        }
    }
}
