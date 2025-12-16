package org.springframework.cglib.core;

import ch.qos.logback.core.joran.util.beans.BeanUtil;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.springframework.asm.Label;
import org.springframework.asm.Type;
import org.springframework.beans.factory.xml.BeanDefinitionParserDelegate;
import org.springframework.cglib.core.internal.CustomizerRegistry;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-core-5.3.23.jar:org/springframework/cglib/core/EmitUtils.class */
public class EmitUtils {
    private static final Signature CSTRUCT_NULL = TypeUtils.parseConstructor("");
    private static final Signature CSTRUCT_THROWABLE = TypeUtils.parseConstructor("Throwable");
    private static final Signature GET_NAME = TypeUtils.parseSignature("String getName()");
    private static final Signature HASH_CODE = TypeUtils.parseSignature("int hashCode()");
    private static final Signature EQUALS = TypeUtils.parseSignature("boolean equals(Object)");
    private static final Signature STRING_LENGTH = TypeUtils.parseSignature("int length()");
    private static final Signature STRING_CHAR_AT = TypeUtils.parseSignature("char charAt(int)");
    private static final Signature FOR_NAME = TypeUtils.parseSignature("Class forName(String)");
    private static final Signature DOUBLE_TO_LONG_BITS = TypeUtils.parseSignature("long doubleToLongBits(double)");
    private static final Signature FLOAT_TO_INT_BITS = TypeUtils.parseSignature("int floatToIntBits(float)");
    private static final Signature TO_STRING = TypeUtils.parseSignature("String toString()");
    private static final Signature APPEND_STRING = TypeUtils.parseSignature("StringBuffer append(String)");
    private static final Signature APPEND_INT = TypeUtils.parseSignature("StringBuffer append(int)");
    private static final Signature APPEND_DOUBLE = TypeUtils.parseSignature("StringBuffer append(double)");
    private static final Signature APPEND_FLOAT = TypeUtils.parseSignature("StringBuffer append(float)");
    private static final Signature APPEND_CHAR = TypeUtils.parseSignature("StringBuffer append(char)");
    private static final Signature APPEND_LONG = TypeUtils.parseSignature("StringBuffer append(long)");
    private static final Signature APPEND_BOOLEAN = TypeUtils.parseSignature("StringBuffer append(boolean)");
    private static final Signature LENGTH = TypeUtils.parseSignature("int length()");
    private static final Signature SET_LENGTH = TypeUtils.parseSignature("void setLength(int)");
    private static final Signature GET_DECLARED_METHOD = TypeUtils.parseSignature("java.lang.reflect.Method getDeclaredMethod(String, Class[])");
    public static final ArrayDelimiters DEFAULT_DELIMITERS = new ArrayDelimiters("{", ", ", "}");

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-core-5.3.23.jar:org/springframework/cglib/core/EmitUtils$ParameterTyper.class */
    private interface ParameterTyper {
        Type[] getParameterTypes(MethodInfo methodInfo);
    }

    private EmitUtils() {
    }

    public static void factory_method(ClassEmitter ce, Signature sig) {
        CodeEmitter e = ce.begin_method(1, sig, null);
        e.new_instance_this();
        e.dup();
        e.load_args();
        e.invoke_constructor_this(TypeUtils.parseConstructor(sig.getArgumentTypes()));
        e.return_value();
        e.end_method();
    }

    public static void null_constructor(ClassEmitter ce) {
        CodeEmitter e = ce.begin_method(1, CSTRUCT_NULL, null);
        e.load_this();
        e.super_invoke_constructor();
        e.return_value();
        e.end_method();
    }

    public static void process_array(CodeEmitter e, Type type, ProcessArrayCallback callback) {
        Type componentType = TypeUtils.getComponentType(type);
        Local array = e.make_local();
        Local loopvar = e.make_local(Type.INT_TYPE);
        Label loopbody = e.make_label();
        Label checkloop = e.make_label();
        e.store_local(array);
        e.push(0);
        e.store_local(loopvar);
        e.goTo(checkloop);
        e.mark(loopbody);
        e.load_local(array);
        e.load_local(loopvar);
        e.array_load(componentType);
        callback.processElement(componentType);
        e.iinc(loopvar, 1);
        e.mark(checkloop);
        e.load_local(loopvar);
        e.load_local(array);
        e.arraylength();
        e.if_icmp(155, loopbody);
    }

    public static void process_arrays(CodeEmitter e, Type type, ProcessArrayCallback callback) {
        Type componentType = TypeUtils.getComponentType(type);
        Local array1 = e.make_local();
        Local array2 = e.make_local();
        Local loopvar = e.make_local(Type.INT_TYPE);
        Label loopbody = e.make_label();
        Label checkloop = e.make_label();
        e.store_local(array1);
        e.store_local(array2);
        e.push(0);
        e.store_local(loopvar);
        e.goTo(checkloop);
        e.mark(loopbody);
        e.load_local(array1);
        e.load_local(loopvar);
        e.array_load(componentType);
        e.load_local(array2);
        e.load_local(loopvar);
        e.array_load(componentType);
        callback.processElement(componentType);
        e.iinc(loopvar, 1);
        e.mark(checkloop);
        e.load_local(loopvar);
        e.load_local(array1);
        e.arraylength();
        e.if_icmp(155, loopbody);
    }

    public static void string_switch(CodeEmitter e, String[] strings, int switchStyle, ObjectSwitchCallback callback) {
        try {
            switch (switchStyle) {
                case 0:
                    string_switch_trie(e, strings, callback);
                    break;
                case 1:
                    string_switch_hash(e, strings, callback, false);
                    break;
                case 2:
                    string_switch_hash(e, strings, callback, true);
                    break;
                default:
                    throw new IllegalArgumentException("unknown switch style " + switchStyle);
            }
        } catch (Error ex) {
            throw ex;
        } catch (RuntimeException ex2) {
            throw ex2;
        } catch (Exception ex3) {
            throw new CodeGenerationException(ex3);
        }
    }

    private static void string_switch_trie(CodeEmitter e, String[] strings, ObjectSwitchCallback callback) throws Exception {
        Label def = e.make_label();
        Label end = e.make_label();
        Map buckets = CollectionUtils.bucket(Arrays.asList(strings), new Transformer() { // from class: org.springframework.cglib.core.EmitUtils.1
            C06111() {
            }

            @Override // org.springframework.cglib.core.Transformer
            public Object transform(Object value) {
                return new Integer(((String) value).length());
            }
        });
        e.dup();
        e.invoke_virtual(Constants.TYPE_STRING, STRING_LENGTH);
        e.process_switch(getSwitchKeys(buckets), new ProcessSwitchCallback() { // from class: org.springframework.cglib.core.EmitUtils.2
            final /* synthetic */ Map val$buckets;
            final /* synthetic */ CodeEmitter val$e;
            final /* synthetic */ ObjectSwitchCallback val$callback;
            final /* synthetic */ Label val$def;
            final /* synthetic */ Label val$end;

            C06192(Map buckets2, CodeEmitter e2, ObjectSwitchCallback callback2, Label def2, Label end2) {
                map = buckets2;
                codeEmitter = e2;
                objectSwitchCallback = callback2;
                label = def2;
                label = end2;
            }

            @Override // org.springframework.cglib.core.ProcessSwitchCallback
            public void processCase(int key, Label ignore_end) throws Exception {
                List bucket = (List) map.get(new Integer(key));
                EmitUtils.stringSwitchHelper(codeEmitter, bucket, objectSwitchCallback, label, label, 0);
            }

            @Override // org.springframework.cglib.core.ProcessSwitchCallback
            public void processDefault() {
                codeEmitter.goTo(label);
            }
        });
        e2.mark(def2);
        e2.pop();
        callback2.processDefault();
        e2.mark(end2);
    }

    /* renamed from: org.springframework.cglib.core.EmitUtils$1 */
    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-core-5.3.23.jar:org/springframework/cglib/core/EmitUtils$1.class */
    static class C06111 implements Transformer {
        C06111() {
        }

        @Override // org.springframework.cglib.core.Transformer
        public Object transform(Object value) {
            return new Integer(((String) value).length());
        }
    }

    /* renamed from: org.springframework.cglib.core.EmitUtils$2 */
    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-core-5.3.23.jar:org/springframework/cglib/core/EmitUtils$2.class */
    static class C06192 implements ProcessSwitchCallback {
        final /* synthetic */ Map val$buckets;
        final /* synthetic */ CodeEmitter val$e;
        final /* synthetic */ ObjectSwitchCallback val$callback;
        final /* synthetic */ Label val$def;
        final /* synthetic */ Label val$end;

        C06192(Map buckets2, CodeEmitter e2, ObjectSwitchCallback callback2, Label def2, Label end2) {
            map = buckets2;
            codeEmitter = e2;
            objectSwitchCallback = callback2;
            label = def2;
            label = end2;
        }

        @Override // org.springframework.cglib.core.ProcessSwitchCallback
        public void processCase(int key, Label ignore_end) throws Exception {
            List bucket = (List) map.get(new Integer(key));
            EmitUtils.stringSwitchHelper(codeEmitter, bucket, objectSwitchCallback, label, label, 0);
        }

        @Override // org.springframework.cglib.core.ProcessSwitchCallback
        public void processDefault() {
            codeEmitter.goTo(label);
        }
    }

    /* renamed from: org.springframework.cglib.core.EmitUtils$3 */
    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-core-5.3.23.jar:org/springframework/cglib/core/EmitUtils$3.class */
    static class C06203 implements Transformer {
        final /* synthetic */ int val$index;

        C06203(int i) {
            i = i;
        }

        @Override // org.springframework.cglib.core.Transformer
        public Object transform(Object value) {
            return new Integer(((String) value).charAt(i));
        }
    }

    public static void stringSwitchHelper(CodeEmitter e, List strings, ObjectSwitchCallback callback, Label def, Label end, int index) throws Exception {
        int len = ((String) strings.get(0)).length();
        Map buckets = CollectionUtils.bucket(strings, new Transformer() { // from class: org.springframework.cglib.core.EmitUtils.3
            final /* synthetic */ int val$index;

            C06203(int index2) {
                i = index2;
            }

            @Override // org.springframework.cglib.core.Transformer
            public Object transform(Object value) {
                return new Integer(((String) value).charAt(i));
            }
        });
        e.dup();
        e.push(index2);
        e.invoke_virtual(Constants.TYPE_STRING, STRING_CHAR_AT);
        e.process_switch(getSwitchKeys(buckets), new ProcessSwitchCallback() { // from class: org.springframework.cglib.core.EmitUtils.4
            final /* synthetic */ Map val$buckets;
            final /* synthetic */ int val$index;
            final /* synthetic */ int val$len;
            final /* synthetic */ CodeEmitter val$e;
            final /* synthetic */ ObjectSwitchCallback val$callback;
            final /* synthetic */ Label val$end;
            final /* synthetic */ Label val$def;

            C06214(Map buckets2, int index2, int len2, CodeEmitter e2, ObjectSwitchCallback callback2, Label end2, Label def2) {
                map = buckets2;
                i = index2;
                i = len2;
                codeEmitter = e2;
                objectSwitchCallback = callback2;
                label = end2;
                label = def2;
            }

            @Override // org.springframework.cglib.core.ProcessSwitchCallback
            public void processCase(int key, Label ignore_end) throws Exception {
                List bucket = (List) map.get(new Integer(key));
                if (i + 1 != i) {
                    EmitUtils.stringSwitchHelper(codeEmitter, bucket, objectSwitchCallback, label, label, i + 1);
                } else {
                    codeEmitter.pop();
                    objectSwitchCallback.processCase(bucket.get(0), label);
                }
            }

            @Override // org.springframework.cglib.core.ProcessSwitchCallback
            public void processDefault() {
                codeEmitter.goTo(label);
            }
        });
    }

    /* renamed from: org.springframework.cglib.core.EmitUtils$4 */
    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-core-5.3.23.jar:org/springframework/cglib/core/EmitUtils$4.class */
    static class C06214 implements ProcessSwitchCallback {
        final /* synthetic */ Map val$buckets;
        final /* synthetic */ int val$index;
        final /* synthetic */ int val$len;
        final /* synthetic */ CodeEmitter val$e;
        final /* synthetic */ ObjectSwitchCallback val$callback;
        final /* synthetic */ Label val$end;
        final /* synthetic */ Label val$def;

        C06214(Map buckets2, int index2, int len2, CodeEmitter e2, ObjectSwitchCallback callback2, Label end2, Label def2) {
            map = buckets2;
            i = index2;
            i = len2;
            codeEmitter = e2;
            objectSwitchCallback = callback2;
            label = end2;
            label = def2;
        }

        @Override // org.springframework.cglib.core.ProcessSwitchCallback
        public void processCase(int key, Label ignore_end) throws Exception {
            List bucket = (List) map.get(new Integer(key));
            if (i + 1 != i) {
                EmitUtils.stringSwitchHelper(codeEmitter, bucket, objectSwitchCallback, label, label, i + 1);
            } else {
                codeEmitter.pop();
                objectSwitchCallback.processCase(bucket.get(0), label);
            }
        }

        @Override // org.springframework.cglib.core.ProcessSwitchCallback
        public void processDefault() {
            codeEmitter.goTo(label);
        }
    }

    static int[] getSwitchKeys(Map buckets) {
        int[] keys = new int[buckets.size()];
        int index = 0;
        Iterator it = buckets.keySet().iterator();
        while (it.hasNext()) {
            int i = index;
            index++;
            keys[i] = ((Integer) it.next()).intValue();
        }
        Arrays.sort(keys);
        return keys;
    }

    /* renamed from: org.springframework.cglib.core.EmitUtils$5 */
    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-core-5.3.23.jar:org/springframework/cglib/core/EmitUtils$5.class */
    static class C06225 implements Transformer {
        C06225() {
        }

        @Override // org.springframework.cglib.core.Transformer
        public Object transform(Object value) {
            return new Integer(value.hashCode());
        }
    }

    private static void string_switch_hash(CodeEmitter e, String[] strings, ObjectSwitchCallback callback, boolean skipEquals) throws Exception {
        Map buckets = CollectionUtils.bucket(Arrays.asList(strings), new Transformer() { // from class: org.springframework.cglib.core.EmitUtils.5
            C06225() {
            }

            @Override // org.springframework.cglib.core.Transformer
            public Object transform(Object value) {
                return new Integer(value.hashCode());
            }
        });
        Label def = e.make_label();
        Label end = e.make_label();
        e.dup();
        e.invoke_virtual(Constants.TYPE_OBJECT, HASH_CODE);
        e.process_switch(getSwitchKeys(buckets), new ProcessSwitchCallback() { // from class: org.springframework.cglib.core.EmitUtils.6
            final /* synthetic */ Map val$buckets;
            final /* synthetic */ boolean val$skipEquals;
            final /* synthetic */ CodeEmitter val$e;
            final /* synthetic */ ObjectSwitchCallback val$callback;
            final /* synthetic */ Label val$end;
            final /* synthetic */ Label val$def;

            C06236(Map buckets2, boolean skipEquals2, CodeEmitter e2, ObjectSwitchCallback callback2, Label end2, Label def2) {
                map = buckets2;
                z = skipEquals2;
                codeEmitter = e2;
                objectSwitchCallback = callback2;
                label = end2;
                label = def2;
            }

            @Override // org.springframework.cglib.core.ProcessSwitchCallback
            public void processCase(int key, Label ignore_end) throws Exception {
                List bucket = (List) map.get(new Integer(key));
                Label next = null;
                if (z && bucket.size() == 1) {
                    if (z) {
                        codeEmitter.pop();
                    }
                    objectSwitchCallback.processCase((String) bucket.get(0), label);
                    return;
                }
                Iterator it = bucket.iterator();
                while (it.hasNext()) {
                    String string = (String) it.next();
                    if (next != null) {
                        codeEmitter.mark(next);
                    }
                    if (it.hasNext()) {
                        codeEmitter.dup();
                    }
                    codeEmitter.push(string);
                    codeEmitter.invoke_virtual(Constants.TYPE_OBJECT, EmitUtils.EQUALS);
                    if (it.hasNext()) {
                        CodeEmitter codeEmitter = codeEmitter;
                        CodeEmitter codeEmitter2 = codeEmitter;
                        Label labelMake_label = codeEmitter.make_label();
                        next = labelMake_label;
                        codeEmitter.if_jump(153, labelMake_label);
                        codeEmitter.pop();
                    } else {
                        CodeEmitter codeEmitter3 = codeEmitter;
                        CodeEmitter codeEmitter4 = codeEmitter;
                        codeEmitter3.if_jump(153, label);
                    }
                    objectSwitchCallback.processCase(string, label);
                }
            }

            @Override // org.springframework.cglib.core.ProcessSwitchCallback
            public void processDefault() {
                codeEmitter.pop();
            }
        });
        e2.mark(def2);
        callback2.processDefault();
        e2.mark(end2);
    }

    /* renamed from: org.springframework.cglib.core.EmitUtils$6 */
    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-core-5.3.23.jar:org/springframework/cglib/core/EmitUtils$6.class */
    static class C06236 implements ProcessSwitchCallback {
        final /* synthetic */ Map val$buckets;
        final /* synthetic */ boolean val$skipEquals;
        final /* synthetic */ CodeEmitter val$e;
        final /* synthetic */ ObjectSwitchCallback val$callback;
        final /* synthetic */ Label val$end;
        final /* synthetic */ Label val$def;

        C06236(Map buckets2, boolean skipEquals2, CodeEmitter e2, ObjectSwitchCallback callback2, Label end2, Label def2) {
            map = buckets2;
            z = skipEquals2;
            codeEmitter = e2;
            objectSwitchCallback = callback2;
            label = end2;
            label = def2;
        }

        @Override // org.springframework.cglib.core.ProcessSwitchCallback
        public void processCase(int key, Label ignore_end) throws Exception {
            List bucket = (List) map.get(new Integer(key));
            Label next = null;
            if (z && bucket.size() == 1) {
                if (z) {
                    codeEmitter.pop();
                }
                objectSwitchCallback.processCase((String) bucket.get(0), label);
                return;
            }
            Iterator it = bucket.iterator();
            while (it.hasNext()) {
                String string = (String) it.next();
                if (next != null) {
                    codeEmitter.mark(next);
                }
                if (it.hasNext()) {
                    codeEmitter.dup();
                }
                codeEmitter.push(string);
                codeEmitter.invoke_virtual(Constants.TYPE_OBJECT, EmitUtils.EQUALS);
                if (it.hasNext()) {
                    CodeEmitter codeEmitter = codeEmitter;
                    CodeEmitter codeEmitter2 = codeEmitter;
                    Label labelMake_label = codeEmitter.make_label();
                    next = labelMake_label;
                    codeEmitter.if_jump(153, labelMake_label);
                    codeEmitter.pop();
                } else {
                    CodeEmitter codeEmitter3 = codeEmitter;
                    CodeEmitter codeEmitter4 = codeEmitter;
                    codeEmitter3.if_jump(153, label);
                }
                objectSwitchCallback.processCase(string, label);
            }
        }

        @Override // org.springframework.cglib.core.ProcessSwitchCallback
        public void processDefault() {
            codeEmitter.pop();
        }
    }

    public static void load_class_this(CodeEmitter e) {
        load_class_helper(e, e.getClassEmitter().getClassType());
    }

    public static void load_class(CodeEmitter e, Type type) {
        if (TypeUtils.isPrimitive(type)) {
            if (type == Type.VOID_TYPE) {
                throw new IllegalArgumentException("cannot load void type");
            }
            e.getstatic(TypeUtils.getBoxedType(type), "TYPE", Constants.TYPE_CLASS);
            return;
        }
        load_class_helper(e, type);
    }

    private static void load_class_helper(CodeEmitter e, Type type) {
        if (e.isStaticHook()) {
            e.push(TypeUtils.emulateClassGetName(type));
            e.invoke_static(Constants.TYPE_CLASS, FOR_NAME);
            return;
        }
        ClassEmitter ce = e.getClassEmitter();
        String typeName = TypeUtils.emulateClassGetName(type);
        String fieldName = "CGLIB$load_class$" + TypeUtils.escapeType(typeName);
        if (!ce.isFieldDeclared(fieldName)) {
            ce.declare_field(26, fieldName, Constants.TYPE_CLASS, null);
            CodeEmitter hook = ce.getStaticHook();
            hook.push(typeName);
            hook.invoke_static(Constants.TYPE_CLASS, FOR_NAME);
            hook.putstatic(ce.getClassType(), fieldName, Constants.TYPE_CLASS);
        }
        e.getfield(fieldName);
    }

    public static void push_array(CodeEmitter e, Object[] array) {
        e.push(array.length);
        e.newarray(Type.getType((Class<?>) remapComponentType(array.getClass().getComponentType())));
        for (int i = 0; i < array.length; i++) {
            e.dup();
            e.push(i);
            push_object(e, array[i]);
            e.aastore();
        }
    }

    private static Class remapComponentType(Class componentType) {
        if (componentType.equals(Type.class)) {
            return Class.class;
        }
        return componentType;
    }

    public static void push_object(CodeEmitter e, Object obj) {
        if (obj == null) {
            e.aconst_null();
            return;
        }
        Class type = obj.getClass();
        if (type.isArray()) {
            push_array(e, (Object[]) obj);
            return;
        }
        if (obj instanceof String) {
            e.push((String) obj);
            return;
        }
        if (obj instanceof Type) {
            load_class(e, (Type) obj);
            return;
        }
        if (obj instanceof Class) {
            load_class(e, Type.getType((Class<?>) obj));
            return;
        }
        if (obj instanceof BigInteger) {
            e.new_instance(Constants.TYPE_BIG_INTEGER);
            e.dup();
            e.push(obj.toString());
            e.invoke_constructor(Constants.TYPE_BIG_INTEGER);
            return;
        }
        if (obj instanceof BigDecimal) {
            e.new_instance(Constants.TYPE_BIG_DECIMAL);
            e.dup();
            e.push(obj.toString());
            e.invoke_constructor(Constants.TYPE_BIG_DECIMAL);
            return;
        }
        throw new IllegalArgumentException("unknown type: " + obj.getClass());
    }

    @Deprecated
    public static void hash_code(CodeEmitter e, Type type, int multiplier, Customizer customizer) {
        hash_code(e, type, multiplier, CustomizerRegistry.singleton(customizer));
    }

    public static void hash_code(CodeEmitter e, Type type, int multiplier, CustomizerRegistry registry) {
        if (TypeUtils.isArray(type)) {
            hash_array(e, type, multiplier, registry);
            return;
        }
        e.swap(Type.INT_TYPE, type);
        e.push(multiplier);
        e.math(104, Type.INT_TYPE);
        e.swap(type, Type.INT_TYPE);
        if (TypeUtils.isPrimitive(type)) {
            hash_primitive(e, type);
        } else {
            hash_object(e, type, registry);
        }
        e.math(96, Type.INT_TYPE);
    }

    private static void hash_array(CodeEmitter e, Type type, int multiplier, CustomizerRegistry registry) {
        Label skip = e.make_label();
        Label end = e.make_label();
        e.dup();
        e.ifnull(skip);
        process_array(e, type, new ProcessArrayCallback() { // from class: org.springframework.cglib.core.EmitUtils.7
            final /* synthetic */ int val$multiplier;
            final /* synthetic */ CustomizerRegistry val$registry;

            C06247(int multiplier2, CustomizerRegistry registry2) {
                i = multiplier2;
                customizerRegistry = registry2;
            }

            @Override // org.springframework.cglib.core.ProcessArrayCallback
            public void processElement(Type type2) {
                EmitUtils.hash_code(codeEmitter, type2, i, customizerRegistry);
            }
        });
        e.goTo(end);
        e.mark(skip);
        e.pop();
        e.mark(end);
    }

    /* renamed from: org.springframework.cglib.core.EmitUtils$7 */
    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-core-5.3.23.jar:org/springframework/cglib/core/EmitUtils$7.class */
    static class C06247 implements ProcessArrayCallback {
        final /* synthetic */ int val$multiplier;
        final /* synthetic */ CustomizerRegistry val$registry;

        C06247(int multiplier2, CustomizerRegistry registry2) {
            i = multiplier2;
            customizerRegistry = registry2;
        }

        @Override // org.springframework.cglib.core.ProcessArrayCallback
        public void processElement(Type type2) {
            EmitUtils.hash_code(codeEmitter, type2, i, customizerRegistry);
        }
    }

    private static void hash_object(CodeEmitter e, Type type, CustomizerRegistry registry) {
        Label skip = e.make_label();
        Label end = e.make_label();
        e.dup();
        e.ifnull(skip);
        boolean customHashCode = false;
        Iterator it = registry.get(HashCodeCustomizer.class).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            HashCodeCustomizer customizer = (HashCodeCustomizer) it.next();
            if (customizer.customize(e, type)) {
                customHashCode = true;
                break;
            }
        }
        if (!customHashCode) {
            for (Customizer customizer2 : registry.get(Customizer.class)) {
                customizer2.customize(e, type);
            }
            e.invoke_virtual(Constants.TYPE_OBJECT, HASH_CODE);
        }
        e.goTo(end);
        e.mark(skip);
        e.pop();
        e.push(0);
        e.mark(end);
    }

    private static void hash_primitive(CodeEmitter e, Type type) {
        switch (type.getSort()) {
            case 1:
                e.push(1);
                e.math(130, Type.INT_TYPE);
                return;
            case 2:
            case 3:
            case 4:
            case 5:
            default:
                return;
            case 6:
                e.invoke_static(Constants.TYPE_FLOAT, FLOAT_TO_INT_BITS);
                return;
            case 7:
                break;
            case 8:
                e.invoke_static(Constants.TYPE_DOUBLE, DOUBLE_TO_LONG_BITS);
                break;
        }
        hash_long(e);
    }

    private static void hash_long(CodeEmitter e) {
        e.dup2();
        e.push(32);
        e.math(124, Type.LONG_TYPE);
        e.math(130, Type.LONG_TYPE);
        e.cast_numeric(Type.LONG_TYPE, Type.INT_TYPE);
    }

    @Deprecated
    public static void not_equals(CodeEmitter e, Type type, Label notEquals, Customizer customizer) {
        not_equals(e, type, notEquals, CustomizerRegistry.singleton(customizer));
    }

    /* renamed from: org.springframework.cglib.core.EmitUtils$8 */
    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-core-5.3.23.jar:org/springframework/cglib/core/EmitUtils$8.class */
    static class C06258 implements ProcessArrayCallback {
        final /* synthetic */ Label val$notEquals;
        final /* synthetic */ CustomizerRegistry val$registry;

        C06258(Label label, CustomizerRegistry customizerRegistry) {
            label = label;
            customizerRegistry = customizerRegistry;
        }

        @Override // org.springframework.cglib.core.ProcessArrayCallback
        public void processElement(Type type) {
            EmitUtils.not_equals_helper(codeEmitter, type, label, customizerRegistry, this);
        }
    }

    public static void not_equals(CodeEmitter e, Type type, Label notEquals, CustomizerRegistry registry) {
        new ProcessArrayCallback() { // from class: org.springframework.cglib.core.EmitUtils.8
            final /* synthetic */ Label val$notEquals;
            final /* synthetic */ CustomizerRegistry val$registry;

            C06258(Label notEquals2, CustomizerRegistry registry2) {
                label = notEquals2;
                customizerRegistry = registry2;
            }

            @Override // org.springframework.cglib.core.ProcessArrayCallback
            public void processElement(Type type2) {
                EmitUtils.not_equals_helper(codeEmitter, type2, label, customizerRegistry, this);
            }
        }.processElement(type);
    }

    public static void not_equals_helper(CodeEmitter e, Type type, Label notEquals, CustomizerRegistry registry, ProcessArrayCallback callback) {
        if (TypeUtils.isPrimitive(type)) {
            e.if_cmp(type, 154, notEquals);
            return;
        }
        Label end = e.make_label();
        nullcmp(e, notEquals, end);
        if (TypeUtils.isArray(type)) {
            Label checkContents = e.make_label();
            e.dup2();
            e.arraylength();
            e.swap();
            e.arraylength();
            e.if_icmp(153, checkContents);
            e.pop2();
            e.goTo(notEquals);
            e.mark(checkContents);
            process_arrays(e, type, callback);
        } else {
            List<Customizer> customizers = registry.get(Customizer.class);
            if (!customizers.isEmpty()) {
                for (Customizer customizer : customizers) {
                    customizer.customize(e, type);
                }
                e.swap();
                for (Customizer customizer2 : customizers) {
                    customizer2.customize(e, type);
                }
            }
            e.invoke_virtual(Constants.TYPE_OBJECT, EQUALS);
            e.if_jump(153, notEquals);
        }
        e.mark(end);
    }

    private static void nullcmp(CodeEmitter e, Label oneNull, Label bothNull) {
        e.dup2();
        Label nonNull = e.make_label();
        Label oneNullHelper = e.make_label();
        Label end = e.make_label();
        e.ifnonnull(nonNull);
        e.ifnonnull(oneNullHelper);
        e.pop2();
        e.goTo(bothNull);
        e.mark(nonNull);
        e.ifnull(oneNullHelper);
        e.goTo(end);
        e.mark(oneNullHelper);
        e.pop2();
        e.goTo(oneNull);
        e.mark(end);
    }

    @Deprecated
    public static void append_string(CodeEmitter e, Type type, ArrayDelimiters delims, Customizer customizer) {
        append_string(e, type, delims, CustomizerRegistry.singleton(customizer));
    }

    /* renamed from: org.springframework.cglib.core.EmitUtils$9 */
    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-core-5.3.23.jar:org/springframework/cglib/core/EmitUtils$9.class */
    static class C06269 implements ProcessArrayCallback {
        final /* synthetic */ ArrayDelimiters val$d;
        final /* synthetic */ CustomizerRegistry val$registry;

        C06269(ArrayDelimiters arrayDelimiters, CustomizerRegistry customizerRegistry) {
            arrayDelimiters = arrayDelimiters;
            customizerRegistry = customizerRegistry;
        }

        @Override // org.springframework.cglib.core.ProcessArrayCallback
        public void processElement(Type type) {
            EmitUtils.append_string_helper(codeEmitter, type, arrayDelimiters, customizerRegistry, this);
            codeEmitter.push(arrayDelimiters.inside);
            codeEmitter.invoke_virtual(Constants.TYPE_STRING_BUFFER, EmitUtils.APPEND_STRING);
        }
    }

    public static void append_string(CodeEmitter e, Type type, ArrayDelimiters delims, CustomizerRegistry registry) {
        ArrayDelimiters d = delims != null ? delims : DEFAULT_DELIMITERS;
        ProcessArrayCallback callback = new ProcessArrayCallback() { // from class: org.springframework.cglib.core.EmitUtils.9
            final /* synthetic */ ArrayDelimiters val$d;
            final /* synthetic */ CustomizerRegistry val$registry;

            C06269(ArrayDelimiters d2, CustomizerRegistry registry2) {
                arrayDelimiters = d2;
                customizerRegistry = registry2;
            }

            @Override // org.springframework.cglib.core.ProcessArrayCallback
            public void processElement(Type type2) {
                EmitUtils.append_string_helper(codeEmitter, type2, arrayDelimiters, customizerRegistry, this);
                codeEmitter.push(arrayDelimiters.inside);
                codeEmitter.invoke_virtual(Constants.TYPE_STRING_BUFFER, EmitUtils.APPEND_STRING);
            }
        };
        append_string_helper(e, type, d2, registry2, callback);
    }

    public static void append_string_helper(CodeEmitter e, Type type, ArrayDelimiters delims, CustomizerRegistry registry, ProcessArrayCallback callback) {
        Label skip = e.make_label();
        Label end = e.make_label();
        if (TypeUtils.isPrimitive(type)) {
            switch (type.getSort()) {
                case 1:
                    e.invoke_virtual(Constants.TYPE_STRING_BUFFER, APPEND_BOOLEAN);
                    break;
                case 2:
                    e.invoke_virtual(Constants.TYPE_STRING_BUFFER, APPEND_CHAR);
                    break;
                case 3:
                case 4:
                case 5:
                    e.invoke_virtual(Constants.TYPE_STRING_BUFFER, APPEND_INT);
                    break;
                case 6:
                    e.invoke_virtual(Constants.TYPE_STRING_BUFFER, APPEND_FLOAT);
                    break;
                case 7:
                    e.invoke_virtual(Constants.TYPE_STRING_BUFFER, APPEND_LONG);
                    break;
                case 8:
                    e.invoke_virtual(Constants.TYPE_STRING_BUFFER, APPEND_DOUBLE);
                    break;
            }
        } else if (TypeUtils.isArray(type)) {
            e.dup();
            e.ifnull(skip);
            e.swap();
            if (delims != null && delims.before != null && !"".equals(delims.before)) {
                e.push(delims.before);
                e.invoke_virtual(Constants.TYPE_STRING_BUFFER, APPEND_STRING);
                e.swap();
            }
            process_array(e, type, callback);
            shrinkStringBuffer(e, 2);
            if (delims != null && delims.after != null && !"".equals(delims.after)) {
                e.push(delims.after);
                e.invoke_virtual(Constants.TYPE_STRING_BUFFER, APPEND_STRING);
            }
        } else {
            e.dup();
            e.ifnull(skip);
            for (Customizer customizer : registry.get(Customizer.class)) {
                customizer.customize(e, type);
            }
            e.invoke_virtual(Constants.TYPE_OBJECT, TO_STRING);
            e.invoke_virtual(Constants.TYPE_STRING_BUFFER, APPEND_STRING);
        }
        e.goTo(end);
        e.mark(skip);
        e.pop();
        e.push(BeanDefinitionParserDelegate.NULL_ELEMENT);
        e.invoke_virtual(Constants.TYPE_STRING_BUFFER, APPEND_STRING);
        e.mark(end);
    }

    private static void shrinkStringBuffer(CodeEmitter e, int amt) {
        e.dup();
        e.dup();
        e.invoke_virtual(Constants.TYPE_STRING_BUFFER, LENGTH);
        e.push(amt);
        e.math(100, Type.INT_TYPE);
        e.invoke_virtual(Constants.TYPE_STRING_BUFFER, SET_LENGTH);
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-core-5.3.23.jar:org/springframework/cglib/core/EmitUtils$ArrayDelimiters.class */
    public static class ArrayDelimiters {
        private String before;
        private String inside;
        private String after;

        public ArrayDelimiters(String before, String inside, String after) {
            this.before = before;
            this.inside = inside;
            this.after = after;
        }
    }

    public static void load_method(CodeEmitter e, MethodInfo method) {
        load_class(e, method.getClassInfo().getType());
        e.push(method.getSignature().getName());
        push_object(e, method.getSignature().getArgumentTypes());
        e.invoke_virtual(Constants.TYPE_CLASS, GET_DECLARED_METHOD);
    }

    public static void method_switch(CodeEmitter e, List methods, ObjectSwitchCallback callback) {
        member_switch_helper(e, methods, callback, true);
    }

    public static void constructor_switch(CodeEmitter e, List constructors, ObjectSwitchCallback callback) {
        member_switch_helper(e, constructors, callback, false);
    }

    /* renamed from: org.springframework.cglib.core.EmitUtils$10 */
    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-core-5.3.23.jar:org/springframework/cglib/core/EmitUtils$10.class */
    static class C061210 implements ParameterTyper {
        final /* synthetic */ Map val$cache;

        C061210(Map map) {
            map = map;
        }

        @Override // org.springframework.cglib.core.EmitUtils.ParameterTyper
        public Type[] getParameterTypes(MethodInfo member) {
            Type[] types = (Type[]) map.get(member);
            if (types == null) {
                Map map = map;
                Type[] argumentTypes = member.getSignature().getArgumentTypes();
                types = argumentTypes;
                map.put(member, argumentTypes);
            }
            return types;
        }
    }

    private static void member_switch_helper(CodeEmitter e, List members, ObjectSwitchCallback callback, boolean useName) {
        try {
            Map cache = new HashMap();
            ParameterTyper cached = new ParameterTyper() { // from class: org.springframework.cglib.core.EmitUtils.10
                final /* synthetic */ Map val$cache;

                C061210(Map cache2) {
                    map = cache2;
                }

                @Override // org.springframework.cglib.core.EmitUtils.ParameterTyper
                public Type[] getParameterTypes(MethodInfo member) {
                    Type[] types = (Type[]) map.get(member);
                    if (types == null) {
                        Map map = map;
                        Type[] argumentTypes = member.getSignature().getArgumentTypes();
                        types = argumentTypes;
                        map.put(member, argumentTypes);
                    }
                    return types;
                }
            };
            Label def = e.make_label();
            Label end = e.make_label();
            if (useName) {
                e.swap();
                Map buckets = CollectionUtils.bucket(members, new Transformer() { // from class: org.springframework.cglib.core.EmitUtils.11
                    C061311() {
                    }

                    @Override // org.springframework.cglib.core.Transformer
                    public Object transform(Object value) {
                        return ((MethodInfo) value).getSignature().getName();
                    }
                });
                String[] names = (String[]) buckets.keySet().toArray(new String[buckets.size()]);
                string_switch(e, names, 1, new ObjectSwitchCallback() { // from class: org.springframework.cglib.core.EmitUtils.12
                    final /* synthetic */ Map val$buckets;
                    final /* synthetic */ ObjectSwitchCallback val$callback;
                    final /* synthetic */ ParameterTyper val$cached;
                    final /* synthetic */ Label val$def;
                    final /* synthetic */ Label val$end;

                    C061412(Map buckets2, ObjectSwitchCallback callback2, ParameterTyper cached2, Label def2, Label end2) {
                        map = buckets2;
                        objectSwitchCallback = callback2;
                        parameterTyper = cached2;
                        label = def2;
                        label = end2;
                    }

                    @Override // org.springframework.cglib.core.ObjectSwitchCallback
                    public void processCase(Object key, Label dontUseEnd) throws Exception {
                        EmitUtils.member_helper_size(codeEmitter, (List) map.get(key), objectSwitchCallback, parameterTyper, label, label);
                    }

                    @Override // org.springframework.cglib.core.ObjectSwitchCallback
                    public void processDefault() throws Exception {
                        codeEmitter.goTo(label);
                    }
                });
            } else {
                member_helper_size(e, members, callback2, cached2, def2, end2);
            }
            e.mark(def2);
            e.pop();
            callback2.processDefault();
            e.mark(end2);
        } catch (Error ex) {
            throw ex;
        } catch (RuntimeException ex2) {
            throw ex2;
        } catch (Exception ex3) {
            throw new CodeGenerationException(ex3);
        }
    }

    /* renamed from: org.springframework.cglib.core.EmitUtils$11 */
    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-core-5.3.23.jar:org/springframework/cglib/core/EmitUtils$11.class */
    static class C061311 implements Transformer {
        C061311() {
        }

        @Override // org.springframework.cglib.core.Transformer
        public Object transform(Object value) {
            return ((MethodInfo) value).getSignature().getName();
        }
    }

    /* renamed from: org.springframework.cglib.core.EmitUtils$12 */
    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-core-5.3.23.jar:org/springframework/cglib/core/EmitUtils$12.class */
    static class C061412 implements ObjectSwitchCallback {
        final /* synthetic */ Map val$buckets;
        final /* synthetic */ ObjectSwitchCallback val$callback;
        final /* synthetic */ ParameterTyper val$cached;
        final /* synthetic */ Label val$def;
        final /* synthetic */ Label val$end;

        C061412(Map buckets2, ObjectSwitchCallback callback2, ParameterTyper cached2, Label def2, Label end2) {
            map = buckets2;
            objectSwitchCallback = callback2;
            parameterTyper = cached2;
            label = def2;
            label = end2;
        }

        @Override // org.springframework.cglib.core.ObjectSwitchCallback
        public void processCase(Object key, Label dontUseEnd) throws Exception {
            EmitUtils.member_helper_size(codeEmitter, (List) map.get(key), objectSwitchCallback, parameterTyper, label, label);
        }

        @Override // org.springframework.cglib.core.ObjectSwitchCallback
        public void processDefault() throws Exception {
            codeEmitter.goTo(label);
        }
    }

    /* renamed from: org.springframework.cglib.core.EmitUtils$13 */
    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-core-5.3.23.jar:org/springframework/cglib/core/EmitUtils$13.class */
    static class C061513 implements Transformer {
        C061513() {
        }

        @Override // org.springframework.cglib.core.Transformer
        public Object transform(Object value) {
            return new Integer(parameterTyper.getParameterTypes((MethodInfo) value).length);
        }
    }

    public static void member_helper_size(CodeEmitter e, List members, ObjectSwitchCallback callback, ParameterTyper typer, Label def, Label end) throws Exception {
        Map buckets = CollectionUtils.bucket(members, new Transformer() { // from class: org.springframework.cglib.core.EmitUtils.13
            C061513() {
            }

            @Override // org.springframework.cglib.core.Transformer
            public Object transform(Object value) {
                return new Integer(parameterTyper.getParameterTypes((MethodInfo) value).length);
            }
        });
        e.dup();
        e.arraylength();
        e.process_switch(getSwitchKeys(buckets), new ProcessSwitchCallback() { // from class: org.springframework.cglib.core.EmitUtils.14
            final /* synthetic */ Map val$buckets;
            final /* synthetic */ CodeEmitter val$e;
            final /* synthetic */ ObjectSwitchCallback val$callback;
            final /* synthetic */ ParameterTyper val$typer;
            final /* synthetic */ Label val$def;
            final /* synthetic */ Label val$end;

            C061614(Map buckets2, CodeEmitter e2, ObjectSwitchCallback callback2, ParameterTyper typer2, Label def2, Label end2) {
                map = buckets2;
                codeEmitter = e2;
                objectSwitchCallback = callback2;
                parameterTyper = typer2;
                label = def2;
                label = end2;
            }

            @Override // org.springframework.cglib.core.ProcessSwitchCallback
            public void processCase(int key, Label dontUseEnd) throws Exception {
                List bucket = (List) map.get(new Integer(key));
                EmitUtils.member_helper_type(codeEmitter, bucket, objectSwitchCallback, parameterTyper, label, label, new BitSet());
            }

            @Override // org.springframework.cglib.core.ProcessSwitchCallback
            public void processDefault() throws Exception {
                codeEmitter.goTo(label);
            }
        });
    }

    /* renamed from: org.springframework.cglib.core.EmitUtils$14 */
    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-core-5.3.23.jar:org/springframework/cglib/core/EmitUtils$14.class */
    static class C061614 implements ProcessSwitchCallback {
        final /* synthetic */ Map val$buckets;
        final /* synthetic */ CodeEmitter val$e;
        final /* synthetic */ ObjectSwitchCallback val$callback;
        final /* synthetic */ ParameterTyper val$typer;
        final /* synthetic */ Label val$def;
        final /* synthetic */ Label val$end;

        C061614(Map buckets2, CodeEmitter e2, ObjectSwitchCallback callback2, ParameterTyper typer2, Label def2, Label end2) {
            map = buckets2;
            codeEmitter = e2;
            objectSwitchCallback = callback2;
            parameterTyper = typer2;
            label = def2;
            label = end2;
        }

        @Override // org.springframework.cglib.core.ProcessSwitchCallback
        public void processCase(int key, Label dontUseEnd) throws Exception {
            List bucket = (List) map.get(new Integer(key));
            EmitUtils.member_helper_type(codeEmitter, bucket, objectSwitchCallback, parameterTyper, label, label, new BitSet());
        }

        @Override // org.springframework.cglib.core.ProcessSwitchCallback
        public void processDefault() throws Exception {
            codeEmitter.goTo(label);
        }
    }

    public static void member_helper_type(CodeEmitter e, List members, ObjectSwitchCallback callback, ParameterTyper typer, Label def, Label end, BitSet checked) throws Exception {
        if (members.size() == 1) {
            MethodInfo member = (MethodInfo) members.get(0);
            Type[] types = typer.getParameterTypes(member);
            for (int i = 0; i < types.length; i++) {
                if (checked == null || !checked.get(i)) {
                    e.dup();
                    e.aaload(i);
                    e.invoke_virtual(Constants.TYPE_CLASS, GET_NAME);
                    e.push(TypeUtils.emulateClassGetName(types[i]));
                    e.invoke_virtual(Constants.TYPE_OBJECT, EQUALS);
                    e.if_jump(153, def);
                }
            }
            e.pop();
            callback.processCase(member, end);
            return;
        }
        Type[] example = typer.getParameterTypes((MethodInfo) members.get(0));
        Map buckets = null;
        int index = -1;
        for (int i2 = 0; i2 < example.length; i2++) {
            int j = i2;
            Map test = CollectionUtils.bucket(members, new Transformer() { // from class: org.springframework.cglib.core.EmitUtils.15
                final /* synthetic */ int val$j;

                C061715(int j2) {
                    i = j2;
                }

                @Override // org.springframework.cglib.core.Transformer
                public Object transform(Object value) {
                    return TypeUtils.emulateClassGetName(parameterTyper.getParameterTypes((MethodInfo) value)[i]);
                }
            });
            if (buckets == null || test.size() > buckets.size()) {
                buckets = test;
                index = i2;
            }
        }
        if (buckets == null || buckets.size() == 1) {
            e.goTo(def);
            return;
        }
        checked.set(index);
        e.dup();
        e.aaload(index);
        e.invoke_virtual(Constants.TYPE_CLASS, GET_NAME);
        Map fbuckets = buckets;
        String[] names = (String[]) buckets.keySet().toArray(new String[buckets.size()]);
        string_switch(e, names, 1, new ObjectSwitchCallback() { // from class: org.springframework.cglib.core.EmitUtils.16
            final /* synthetic */ Map val$fbuckets;
            final /* synthetic */ ObjectSwitchCallback val$callback;
            final /* synthetic */ ParameterTyper val$typer;
            final /* synthetic */ Label val$def;
            final /* synthetic */ Label val$end;
            final /* synthetic */ BitSet val$checked;

            C061816(Map fbuckets2, ObjectSwitchCallback callback2, ParameterTyper typer2, Label def2, Label end2, BitSet checked2) {
                map = fbuckets2;
                objectSwitchCallback = callback2;
                parameterTyper = typer2;
                label = def2;
                label = end2;
                bitSet = checked2;
            }

            @Override // org.springframework.cglib.core.ObjectSwitchCallback
            public void processCase(Object key, Label dontUseEnd) throws Exception {
                EmitUtils.member_helper_type(codeEmitter, (List) map.get(key), objectSwitchCallback, parameterTyper, label, label, bitSet);
            }

            @Override // org.springframework.cglib.core.ObjectSwitchCallback
            public void processDefault() throws Exception {
                codeEmitter.goTo(label);
            }
        });
    }

    /* renamed from: org.springframework.cglib.core.EmitUtils$15 */
    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-core-5.3.23.jar:org/springframework/cglib/core/EmitUtils$15.class */
    static class C061715 implements Transformer {
        final /* synthetic */ int val$j;

        C061715(int j2) {
            i = j2;
        }

        @Override // org.springframework.cglib.core.Transformer
        public Object transform(Object value) {
            return TypeUtils.emulateClassGetName(parameterTyper.getParameterTypes((MethodInfo) value)[i]);
        }
    }

    /* renamed from: org.springframework.cglib.core.EmitUtils$16 */
    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-core-5.3.23.jar:org/springframework/cglib/core/EmitUtils$16.class */
    static class C061816 implements ObjectSwitchCallback {
        final /* synthetic */ Map val$fbuckets;
        final /* synthetic */ ObjectSwitchCallback val$callback;
        final /* synthetic */ ParameterTyper val$typer;
        final /* synthetic */ Label val$def;
        final /* synthetic */ Label val$end;
        final /* synthetic */ BitSet val$checked;

        C061816(Map fbuckets2, ObjectSwitchCallback callback2, ParameterTyper typer2, Label def2, Label end2, BitSet checked2) {
            map = fbuckets2;
            objectSwitchCallback = callback2;
            parameterTyper = typer2;
            label = def2;
            label = end2;
            bitSet = checked2;
        }

        @Override // org.springframework.cglib.core.ObjectSwitchCallback
        public void processCase(Object key, Label dontUseEnd) throws Exception {
            EmitUtils.member_helper_type(codeEmitter, (List) map.get(key), objectSwitchCallback, parameterTyper, label, label, bitSet);
        }

        @Override // org.springframework.cglib.core.ObjectSwitchCallback
        public void processDefault() throws Exception {
            codeEmitter.goTo(label);
        }
    }

    public static void wrap_throwable(Block block, Type wrapper) {
        CodeEmitter e = block.getCodeEmitter();
        e.catch_exception(block, Constants.TYPE_THROWABLE);
        e.new_instance(wrapper);
        e.dup_x1();
        e.swap();
        e.invoke_constructor(wrapper, CSTRUCT_THROWABLE);
        e.athrow();
    }

    public static void add_properties(ClassEmitter ce, String[] names, Type[] types) {
        for (int i = 0; i < names.length; i++) {
            String fieldName = "$cglib_prop_" + names[i];
            ce.declare_field(2, fieldName, types[i], null);
            add_property(ce, names[i], types[i], fieldName);
        }
    }

    public static void add_property(ClassEmitter ce, String name, Type type, String fieldName) {
        String property = TypeUtils.upperFirst(name);
        CodeEmitter e = ce.begin_method(1, new Signature(BeanUtil.PREFIX_GETTER_GET + property, type, Constants.TYPES_EMPTY), null);
        e.load_this();
        e.getfield(fieldName);
        e.return_value();
        e.end_method();
        CodeEmitter e2 = ce.begin_method(1, new Signature("set" + property, Type.VOID_TYPE, new Type[]{type}), null);
        e2.load_this();
        e2.load_arg(0);
        e2.putfield(fieldName);
        e2.return_value();
        e2.end_method();
    }

    public static void wrap_undeclared_throwable(CodeEmitter e, Block handler, Type[] exceptions, Type wrapper) {
        Set set = exceptions == null ? Collections.EMPTY_SET : new HashSet(Arrays.asList(exceptions));
        if (set.contains(Constants.TYPE_THROWABLE)) {
            return;
        }
        boolean needThrow = exceptions != null;
        if (!set.contains(Constants.TYPE_RUNTIME_EXCEPTION)) {
            e.catch_exception(handler, Constants.TYPE_RUNTIME_EXCEPTION);
            needThrow = true;
        }
        if (!set.contains(Constants.TYPE_ERROR)) {
            e.catch_exception(handler, Constants.TYPE_ERROR);
            needThrow = true;
        }
        if (exceptions != null) {
            for (Type type : exceptions) {
                e.catch_exception(handler, type);
            }
        }
        if (needThrow) {
            e.athrow();
        }
        e.catch_exception(handler, Constants.TYPE_THROWABLE);
        e.new_instance(wrapper);
        e.dup_x1();
        e.swap();
        e.invoke_constructor(wrapper, CSTRUCT_THROWABLE);
        e.athrow();
    }

    public static CodeEmitter begin_method(ClassEmitter e, MethodInfo method) {
        return begin_method(e, method, method.getModifiers());
    }

    public static CodeEmitter begin_method(ClassEmitter e, MethodInfo method, int access) {
        return e.begin_method(access, method.getSignature(), method.getExceptionTypes());
    }
}
