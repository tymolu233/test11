package org.springframework.cglib.transform;

import org.springframework.asm.ClassReader;
import org.springframework.cglib.core.ClassGenerator;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-core-5.3.23.jar:org/springframework/cglib/transform/TransformingClassLoader.class */
public class TransformingClassLoader extends AbstractClassLoader {

    /* renamed from: t */
    private ClassTransformerFactory f703t;

    public TransformingClassLoader(ClassLoader parent, ClassFilter filter, ClassTransformerFactory t) {
        super(parent, parent, filter);
        this.f703t = t;
    }

    @Override // org.springframework.cglib.transform.AbstractClassLoader
    protected ClassGenerator getGenerator(ClassReader r) {
        ClassTransformer t2 = this.f703t.newInstance();
        return new TransformingClassGenerator(super.getGenerator(r), t2);
    }
}
