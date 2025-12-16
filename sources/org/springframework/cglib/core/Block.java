package org.springframework.cglib.core;

import org.springframework.asm.Label;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-core-5.3.23.jar:org/springframework/cglib/core/Block.class */
public class Block {

    /* renamed from: e */
    private CodeEmitter f681e;
    private Label start;
    private Label end;

    public Block(CodeEmitter e) {
        this.f681e = e;
        this.start = e.mark();
    }

    public CodeEmitter getCodeEmitter() {
        return this.f681e;
    }

    public void end() {
        if (this.end != null) {
            throw new IllegalStateException("end of label already set");
        }
        this.end = this.f681e.mark();
    }

    public Label getStart() {
        return this.start;
    }

    public Label getEnd() {
        return this.end;
    }
}
