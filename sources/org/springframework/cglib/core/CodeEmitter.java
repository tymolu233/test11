package org.springframework.cglib.core;

import java.util.Arrays;
import org.springframework.asm.Attribute;
import org.springframework.asm.Label;
import org.springframework.asm.MethodVisitor;
import org.springframework.asm.Opcodes;
import org.springframework.asm.Type;
import org.springframework.cglib.core.ClassEmitter;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-core-5.3.23.jar:org/springframework/cglib/core/CodeEmitter.class */
public class CodeEmitter extends LocalVariablesSorter {
    private static final Signature BOOLEAN_VALUE = TypeUtils.parseSignature("boolean booleanValue()");
    private static final Signature CHAR_VALUE = TypeUtils.parseSignature("char charValue()");
    private static final Signature LONG_VALUE = TypeUtils.parseSignature("long longValue()");
    private static final Signature DOUBLE_VALUE = TypeUtils.parseSignature("double doubleValue()");
    private static final Signature FLOAT_VALUE = TypeUtils.parseSignature("float floatValue()");
    private static final Signature INT_VALUE = TypeUtils.parseSignature("int intValue()");
    private static final Signature CSTRUCT_NULL = TypeUtils.parseConstructor("");
    private static final Signature CSTRUCT_STRING = TypeUtils.parseConstructor("String");
    public static final int ADD = 96;
    public static final int MUL = 104;
    public static final int XOR = 130;
    public static final int USHR = 124;
    public static final int SUB = 100;
    public static final int DIV = 108;
    public static final int NEG = 116;
    public static final int REM = 112;
    public static final int AND = 126;

    /* renamed from: OR */
    public static final int f682OR = 128;

    /* renamed from: GT */
    public static final int f683GT = 157;

    /* renamed from: LT */
    public static final int f684LT = 155;

    /* renamed from: GE */
    public static final int f685GE = 156;

    /* renamed from: LE */
    public static final int f686LE = 158;

    /* renamed from: NE */
    public static final int f687NE = 154;

    /* renamed from: EQ */
    public static final int f688EQ = 153;

    /* renamed from: ce */
    private ClassEmitter f689ce;
    private State state;

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-core-5.3.23.jar:org/springframework/cglib/core/CodeEmitter$State.class */
    private static class State extends MethodInfo {
        ClassInfo classInfo;
        int access;
        Signature sig;
        Type[] argumentTypes;
        int localOffset;
        Type[] exceptionTypes;

        State(ClassInfo classInfo, int access, Signature sig, Type[] exceptionTypes) {
            this.classInfo = classInfo;
            this.access = access;
            this.sig = sig;
            this.exceptionTypes = exceptionTypes;
            this.localOffset = TypeUtils.isStatic(access) ? 0 : 1;
            this.argumentTypes = sig.getArgumentTypes();
        }

        @Override // org.springframework.cglib.core.MethodInfo
        public ClassInfo getClassInfo() {
            return this.classInfo;
        }

        @Override // org.springframework.cglib.core.MethodInfo
        public int getModifiers() {
            return this.access;
        }

        @Override // org.springframework.cglib.core.MethodInfo
        public Signature getSignature() {
            return this.sig;
        }

        @Override // org.springframework.cglib.core.MethodInfo
        public Type[] getExceptionTypes() {
            return this.exceptionTypes;
        }

        public Attribute getAttribute() {
            return null;
        }
    }

    CodeEmitter(ClassEmitter ce, MethodVisitor mv, int access, Signature sig, Type[] exceptionTypes) {
        super(access, sig.getDescriptor(), mv);
        this.f689ce = ce;
        this.state = new State(ce.getClassInfo(), access, sig, exceptionTypes);
    }

    public CodeEmitter(CodeEmitter wrap) {
        super(wrap);
        this.f689ce = wrap.f689ce;
        this.state = wrap.state;
    }

    public boolean isStaticHook() {
        return false;
    }

    public Signature getSignature() {
        return this.state.sig;
    }

    public Type getReturnType() {
        return this.state.sig.getReturnType();
    }

    public MethodInfo getMethodInfo() {
        return this.state;
    }

    public ClassEmitter getClassEmitter() {
        return this.f689ce;
    }

    public void end_method() {
        visitMaxs(0, 0);
    }

    public Block begin_block() {
        return new Block(this);
    }

    public void catch_exception(Block block, Type exception) {
        if (block.getEnd() == null) {
            throw new IllegalStateException("end of block is unset");
        }
        this.f649mv.visitTryCatchBlock(block.getStart(), block.getEnd(), mark(), exception.getInternalName());
    }

    public void goTo(Label label) {
        this.f649mv.visitJumpInsn(167, label);
    }

    public void ifnull(Label label) {
        this.f649mv.visitJumpInsn(Opcodes.IFNULL, label);
    }

    public void ifnonnull(Label label) {
        this.f649mv.visitJumpInsn(Opcodes.IFNONNULL, label);
    }

    public void if_jump(int mode, Label label) {
        this.f649mv.visitJumpInsn(mode, label);
    }

    public void if_icmp(int mode, Label label) {
        if_cmp(Type.INT_TYPE, mode, label);
    }

    public void if_cmp(Type type, int mode, Label label) {
        int intOp = -1;
        int jumpmode = mode;
        switch (mode) {
            case 156:
                jumpmode = 155;
                break;
            case 158:
                jumpmode = 157;
                break;
        }
        switch (type.getSort()) {
            case 6:
                this.f649mv.visitInsn(150);
                break;
            case 7:
                this.f649mv.visitInsn(148);
                break;
            case 8:
                this.f649mv.visitInsn(152);
                break;
            case 9:
            case 10:
                switch (mode) {
                    case 153:
                        this.f649mv.visitJumpInsn(165, label);
                        return;
                    case 154:
                        this.f649mv.visitJumpInsn(166, label);
                        return;
                    default:
                        throw new IllegalArgumentException("Bad comparison for type " + type);
                }
            default:
                switch (mode) {
                    case 153:
                        intOp = 159;
                        break;
                    case 154:
                        intOp = 160;
                        break;
                    case 156:
                        swap();
                    case 155:
                        intOp = 161;
                        break;
                    case 158:
                        swap();
                    case 157:
                        intOp = 163;
                        break;
                }
                this.f649mv.visitJumpInsn(intOp, label);
                return;
        }
        if_jump(jumpmode, label);
    }

    public void pop() {
        this.f649mv.visitInsn(87);
    }

    public void pop2() {
        this.f649mv.visitInsn(88);
    }

    public void dup() {
        this.f649mv.visitInsn(89);
    }

    public void dup2() {
        this.f649mv.visitInsn(92);
    }

    public void dup_x1() {
        this.f649mv.visitInsn(90);
    }

    public void dup_x2() {
        this.f649mv.visitInsn(91);
    }

    public void dup2_x1() {
        this.f649mv.visitInsn(93);
    }

    public void dup2_x2() {
        this.f649mv.visitInsn(94);
    }

    public void swap() {
        this.f649mv.visitInsn(95);
    }

    public void aconst_null() {
        this.f649mv.visitInsn(1);
    }

    public void swap(Type prev, Type type) {
        if (type.getSize() == 1) {
            if (prev.getSize() == 1) {
                swap();
                return;
            } else {
                dup_x2();
                pop();
                return;
            }
        }
        if (prev.getSize() == 1) {
            dup2_x1();
            pop2();
        } else {
            dup2_x2();
            pop2();
        }
    }

    public void monitorenter() {
        this.f649mv.visitInsn(Opcodes.MONITORENTER);
    }

    public void monitorexit() {
        this.f649mv.visitInsn(Opcodes.MONITOREXIT);
    }

    public void math(int op, Type type) {
        this.f649mv.visitInsn(type.getOpcode(op));
    }

    public void array_load(Type type) {
        this.f649mv.visitInsn(type.getOpcode(46));
    }

    public void array_store(Type type) {
        this.f649mv.visitInsn(type.getOpcode(79));
    }

    public void cast_numeric(Type from, Type to) {
        if (from != to) {
            if (from == Type.DOUBLE_TYPE) {
                if (to == Type.FLOAT_TYPE) {
                    this.f649mv.visitInsn(144);
                    return;
                } else if (to == Type.LONG_TYPE) {
                    this.f649mv.visitInsn(143);
                    return;
                } else {
                    this.f649mv.visitInsn(142);
                    cast_numeric(Type.INT_TYPE, to);
                    return;
                }
            }
            if (from == Type.FLOAT_TYPE) {
                if (to == Type.DOUBLE_TYPE) {
                    this.f649mv.visitInsn(141);
                    return;
                } else if (to == Type.LONG_TYPE) {
                    this.f649mv.visitInsn(140);
                    return;
                } else {
                    this.f649mv.visitInsn(139);
                    cast_numeric(Type.INT_TYPE, to);
                    return;
                }
            }
            if (from == Type.LONG_TYPE) {
                if (to == Type.DOUBLE_TYPE) {
                    this.f649mv.visitInsn(138);
                    return;
                } else if (to == Type.FLOAT_TYPE) {
                    this.f649mv.visitInsn(137);
                    return;
                } else {
                    this.f649mv.visitInsn(136);
                    cast_numeric(Type.INT_TYPE, to);
                    return;
                }
            }
            if (to == Type.BYTE_TYPE) {
                this.f649mv.visitInsn(145);
                return;
            }
            if (to == Type.CHAR_TYPE) {
                this.f649mv.visitInsn(146);
                return;
            }
            if (to == Type.DOUBLE_TYPE) {
                this.f649mv.visitInsn(135);
                return;
            }
            if (to == Type.FLOAT_TYPE) {
                this.f649mv.visitInsn(134);
            } else if (to == Type.LONG_TYPE) {
                this.f649mv.visitInsn(133);
            } else if (to == Type.SHORT_TYPE) {
                this.f649mv.visitInsn(147);
            }
        }
    }

    public void push(int i) {
        if (i < -1) {
            this.f649mv.visitLdcInsn(new Integer(i));
            return;
        }
        if (i <= 5) {
            this.f649mv.visitInsn(TypeUtils.ICONST(i));
            return;
        }
        if (i <= 127) {
            this.f649mv.visitIntInsn(16, i);
        } else if (i <= 32767) {
            this.f649mv.visitIntInsn(17, i);
        } else {
            this.f649mv.visitLdcInsn(new Integer(i));
        }
    }

    public void push(long value) {
        if (value == 0 || value == 1) {
            this.f649mv.visitInsn(TypeUtils.LCONST(value));
        } else {
            this.f649mv.visitLdcInsn(new Long(value));
        }
    }

    public void push(float value) {
        if (value == 0.0f || value == 1.0f || value == 2.0f) {
            this.f649mv.visitInsn(TypeUtils.FCONST(value));
        } else {
            this.f649mv.visitLdcInsn(new Float(value));
        }
    }

    public void push(double value) {
        if (value == 0.0d || value == 1.0d) {
            this.f649mv.visitInsn(TypeUtils.DCONST(value));
        } else {
            this.f649mv.visitLdcInsn(new Double(value));
        }
    }

    public void push(String value) {
        this.f649mv.visitLdcInsn(value);
    }

    public void newarray() {
        newarray(Constants.TYPE_OBJECT);
    }

    public void newarray(Type type) {
        if (TypeUtils.isPrimitive(type)) {
            this.f649mv.visitIntInsn(Opcodes.NEWARRAY, TypeUtils.NEWARRAY(type));
        } else {
            emit_type(189, type);
        }
    }

    public void arraylength() {
        this.f649mv.visitInsn(Opcodes.ARRAYLENGTH);
    }

    public void load_this() {
        if (TypeUtils.isStatic(this.state.access)) {
            throw new IllegalStateException("no 'this' pointer within static method");
        }
        this.f649mv.visitVarInsn(25, 0);
    }

    public void load_args() {
        load_args(0, this.state.argumentTypes.length);
    }

    public void load_arg(int index) {
        load_local(this.state.argumentTypes[index], this.state.localOffset + skipArgs(index));
    }

    public void load_args(int fromArg, int count) {
        int pos = this.state.localOffset + skipArgs(fromArg);
        for (int i = 0; i < count; i++) {
            Type t = this.state.argumentTypes[fromArg + i];
            load_local(t, pos);
            pos += t.getSize();
        }
    }

    private int skipArgs(int numArgs) {
        int amount = 0;
        for (int i = 0; i < numArgs; i++) {
            amount += this.state.argumentTypes[i].getSize();
        }
        return amount;
    }

    private void load_local(Type t, int pos) {
        this.f649mv.visitVarInsn(t.getOpcode(21), pos);
    }

    private void store_local(Type t, int pos) {
        this.f649mv.visitVarInsn(t.getOpcode(54), pos);
    }

    public void iinc(Local local, int amount) {
        this.f649mv.visitIincInsn(local.getIndex(), amount);
    }

    public void store_local(Local local) {
        store_local(local.getType(), local.getIndex());
    }

    public void load_local(Local local) {
        load_local(local.getType(), local.getIndex());
    }

    public void return_value() {
        this.f649mv.visitInsn(this.state.sig.getReturnType().getOpcode(172));
    }

    public void getfield(String name) {
        ClassEmitter.FieldInfo info = this.f689ce.getFieldInfo(name);
        int opcode = TypeUtils.isStatic(info.access) ? 178 : 180;
        emit_field(opcode, this.f689ce.getClassType(), name, info.type);
    }

    public void putfield(String name) {
        ClassEmitter.FieldInfo info = this.f689ce.getFieldInfo(name);
        int opcode = TypeUtils.isStatic(info.access) ? 179 : 181;
        emit_field(opcode, this.f689ce.getClassType(), name, info.type);
    }

    public void super_getfield(String name, Type type) {
        emit_field(180, this.f689ce.getSuperType(), name, type);
    }

    public void super_putfield(String name, Type type) {
        emit_field(181, this.f689ce.getSuperType(), name, type);
    }

    public void super_getstatic(String name, Type type) {
        emit_field(178, this.f689ce.getSuperType(), name, type);
    }

    public void super_putstatic(String name, Type type) {
        emit_field(179, this.f689ce.getSuperType(), name, type);
    }

    public void getfield(Type owner, String name, Type type) {
        emit_field(180, owner, name, type);
    }

    public void putfield(Type owner, String name, Type type) {
        emit_field(181, owner, name, type);
    }

    public void getstatic(Type owner, String name, Type type) {
        emit_field(178, owner, name, type);
    }

    public void putstatic(Type owner, String name, Type type) {
        emit_field(179, owner, name, type);
    }

    void emit_field(int opcode, Type ctype, String name, Type ftype) {
        this.f649mv.visitFieldInsn(opcode, ctype.getInternalName(), name, ftype.getDescriptor());
    }

    public void super_invoke() {
        super_invoke(this.state.sig);
    }

    public void super_invoke(Signature sig) {
        emit_invoke(183, this.f689ce.getSuperType(), sig, false);
    }

    public void invoke_constructor(Type type) {
        invoke_constructor(type, CSTRUCT_NULL);
    }

    public void super_invoke_constructor() {
        invoke_constructor(this.f689ce.getSuperType());
    }

    public void invoke_constructor_this() {
        invoke_constructor(this.f689ce.getClassType());
    }

    private void emit_invoke(int opcode, Type type, Signature sig, boolean isInterface) {
        if (!sig.getName().equals(Constants.CONSTRUCTOR_NAME) || opcode == 182 || opcode == 184) {
        }
        this.f649mv.visitMethodInsn(opcode, type.getInternalName(), sig.getName(), sig.getDescriptor(), isInterface);
    }

    public void invoke_interface(Type owner, Signature sig) {
        emit_invoke(185, owner, sig, true);
    }

    public void invoke_virtual(Type owner, Signature sig) {
        emit_invoke(182, owner, sig, false);
    }

    @Deprecated
    public void invoke_static(Type owner, Signature sig) {
        invoke_static(owner, sig, false);
    }

    public void invoke_static(Type owner, Signature sig, boolean isInterface) {
        emit_invoke(184, owner, sig, isInterface);
    }

    public void invoke_virtual_this(Signature sig) {
        invoke_virtual(this.f689ce.getClassType(), sig);
    }

    public void invoke_static_this(Signature sig) {
        invoke_static(this.f689ce.getClassType(), sig);
    }

    public void invoke_constructor(Type type, Signature sig) {
        emit_invoke(183, type, sig, false);
    }

    public void invoke_constructor_this(Signature sig) {
        invoke_constructor(this.f689ce.getClassType(), sig);
    }

    public void super_invoke_constructor(Signature sig) {
        invoke_constructor(this.f689ce.getSuperType(), sig);
    }

    public void new_instance_this() {
        new_instance(this.f689ce.getClassType());
    }

    public void new_instance(Type type) {
        emit_type(187, type);
    }

    private void emit_type(int opcode, Type type) {
        String desc;
        if (TypeUtils.isArray(type)) {
            desc = type.getDescriptor();
        } else {
            desc = type.getInternalName();
        }
        this.f649mv.visitTypeInsn(opcode, desc);
    }

    public void aaload(int index) {
        push(index);
        aaload();
    }

    public void aaload() {
        this.f649mv.visitInsn(50);
    }

    public void aastore() {
        this.f649mv.visitInsn(83);
    }

    public void athrow() {
        this.f649mv.visitInsn(Opcodes.ATHROW);
    }

    public Label make_label() {
        return new Label();
    }

    public Local make_local() {
        return make_local(Constants.TYPE_OBJECT);
    }

    public Local make_local(Type type) {
        return new Local(newLocal(type.getSize()), type);
    }

    public void checkcast_this() {
        checkcast(this.f689ce.getClassType());
    }

    public void checkcast(Type type) {
        if (!type.equals(Constants.TYPE_OBJECT)) {
            emit_type(Opcodes.CHECKCAST, type);
        }
    }

    public void instance_of(Type type) {
        emit_type(Opcodes.INSTANCEOF, type);
    }

    public void instance_of_this() {
        instance_of(this.f689ce.getClassType());
    }

    public void process_switch(int[] keys, ProcessSwitchCallback callback) {
        float density;
        if (keys.length == 0) {
            density = 0.0f;
        } else {
            density = keys.length / ((keys[keys.length - 1] - keys[0]) + 1);
        }
        process_switch(keys, callback, density >= 0.5f);
    }

    public void process_switch(int[] keys, ProcessSwitchCallback callback, boolean useTable) {
        if (!isSorted(keys)) {
            throw new IllegalArgumentException("keys to switch must be sorted ascending");
        }
        Label def = make_label();
        Label end = make_label();
        try {
            if (keys.length > 0) {
                int len = keys.length;
                int min = keys[0];
                int max = keys[len - 1];
                int range = (max - min) + 1;
                if (useTable) {
                    Label[] labels = new Label[range];
                    Arrays.fill(labels, def);
                    for (int i : keys) {
                        labels[i - min] = make_label();
                    }
                    this.f649mv.visitTableSwitchInsn(min, max, def, labels);
                    for (int i2 = 0; i2 < range; i2++) {
                        Label label = labels[i2];
                        if (label != def) {
                            mark(label);
                            callback.processCase(i2 + min, end);
                        }
                    }
                } else {
                    Label[] labels2 = new Label[len];
                    for (int i3 = 0; i3 < len; i3++) {
                        labels2[i3] = make_label();
                    }
                    this.f649mv.visitLookupSwitchInsn(def, keys, labels2);
                    for (int i4 = 0; i4 < len; i4++) {
                        mark(labels2[i4]);
                        callback.processCase(keys[i4], end);
                    }
                }
            }
            mark(def);
            callback.processDefault();
            mark(end);
        } catch (Error e) {
            throw e;
        } catch (RuntimeException e2) {
            throw e2;
        } catch (Exception e3) {
            throw new CodeGenerationException(e3);
        }
    }

    private static boolean isSorted(int[] keys) {
        for (int i = 1; i < keys.length; i++) {
            if (keys[i] < keys[i - 1]) {
                return false;
            }
        }
        return true;
    }

    public void mark(Label label) {
        this.f649mv.visitLabel(label);
    }

    Label mark() {
        Label label = make_label();
        this.f649mv.visitLabel(label);
        return label;
    }

    public void push(boolean value) {
        push(value ? 1 : 0);
    }

    public void not() {
        push(1);
        math(130, Type.INT_TYPE);
    }

    public void throw_exception(Type type, String msg) {
        new_instance(type);
        dup();
        push(msg);
        invoke_constructor(type, CSTRUCT_STRING);
        athrow();
    }

    public void box(Type type) {
        if (TypeUtils.isPrimitive(type)) {
            if (type == Type.VOID_TYPE) {
                aconst_null();
                return;
            }
            Type boxed = TypeUtils.getBoxedType(type);
            new_instance(boxed);
            if (type.getSize() == 2) {
                dup_x2();
                dup_x2();
                pop();
            } else {
                dup_x1();
                swap();
            }
            invoke_constructor(boxed, new Signature(Constants.CONSTRUCTOR_NAME, Type.VOID_TYPE, new Type[]{type}));
        }
    }

    public void unbox(Type type) {
        Type t = Constants.TYPE_NUMBER;
        Signature sig = null;
        switch (type.getSort()) {
            case 0:
                return;
            case 1:
                t = Constants.TYPE_BOOLEAN;
                sig = BOOLEAN_VALUE;
                break;
            case 2:
                t = Constants.TYPE_CHARACTER;
                sig = CHAR_VALUE;
                break;
            case 3:
            case 4:
            case 5:
                sig = INT_VALUE;
                break;
            case 6:
                sig = FLOAT_VALUE;
                break;
            case 7:
                sig = LONG_VALUE;
                break;
            case 8:
                sig = DOUBLE_VALUE;
                break;
        }
        if (sig == null) {
            checkcast(type);
        } else {
            checkcast(t);
            invoke_virtual(t, sig);
        }
    }

    public void create_arg_array() {
        push(this.state.argumentTypes.length);
        newarray();
        for (int i = 0; i < this.state.argumentTypes.length; i++) {
            dup();
            push(i);
            load_arg(i);
            box(this.state.argumentTypes[i]);
            aastore();
        }
    }

    public void zero_or_null(Type type) {
        if (TypeUtils.isPrimitive(type)) {
            switch (type.getSort()) {
                case 0:
                    aconst_null();
                    break;
                case 6:
                    push(0.0f);
                    return;
                case 7:
                    push(0L);
                    return;
                case 8:
                    push(0.0d);
                    return;
            }
            push(0);
            return;
        }
        aconst_null();
    }

    public void unbox_or_zero(Type type) {
        if (TypeUtils.isPrimitive(type)) {
            if (type != Type.VOID_TYPE) {
                Label nonNull = make_label();
                Label end = make_label();
                dup();
                ifnonnull(nonNull);
                pop();
                zero_or_null(type);
                goTo(end);
                mark(nonNull);
                unbox(type);
                mark(end);
                return;
            }
            return;
        }
        checkcast(type);
    }

    @Override // org.springframework.cglib.core.LocalVariablesSorter, org.springframework.asm.MethodVisitor
    public void visitMaxs(int maxStack, int maxLocals) {
        if (!TypeUtils.isAbstract(this.state.access)) {
            this.f649mv.visitMaxs(0, 0);
        }
    }

    public void invoke(MethodInfo method, Type virtualType) {
        ClassInfo classInfo = method.getClassInfo();
        Type type = classInfo.getType();
        Signature sig = method.getSignature();
        if (sig.getName().equals(Constants.CONSTRUCTOR_NAME)) {
            invoke_constructor(type, sig);
            return;
        }
        if (TypeUtils.isStatic(method.getModifiers())) {
            invoke_static(type, sig, TypeUtils.isInterface(classInfo.getModifiers()));
        } else if (TypeUtils.isInterface(classInfo.getModifiers())) {
            invoke_interface(type, sig);
        } else {
            invoke_virtual(virtualType, sig);
        }
    }

    public void invoke(MethodInfo method) {
        invoke(method, method.getClassInfo().getType());
    }
}
