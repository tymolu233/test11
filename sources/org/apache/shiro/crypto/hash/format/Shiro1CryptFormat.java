package org.apache.shiro.crypto.hash.format;

import org.apache.shiro.codec.Base64;
import org.apache.shiro.crypto.hash.Hash;
import org.apache.shiro.crypto.hash.SimpleHash;
import org.apache.shiro.util.ByteSource;
import org.apache.shiro.util.StringUtils;

/* JADX WARN: Classes with same name are omitted:
  DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/crypto/hash/format/Shiro1CryptFormat.class
 */
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-crypto-hash-1.13.0.jar:org/apache/shiro/crypto/hash/format/Shiro1CryptFormat.class */
public class Shiro1CryptFormat implements ModularCryptFormat, ParsableHashFormat {

    /* renamed from: ID */
    public static final String f468ID = "shiro1";
    public static final String MCF_PREFIX = "$shiro1$";

    @Override // org.apache.shiro.crypto.hash.format.ModularCryptFormat
    public String getId() {
        return f468ID;
    }

    @Override // org.apache.shiro.crypto.hash.format.HashFormat
    public String format(Hash hash) {
        if (hash == null) {
            return null;
        }
        String algorithmName = hash.getAlgorithmName();
        ByteSource salt = hash.getSalt();
        int iterations = hash.getIterations();
        StringBuilder sb = new StringBuilder(MCF_PREFIX).append(algorithmName).append("$").append(iterations).append("$");
        if (salt != null) {
            sb.append(salt.toBase64());
        }
        sb.append("$");
        sb.append(hash.toBase64());
        return sb.toString();
    }

    @Override // org.apache.shiro.crypto.hash.format.ParsableHashFormat
    public Hash parse(String formatted) throws NumberFormatException {
        if (formatted == null) {
            return null;
        }
        if (!formatted.startsWith(MCF_PREFIX)) {
            throw new IllegalArgumentException("The argument is not a valid 'shiro1' formatted hash.");
        }
        String suffix = formatted.substring(MCF_PREFIX.length());
        String[] parts = suffix.split("\\$");
        int i = parts.length - 1;
        int i2 = i - 1;
        String digestBase64 = parts[i];
        int i3 = i2 - 1;
        String saltBase64 = parts[i2];
        String iterationsString = parts[i3];
        String algorithmName = parts[i3 - 1];
        byte[] digest = Base64.decode(digestBase64);
        ByteSource salt = null;
        if (StringUtils.hasLength(saltBase64)) {
            byte[] saltBytes = Base64.decode(saltBase64);
            salt = ByteSource.Util.bytes(saltBytes);
        }
        try {
            int iterations = Integer.parseInt(iterationsString);
            SimpleHash hash = new SimpleHash(algorithmName);
            hash.setBytes(digest);
            if (salt != null) {
                hash.setSalt(salt);
            }
            hash.setIterations(iterations);
            return hash;
        } catch (NumberFormatException e) {
            String msg = "Unable to parse formatted hash string: " + formatted;
            throw new IllegalArgumentException(msg, e);
        }
    }
}
