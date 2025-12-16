package com.example.doctoolkit.utils;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.apache.shiro.crypto.hash.Md5Hash;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/classes/com/example/doctoolkit/utils/Crypt.class */
public class Crypt {
    public static String md5(String s) throws NoSuchAlgorithmException {
        StringBuilder sb = new StringBuilder();
        try {
            MessageDigest digest = MessageDigest.getInstance(Md5Hash.ALGORITHM_NAME);
            byte[] hashedBytes = digest.digest(s.getBytes());
            for (byte b : hashedBytes) {
                sb.append(Integer.toString((b & 255) + 256, 16).substring(1));
            }
        } catch (Exception e) {
        }
        return sb.toString();
    }
}
