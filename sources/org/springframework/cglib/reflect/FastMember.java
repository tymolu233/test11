package org.springframework.cglib.reflect;

import java.lang.reflect.Member;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-core-5.3.23.jar:org/springframework/cglib/reflect/FastMember.class */
public abstract class FastMember {

    /* renamed from: fc */
    protected FastClass f700fc;
    protected Member member;
    protected int index;

    public abstract Class[] getParameterTypes();

    public abstract Class[] getExceptionTypes();

    protected FastMember(FastClass fc, Member member, int index) {
        this.f700fc = fc;
        this.member = member;
        this.index = index;
    }

    public int getIndex() {
        return this.index;
    }

    public String getName() {
        return this.member.getName();
    }

    public Class getDeclaringClass() {
        return this.f700fc.getJavaClass();
    }

    public int getModifiers() {
        return this.member.getModifiers();
    }

    public String toString() {
        return this.member.toString();
    }

    public int hashCode() {
        return this.member.hashCode();
    }

    public boolean equals(Object o) {
        if (o == null || !(o instanceof FastMember)) {
            return false;
        }
        return this.member.equals(((FastMember) o).member);
    }
}
