package org.apache.coyote.http11;

import org.apache.tomcat.util.buf.ByteChunk;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/tomcat-embed-core-9.0.68.jar:org/apache/coyote/http11/Constants.class */
public final class Constants {
    public static final int DEFAULT_CONNECTION_TIMEOUT = 60000;
    public static final String CRLF = "\r\n";

    /* renamed from: CR */
    public static final byte f221CR = 13;

    /* renamed from: LF */
    public static final byte f222LF = 10;

    /* renamed from: SP */
    public static final byte f223SP = 32;

    /* renamed from: HT */
    public static final byte f224HT = 9;
    public static final byte COLON = 58;
    public static final byte SEMI_COLON = 59;

    /* renamed from: A */
    public static final byte f225A = 65;

    /* renamed from: a */
    public static final byte f226a = 97;

    /* renamed from: Z */
    public static final byte f227Z = 90;
    public static final byte QUESTION = 63;
    public static final byte LC_OFFSET = -32;
    public static final String CONNECTION = "Connection";

    @Deprecated
    public static final String KEEPALIVE = "keep-alive";
    public static final String KEEP_ALIVE_HEADER_VALUE_TOKEN = "keep-alive";
    public static final String CHUNKED = "chunked";
    public static final String TRANSFERENCODING = "Transfer-Encoding";
    public static final String KEEP_ALIVE_HEADER_NAME = "Keep-Alive";
    public static final int IDENTITY_FILTER = 0;
    public static final int CHUNKED_FILTER = 1;
    public static final int VOID_FILTER = 2;
    public static final int GZIP_FILTER = 3;
    public static final int BUFFERED_FILTER = 3;
    public static final String HTTP_10 = "HTTP/1.0";
    public static final String CLOSE = "close";

    @Deprecated
    public static final byte[] CLOSE_BYTES = ByteChunk.convertToBytes(CLOSE);

    @Deprecated
    public static final byte[] KEEPALIVE_BYTES = ByteChunk.convertToBytes("keep-alive");
    public static final byte[] ACK_BYTES = ByteChunk.convertToBytes("HTTP/1.1 100 \r\n\r\n");
    public static final byte[] _200_BYTES = ByteChunk.convertToBytes("200");
    public static final byte[] _400_BYTES = ByteChunk.convertToBytes("400");
    public static final byte[] _404_BYTES = ByteChunk.convertToBytes("404");
    public static final String HTTP_11 = "HTTP/1.1";
    public static final byte[] HTTP_11_BYTES = ByteChunk.convertToBytes(HTTP_11);
}
