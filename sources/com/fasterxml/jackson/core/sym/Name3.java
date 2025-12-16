package com.fasterxml.jackson.core.sym;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/jackson-core-2.13.4.jar:com/fasterxml/jackson/core/sym/Name3.class */
public final class Name3 extends Name {

    /* renamed from: q1 */
    private final int f40q1;

    /* renamed from: q2 */
    private final int f41q2;

    /* renamed from: q3 */
    private final int f42q3;

    Name3(String name, int hash, int i1, int i2, int i3) {
        super(name, hash);
        this.f40q1 = i1;
        this.f41q2 = i2;
        this.f42q3 = i3;
    }

    @Override // com.fasterxml.jackson.core.sym.Name
    public boolean equals(int quad) {
        return false;
    }

    @Override // com.fasterxml.jackson.core.sym.Name
    public boolean equals(int quad1, int quad2) {
        return false;
    }

    @Override // com.fasterxml.jackson.core.sym.Name
    public boolean equals(int quad1, int quad2, int quad3) {
        return this.f40q1 == quad1 && this.f41q2 == quad2 && this.f42q3 == quad3;
    }

    @Override // com.fasterxml.jackson.core.sym.Name
    public boolean equals(int[] quads, int qlen) {
        return qlen == 3 && quads[0] == this.f40q1 && quads[1] == this.f41q2 && quads[2] == this.f42q3;
    }
}
