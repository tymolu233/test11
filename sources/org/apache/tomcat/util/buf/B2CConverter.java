package org.apache.tomcat.util.buf;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CoderResult;
import java.nio.charset.CodingErrorAction;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import org.apache.tomcat.util.buf.ByteChunk;
import org.apache.tomcat.util.res.StringManager;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/tomcat-embed-core-9.0.68.jar:org/apache/tomcat/util/buf/B2CConverter.class */
public class B2CConverter {

    /* renamed from: sm */
    private static final StringManager f474sm = StringManager.getManager((Class<?>) B2CConverter.class);
    private static final CharsetCache charsetCache = new CharsetCache();
    protected static final int LEFTOVER_SIZE = 9;
    private final CharsetDecoder decoder;

    /* renamed from: bb */
    private ByteBuffer f475bb;

    /* renamed from: cb */
    private CharBuffer f476cb;
    private final ByteBuffer leftovers;

    public static Charset getCharset(String enc) throws UnsupportedEncodingException {
        String lowerCaseEnc = enc.toLowerCase(Locale.ENGLISH);
        Charset charset = charsetCache.getCharset(lowerCaseEnc);
        if (charset == null) {
            throw new UnsupportedEncodingException(f474sm.getString("b2cConverter.unknownEncoding", lowerCaseEnc));
        }
        return charset;
    }

    public B2CConverter(Charset charset) {
        this(charset, false);
    }

    public B2CConverter(Charset charset, boolean replaceOnError) {
        CodingErrorAction action;
        this.f475bb = null;
        this.f476cb = null;
        byte[] left = new byte[9];
        this.leftovers = ByteBuffer.wrap(left);
        if (replaceOnError) {
            action = CodingErrorAction.REPLACE;
        } else {
            action = CodingErrorAction.REPORT;
        }
        if (charset.equals(StandardCharsets.UTF_8)) {
            this.decoder = new Utf8Decoder();
        } else {
            this.decoder = charset.newDecoder();
        }
        this.decoder.onMalformedInput(action);
        this.decoder.onUnmappableCharacter(action);
    }

    public void recycle() {
        this.decoder.reset();
        this.leftovers.position(0);
    }

    public void convert(ByteChunk bc, CharChunk cc, boolean endOfInput) throws IOException {
        CoderResult result;
        if (this.f475bb == null || this.f475bb.array() != bc.getBuffer()) {
            this.f475bb = ByteBuffer.wrap(bc.getBuffer(), bc.getStart(), bc.getLength());
        } else {
            this.f475bb.limit(bc.getEnd());
            this.f475bb.position(bc.getStart());
        }
        if (this.f476cb == null || this.f476cb.array() != cc.getBuffer()) {
            this.f476cb = CharBuffer.wrap(cc.getBuffer(), cc.getEnd(), cc.getBuffer().length - cc.getEnd());
        } else {
            this.f476cb.limit(cc.getBuffer().length);
            this.f476cb.position(cc.getEnd());
        }
        if (this.leftovers.position() > 0) {
            int pos = this.f476cb.position();
            do {
                this.leftovers.put(bc.subtractB());
                this.leftovers.flip();
                result = this.decoder.decode(this.leftovers, this.f476cb, endOfInput);
                this.leftovers.position(this.leftovers.limit());
                this.leftovers.limit(this.leftovers.array().length);
                if (!result.isUnderflow()) {
                    break;
                }
            } while (this.f476cb.position() == pos);
            if (result.isError() || result.isMalformed()) {
                result.throwException();
            }
            this.f475bb.position(bc.getStart());
            this.leftovers.position(0);
        }
        CoderResult result2 = this.decoder.decode(this.f475bb, this.f476cb, endOfInput);
        if (result2.isError() || result2.isMalformed()) {
            result2.throwException();
            return;
        }
        if (result2.isOverflow()) {
            bc.setOffset(this.f475bb.position());
            cc.setEnd(this.f476cb.position());
        } else if (result2.isUnderflow()) {
            bc.setOffset(this.f475bb.position());
            cc.setEnd(this.f476cb.position());
            if (bc.getLength() > 0) {
                this.leftovers.limit(this.leftovers.array().length);
                this.leftovers.position(bc.getLength());
                bc.subtract(this.leftovers.array(), 0, bc.getLength());
            }
        }
    }

    public void convert(ByteBuffer bc, CharBuffer cc, ByteChunk.ByteInputChannel ic, boolean endOfInput) throws IOException {
        byte chr;
        CoderResult result;
        if (this.f475bb == null || this.f475bb.array() != bc.array()) {
            this.f475bb = ByteBuffer.wrap(bc.array(), bc.arrayOffset() + bc.position(), bc.remaining());
        } else {
            this.f475bb.limit(bc.limit());
            this.f475bb.position(bc.position());
        }
        if (this.f476cb == null || this.f476cb.array() != cc.array()) {
            this.f476cb = CharBuffer.wrap(cc.array(), cc.limit(), cc.capacity() - cc.limit());
        } else {
            this.f476cb.limit(cc.capacity());
            this.f476cb.position(cc.limit());
        }
        if (this.leftovers.position() > 0) {
            int pos = this.f476cb.position();
            do {
                if (bc.remaining() == 0) {
                    int n = ic.realReadBytes();
                    chr = n < 0 ? (byte) -1 : bc.get();
                } else {
                    chr = bc.get();
                }
                this.leftovers.put(chr);
                this.leftovers.flip();
                result = this.decoder.decode(this.leftovers, this.f476cb, endOfInput);
                this.leftovers.position(this.leftovers.limit());
                this.leftovers.limit(this.leftovers.array().length);
                if (!result.isUnderflow()) {
                    break;
                }
            } while (this.f476cb.position() == pos);
            if (result.isError() || result.isMalformed()) {
                result.throwException();
            }
            this.f475bb.position(bc.position());
            this.leftovers.position(0);
        }
        CoderResult result2 = this.decoder.decode(this.f475bb, this.f476cb, endOfInput);
        if (result2.isError() || result2.isMalformed()) {
            result2.throwException();
            return;
        }
        if (result2.isOverflow()) {
            bc.position(this.f475bb.position());
            cc.limit(this.f476cb.position());
        } else if (result2.isUnderflow()) {
            bc.position(this.f475bb.position());
            cc.limit(this.f476cb.position());
            if (bc.remaining() > 0) {
                this.leftovers.limit(this.leftovers.array().length);
                this.leftovers.position(bc.remaining());
                bc.get(this.leftovers.array(), 0, bc.remaining());
            }
        }
    }

    public Charset getCharset() {
        return this.decoder.charset();
    }
}
