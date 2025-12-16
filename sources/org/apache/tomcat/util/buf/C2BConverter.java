package org.apache.tomcat.util.buf;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;
import java.nio.charset.CodingErrorAction;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/tomcat-embed-core-9.0.68.jar:org/apache/tomcat/util/buf/C2BConverter.class */
public final class C2BConverter {
    private final CharsetEncoder encoder;

    /* renamed from: bb */
    private ByteBuffer f479bb = null;

    /* renamed from: cb */
    private CharBuffer f480cb = null;
    private final CharBuffer leftovers;

    public C2BConverter(Charset charset) {
        this.encoder = charset.newEncoder();
        this.encoder.onUnmappableCharacter(CodingErrorAction.REPLACE).onMalformedInput(CodingErrorAction.REPLACE);
        char[] left = new char[4];
        this.leftovers = CharBuffer.wrap(left);
    }

    public void recycle() {
        this.encoder.reset();
        this.leftovers.position(0);
    }

    public boolean isUndeflow() {
        return this.leftovers.position() > 0;
    }

    public void convert(CharChunk cc, ByteChunk bc) throws IOException {
        CoderResult result;
        if (this.f479bb == null || this.f479bb.array() != bc.getBuffer()) {
            this.f479bb = ByteBuffer.wrap(bc.getBuffer(), bc.getEnd(), bc.getBuffer().length - bc.getEnd());
        } else {
            this.f479bb.limit(bc.getBuffer().length);
            this.f479bb.position(bc.getEnd());
        }
        if (this.f480cb == null || this.f480cb.array() != cc.getBuffer()) {
            this.f480cb = CharBuffer.wrap(cc.getBuffer(), cc.getStart(), cc.getLength());
        } else {
            this.f480cb.limit(cc.getEnd());
            this.f480cb.position(cc.getStart());
        }
        if (this.leftovers.position() > 0) {
            int pos = this.f479bb.position();
            do {
                this.leftovers.put((char) cc.subtract());
                this.leftovers.flip();
                result = this.encoder.encode(this.leftovers, this.f479bb, false);
                this.leftovers.position(this.leftovers.limit());
                this.leftovers.limit(this.leftovers.array().length);
                if (!result.isUnderflow()) {
                    break;
                }
            } while (this.f479bb.position() == pos);
            if (result.isError() || result.isMalformed()) {
                result.throwException();
            }
            this.f480cb.position(cc.getStart());
            this.leftovers.position(0);
        }
        CoderResult result2 = this.encoder.encode(this.f480cb, this.f479bb, false);
        if (result2.isError() || result2.isMalformed()) {
            result2.throwException();
            return;
        }
        if (result2.isOverflow()) {
            bc.setEnd(this.f479bb.position());
            cc.setOffset(this.f480cb.position());
        } else if (result2.isUnderflow()) {
            bc.setEnd(this.f479bb.position());
            cc.setOffset(this.f480cb.position());
            if (cc.getLength() > 0) {
                this.leftovers.limit(this.leftovers.array().length);
                this.leftovers.position(cc.getLength());
                cc.subtract(this.leftovers.array(), 0, cc.getLength());
            }
        }
    }

    public void convert(CharBuffer cc, ByteBuffer bc) throws IOException {
        CoderResult result;
        if (this.f479bb == null || this.f479bb.array() != bc.array()) {
            this.f479bb = ByteBuffer.wrap(bc.array(), bc.limit(), bc.capacity() - bc.limit());
        } else {
            this.f479bb.limit(bc.capacity());
            this.f479bb.position(bc.limit());
        }
        if (this.f480cb == null || this.f480cb.array() != cc.array()) {
            this.f480cb = CharBuffer.wrap(cc.array(), cc.arrayOffset() + cc.position(), cc.remaining());
        } else {
            this.f480cb.limit(cc.limit());
            this.f480cb.position(cc.position());
        }
        if (this.leftovers.position() > 0) {
            int pos = this.f479bb.position();
            do {
                this.leftovers.put(cc.get());
                this.leftovers.flip();
                result = this.encoder.encode(this.leftovers, this.f479bb, false);
                this.leftovers.position(this.leftovers.limit());
                this.leftovers.limit(this.leftovers.array().length);
                if (!result.isUnderflow()) {
                    break;
                }
            } while (this.f479bb.position() == pos);
            if (result.isError() || result.isMalformed()) {
                result.throwException();
            }
            this.f480cb.position(cc.position());
            this.leftovers.position(0);
        }
        CoderResult result2 = this.encoder.encode(this.f480cb, this.f479bb, false);
        if (result2.isError() || result2.isMalformed()) {
            result2.throwException();
            return;
        }
        if (result2.isOverflow()) {
            bc.limit(this.f479bb.position());
            cc.position(this.f480cb.position());
        } else if (result2.isUnderflow()) {
            bc.limit(this.f479bb.position());
            cc.position(this.f480cb.position());
            if (cc.remaining() > 0) {
                this.leftovers.limit(this.leftovers.array().length);
                this.leftovers.position(cc.remaining());
                cc.get(this.leftovers.array(), 0, cc.remaining());
            }
        }
    }

    public Charset getCharset() {
        return this.encoder.charset();
    }
}
