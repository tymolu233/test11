package org.apache.pdfbox.filter;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.pdfbox.cos.COSDictionary;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/pdfbox-2.0.30.jar:org/apache/pdfbox/filter/RunLengthDecodeFilter.class */
final class RunLengthDecodeFilter extends Filter {
    private static final Log LOG = LogFactory.getLog((Class<?>) RunLengthDecodeFilter.class);
    private static final int RUN_LENGTH_EOD = 128;

    RunLengthDecodeFilter() {
    }

    @Override // org.apache.pdfbox.filter.Filter
    public DecodeResult decode(InputStream encoded, OutputStream decoded, COSDictionary parameters, int index) throws IOException {
        int compressedRead;
        byte[] buffer = new byte[128];
        while (true) {
            int dupAmount = encoded.read();
            if (dupAmount == -1 || dupAmount == 128) {
                break;
            }
            if (dupAmount <= 127) {
                int i = dupAmount + 1;
                while (true) {
                    int amountToCopy = i;
                    if (amountToCopy <= 0 || (compressedRead = encoded.read(buffer, 0, amountToCopy)) == -1) {
                        break;
                    }
                    decoded.write(buffer, 0, compressedRead);
                    i = amountToCopy - compressedRead;
                }
            } else {
                int dupByte = encoded.read();
                if (dupByte == -1) {
                    break;
                }
                for (int i2 = 0; i2 < 257 - dupAmount; i2++) {
                    decoded.write(dupByte);
                }
            }
        }
        return new DecodeResult(parameters);
    }

    @Override // org.apache.pdfbox.filter.Filter
    protected void encode(InputStream input, OutputStream encoded, COSDictionary parameters) throws IOException {
        int lastVal = -1;
        int count = 0;
        boolean equality = false;
        byte[] buf = new byte[128];
        while (true) {
            int byt = input.read();
            if (byt == -1) {
                break;
            }
            if (lastVal == -1) {
                lastVal = byt;
                count = 1;
            } else if (count == 128) {
                if (equality) {
                    encoded.write(129);
                    encoded.write(lastVal);
                } else {
                    encoded.write(127);
                    encoded.write(buf, 0, 128);
                }
                equality = false;
                lastVal = byt;
                count = 1;
            } else if (count == 1) {
                if (byt == lastVal) {
                    equality = true;
                } else {
                    buf[0] = (byte) lastVal;
                    buf[1] = (byte) byt;
                    lastVal = byt;
                }
                count = 2;
            } else if (byt == lastVal) {
                if (equality) {
                    count++;
                } else {
                    encoded.write(count - 2);
                    encoded.write(buf, 0, count - 1);
                    count = 2;
                    equality = true;
                }
            } else {
                if (equality) {
                    encoded.write(257 - count);
                    encoded.write(lastVal);
                    equality = false;
                    count = 1;
                } else {
                    buf[count] = (byte) byt;
                    count++;
                }
                lastVal = byt;
            }
        }
        if (count > 0) {
            if (count == 1) {
                encoded.write(0);
                encoded.write(lastVal);
            } else if (equality) {
                encoded.write(257 - count);
                encoded.write(lastVal);
            } else {
                encoded.write(count - 1);
                encoded.write(buf, 0, count);
            }
        }
        encoded.write(128);
    }
}
