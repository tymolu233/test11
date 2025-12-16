package org.springframework.asm;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-core-5.3.23.jar:org/springframework/asm/MethodVisitor.class */
public abstract class MethodVisitor {
    private static final String REQUIRES_ASM5 = "This feature requires ASM5";
    protected final int api;

    /* renamed from: mv */
    protected MethodVisitor f649mv;

    protected MethodVisitor(final int api) {
        this(api, null);
    }

    protected MethodVisitor(final int api, final MethodVisitor methodVisitor) {
        if (api != 589824 && api != 524288 && api != 458752 && api != 393216 && api != 327680 && api != 262144 && api != 17432576) {
            throw new IllegalArgumentException("Unsupported api " + api);
        }
        this.api = api;
        this.f649mv = methodVisitor;
    }

    public void visitParameter(final String name, final int access) {
        if (this.api < 327680) {
            throw new UnsupportedOperationException(REQUIRES_ASM5);
        }
        if (this.f649mv != null) {
            this.f649mv.visitParameter(name, access);
        }
    }

    public AnnotationVisitor visitAnnotationDefault() {
        if (this.f649mv != null) {
            return this.f649mv.visitAnnotationDefault();
        }
        return null;
    }

    public AnnotationVisitor visitAnnotation(final String descriptor, final boolean visible) {
        if (this.f649mv != null) {
            return this.f649mv.visitAnnotation(descriptor, visible);
        }
        return null;
    }

    public AnnotationVisitor visitTypeAnnotation(final int typeRef, final TypePath typePath, final String descriptor, final boolean visible) {
        if (this.api < 327680) {
            throw new UnsupportedOperationException(REQUIRES_ASM5);
        }
        if (this.f649mv != null) {
            return this.f649mv.visitTypeAnnotation(typeRef, typePath, descriptor, visible);
        }
        return null;
    }

    public void visitAnnotableParameterCount(final int parameterCount, final boolean visible) {
        if (this.f649mv != null) {
            this.f649mv.visitAnnotableParameterCount(parameterCount, visible);
        }
    }

    public AnnotationVisitor visitParameterAnnotation(final int parameter, final String descriptor, final boolean visible) {
        if (this.f649mv != null) {
            return this.f649mv.visitParameterAnnotation(parameter, descriptor, visible);
        }
        return null;
    }

    public void visitAttribute(final Attribute attribute) {
        if (this.f649mv != null) {
            this.f649mv.visitAttribute(attribute);
        }
    }

    public void visitCode() {
        if (this.f649mv != null) {
            this.f649mv.visitCode();
        }
    }

    public void visitFrame(final int type, final int numLocal, final Object[] local, final int numStack, final Object[] stack) {
        if (this.f649mv != null) {
            this.f649mv.visitFrame(type, numLocal, local, numStack, stack);
        }
    }

    public void visitInsn(final int opcode) {
        if (this.f649mv != null) {
            this.f649mv.visitInsn(opcode);
        }
    }

    public void visitIntInsn(final int opcode, final int operand) {
        if (this.f649mv != null) {
            this.f649mv.visitIntInsn(opcode, operand);
        }
    }

    public void visitVarInsn(final int opcode, final int varIndex) {
        if (this.f649mv != null) {
            this.f649mv.visitVarInsn(opcode, varIndex);
        }
    }

    public void visitTypeInsn(final int opcode, final String type) {
        if (this.f649mv != null) {
            this.f649mv.visitTypeInsn(opcode, type);
        }
    }

    public void visitFieldInsn(final int opcode, final String owner, final String name, final String descriptor) {
        if (this.f649mv != null) {
            this.f649mv.visitFieldInsn(opcode, owner, name, descriptor);
        }
    }

    @Deprecated
    public void visitMethodInsn(final int opcode, final String owner, final String name, final String descriptor) {
        int opcodeAndSource = opcode | (this.api < 327680 ? 256 : 0);
        visitMethodInsn(opcodeAndSource, owner, name, descriptor, opcode == 185);
    }

    public void visitMethodInsn(final int opcode, final String owner, final String name, final String descriptor, final boolean isInterface) {
        if (this.api < 327680 && (opcode & 256) == 0) {
            if (isInterface != (opcode == 185)) {
                throw new UnsupportedOperationException("INVOKESPECIAL/STATIC on interfaces requires ASM5");
            }
            visitMethodInsn(opcode, owner, name, descriptor);
        } else if (this.f649mv != null) {
            this.f649mv.visitMethodInsn(opcode & (-257), owner, name, descriptor, isInterface);
        }
    }

    public void visitInvokeDynamicInsn(final String name, final String descriptor, final Handle bootstrapMethodHandle, final Object... bootstrapMethodArguments) {
        if (this.api < 327680) {
            throw new UnsupportedOperationException(REQUIRES_ASM5);
        }
        if (this.f649mv != null) {
            this.f649mv.visitInvokeDynamicInsn(name, descriptor, bootstrapMethodHandle, bootstrapMethodArguments);
        }
    }

    public void visitJumpInsn(final int opcode, final Label label) {
        if (this.f649mv != null) {
            this.f649mv.visitJumpInsn(opcode, label);
        }
    }

    public void visitLabel(final Label label) {
        if (this.f649mv != null) {
            this.f649mv.visitLabel(label);
        }
    }

    public void visitLdcInsn(final Object value) {
        if (this.api < 327680 && ((value instanceof Handle) || ((value instanceof Type) && ((Type) value).getSort() == 11))) {
            throw new UnsupportedOperationException(REQUIRES_ASM5);
        }
        if (this.api < 458752 && (value instanceof ConstantDynamic)) {
            throw new UnsupportedOperationException("This feature requires ASM7");
        }
        if (this.f649mv != null) {
            this.f649mv.visitLdcInsn(value);
        }
    }

    public void visitIincInsn(final int var, final int increment) {
        if (this.f649mv != null) {
            this.f649mv.visitIincInsn(var, increment);
        }
    }

    public void visitTableSwitchInsn(final int min, final int max, final Label dflt, final Label... labels) {
        if (this.f649mv != null) {
            this.f649mv.visitTableSwitchInsn(min, max, dflt, labels);
        }
    }

    public void visitLookupSwitchInsn(final Label dflt, final int[] keys, final Label[] labels) {
        if (this.f649mv != null) {
            this.f649mv.visitLookupSwitchInsn(dflt, keys, labels);
        }
    }

    public void visitMultiANewArrayInsn(final String descriptor, final int numDimensions) {
        if (this.f649mv != null) {
            this.f649mv.visitMultiANewArrayInsn(descriptor, numDimensions);
        }
    }

    public AnnotationVisitor visitInsnAnnotation(final int typeRef, final TypePath typePath, final String descriptor, final boolean visible) {
        if (this.api < 327680) {
            throw new UnsupportedOperationException(REQUIRES_ASM5);
        }
        if (this.f649mv != null) {
            return this.f649mv.visitInsnAnnotation(typeRef, typePath, descriptor, visible);
        }
        return null;
    }

    public void visitTryCatchBlock(final Label start, final Label end, final Label handler, final String type) {
        if (this.f649mv != null) {
            this.f649mv.visitTryCatchBlock(start, end, handler, type);
        }
    }

    public AnnotationVisitor visitTryCatchAnnotation(final int typeRef, final TypePath typePath, final String descriptor, final boolean visible) {
        if (this.api < 327680) {
            throw new UnsupportedOperationException(REQUIRES_ASM5);
        }
        if (this.f649mv != null) {
            return this.f649mv.visitTryCatchAnnotation(typeRef, typePath, descriptor, visible);
        }
        return null;
    }

    public void visitLocalVariable(final String name, final String descriptor, final String signature, final Label start, final Label end, final int index) {
        if (this.f649mv != null) {
            this.f649mv.visitLocalVariable(name, descriptor, signature, start, end, index);
        }
    }

    public AnnotationVisitor visitLocalVariableAnnotation(final int typeRef, final TypePath typePath, final Label[] start, final Label[] end, final int[] index, final String descriptor, final boolean visible) {
        if (this.api < 327680) {
            throw new UnsupportedOperationException(REQUIRES_ASM5);
        }
        if (this.f649mv != null) {
            return this.f649mv.visitLocalVariableAnnotation(typeRef, typePath, start, end, index, descriptor, visible);
        }
        return null;
    }

    public void visitLineNumber(final int line, final Label start) {
        if (this.f649mv != null) {
            this.f649mv.visitLineNumber(line, start);
        }
    }

    public void visitMaxs(final int maxStack, final int maxLocals) {
        if (this.f649mv != null) {
            this.f649mv.visitMaxs(maxStack, maxLocals);
        }
    }

    public void visitEnd() {
        if (this.f649mv != null) {
            this.f649mv.visitEnd();
        }
    }
}
