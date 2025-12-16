package org.apache.tomcat.websocket;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Map;
import org.apache.naming.ResourceRef;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.apache.shiro.crypto.hash.Md5Hash;
import org.apache.tomcat.util.security.MD5Encoder;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/tomcat-embed-websocket-9.0.68.jar:org/apache/tomcat/websocket/DigestAuthenticator.class */
public class DigestAuthenticator extends Authenticator {
    public static final String schemeName = "digest";
    private static final Object cnonceGeneratorLock = new Object();
    private static volatile SecureRandom cnonceGenerator;
    private int nonceCount = 0;
    private long cNonce;

    @Override // org.apache.tomcat.websocket.Authenticator
    public String getAuthorization(String requestUri, String authenticateHeader, String userName, String userPassword, String userRealm) throws AuthenticationException {
        validateUsername(userName);
        validatePassword(userPassword);
        Map<String, String> parameterMap = parseAuthenticateHeader(authenticateHeader);
        String realm = parameterMap.get("realm");
        validateRealm(userRealm, realm);
        String nonce = parameterMap.get("nonce");
        String messageQop = parameterMap.get("qop");
        String algorithm = parameterMap.get("algorithm") == null ? Md5Hash.ALGORITHM_NAME : parameterMap.get("algorithm");
        String opaque = parameterMap.get("opaque");
        StringBuilder challenge = new StringBuilder();
        if (!messageQop.isEmpty()) {
            if (cnonceGenerator == null) {
                synchronized (cnonceGeneratorLock) {
                    if (cnonceGenerator == null) {
                        cnonceGenerator = new SecureRandom();
                    }
                }
            }
            this.cNonce = cnonceGenerator.nextLong();
            this.nonceCount++;
        }
        challenge.append("Digest ");
        challenge.append("username =\"" + userName + "\",");
        challenge.append("realm=\"" + realm + "\",");
        challenge.append("nonce=\"" + nonce + "\",");
        challenge.append("uri=\"" + requestUri + "\",");
        try {
            challenge.append("response=\"" + calculateRequestDigest(requestUri, userName, userPassword, realm, nonce, messageQop, algorithm) + "\",");
            challenge.append("algorithm=" + algorithm + ",");
            challenge.append("opaque=\"" + opaque + "\",");
            if (!messageQop.isEmpty()) {
                challenge.append("qop=\"" + messageQop + OperatorName.SHOW_TEXT_LINE_AND_SPACE);
                challenge.append(",cnonce=\"" + this.cNonce + "\",");
                challenge.append("nc=" + String.format("%08X", Integer.valueOf(this.nonceCount)));
            }
            return challenge.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new AuthenticationException("Unable to generate request digest " + e.getMessage());
        }
    }

    private String calculateRequestDigest(String requestUri, String userName, String password, String realm, String nonce, String qop, String algorithm) throws NoSuchAlgorithmException {
        String A1;
        StringBuilder preDigest = new StringBuilder();
        if (algorithm.equalsIgnoreCase(Md5Hash.ALGORITHM_NAME)) {
            A1 = userName + ":" + realm + ":" + password;
        } else {
            A1 = encodeMD5(userName + ":" + realm + ":" + password) + ":" + nonce + ":" + this.cNonce;
        }
        String A2 = "GET:" + requestUri;
        preDigest.append(encodeMD5(A1));
        preDigest.append(':');
        preDigest.append(nonce);
        if (qop.toLowerCase().contains(ResourceRef.AUTH)) {
            preDigest.append(':');
            preDigest.append(String.format("%08X", Integer.valueOf(this.nonceCount)));
            preDigest.append(':');
            preDigest.append(String.valueOf(this.cNonce));
            preDigest.append(':');
            preDigest.append(qop);
        }
        preDigest.append(':');
        preDigest.append(encodeMD5(A2));
        return encodeMD5(preDigest.toString());
    }

    private String encodeMD5(String value) throws NoSuchAlgorithmException {
        byte[] bytesOfMessage = value.getBytes(StandardCharsets.ISO_8859_1);
        MessageDigest md = MessageDigest.getInstance(Md5Hash.ALGORITHM_NAME);
        byte[] thedigest = md.digest(bytesOfMessage);
        return MD5Encoder.encode(thedigest);
    }

    @Override // org.apache.tomcat.websocket.Authenticator
    public String getSchemeName() {
        return schemeName;
    }
}
