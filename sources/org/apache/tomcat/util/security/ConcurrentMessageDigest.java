package org.apache.tomcat.util.security;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.apache.tomcat.util.res.StringManager;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/tomcat-embed-core-9.0.68.jar:org/apache/tomcat/util/security/ConcurrentMessageDigest.class */
public class ConcurrentMessageDigest {
    private static final String MD5 = "MD5";
    private static final String SHA1 = "SHA-1";

    /* renamed from: sm */
    private static final StringManager f563sm = StringManager.getManager((Class<?>) ConcurrentMessageDigest.class);
    private static final Map<String, Queue<MessageDigest>> queues = new HashMap();

    static {
        try {
            init("MD5");
            init("SHA-1");
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalArgumentException(f563sm.getString("concurrentMessageDigest.noDigest"), e);
        }
    }

    private ConcurrentMessageDigest() {
    }

    public static byte[] digestMD5(byte[]... input) {
        return digest("MD5", input);
    }

    public static byte[] digestSHA1(byte[]... input) {
        return digest("SHA-1", input);
    }

    public static byte[] digest(String algorithm, byte[]... input) {
        return digest(algorithm, 1, input);
    }

    public static byte[] digest(String algorithm, int iterations, byte[]... input) throws NoSuchAlgorithmException {
        Queue<MessageDigest> queue = queues.get(algorithm);
        if (queue == null) {
            throw new IllegalStateException(f563sm.getString("concurrentMessageDigest.noDigest"));
        }
        MessageDigest md = queue.poll();
        if (md == null) {
            try {
                md = MessageDigest.getInstance(algorithm);
            } catch (NoSuchAlgorithmException e) {
                throw new IllegalStateException(f563sm.getString("concurrentMessageDigest.noDigest"), e);
            }
        }
        for (byte[] bytes : input) {
            md.update(bytes);
        }
        byte[] result = md.digest();
        if (iterations > 1) {
            for (int i = 1; i < iterations; i++) {
                md.update(result);
                result = md.digest();
            }
        }
        queue.add(md);
        return result;
    }

    public static void init(String algorithm) throws NoSuchAlgorithmException {
        synchronized (queues) {
            if (!queues.containsKey(algorithm)) {
                MessageDigest md = MessageDigest.getInstance(algorithm);
                Queue<MessageDigest> queue = new ConcurrentLinkedQueue<>();
                queue.add(md);
                queues.put(algorithm, queue);
            }
        }
    }
}
