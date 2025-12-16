package com.fasterxml.jackson.core.sym;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/jackson-core-2.13.4.jar:com/fasterxml/jackson/core/sym/Name2.class */
public final class Name2 extends Name {

    /* renamed from: q1 */
    private final int f38q1;

    /* renamed from: q2 */
    private final int f39q2;

    Name2(String name, int hash, int quad1, int quad2) {
        super(name, hash);
        this.f38q1 = quad1;
        this.f39q2 = quad2;
    }

    @Override // com.fasterxml.jackson.core.sym.Name
    public boolean equals(int quad) {
        return false;
    }

    @Override // com.fasterxml.jackson.core.sym.Name
    public boolean equals(int quad1, int quad2) {
        return quad1 == this.f38q1 && quad2 == this.f39q2;
    }

    @Override // com.fasterxml.jackson.core.sym.Name
    public boolean equals(int quad1, int quad2, int q3) {
        return false;
    }

    @Override // com.fasterxml.jackson.core.sym.Name
    public boolean equals(int[] quads, int qlen) {
        return qlen == 2 && quads[0] == this.f38q1 && quads[1] == this.f39q2;
    }
}
