package org.apache.catalina.realm;

import java.io.IOException;
import javax.security.auth.callback.Callback;
import javax.security.auth.callback.CallbackHandler;
import javax.security.auth.callback.NameCallback;
import javax.security.auth.callback.PasswordCallback;
import javax.security.auth.callback.TextInputCallback;
import javax.security.auth.callback.UnsupportedCallbackException;
import org.apache.tomcat.util.res.StringManager;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/tomcat-embed-core-9.0.68.jar:org/apache/catalina/realm/JAASCallbackHandler.class */
public class JAASCallbackHandler implements CallbackHandler {

    /* renamed from: sm */
    protected static final StringManager f142sm = StringManager.getManager((Class<?>) JAASCallbackHandler.class);
    protected final String password;
    protected final JAASRealm realm;
    protected final String username;
    protected final String nonce;

    /* renamed from: nc */
    protected final String f143nc;
    protected final String cnonce;
    protected final String qop;
    protected final String realmName;
    protected final String md5a2;
    protected final String authMethod;

    public JAASCallbackHandler(JAASRealm realm, String username, String password) {
        this(realm, username, password, null, null, null, null, null, null, null);
    }

    public JAASCallbackHandler(JAASRealm realm, String username, String password, String nonce, String nc, String cnonce, String qop, String realmName, String md5a2, String authMethod) {
        this.realm = realm;
        this.username = username;
        if (password != null && realm.hasMessageDigest()) {
            this.password = realm.getCredentialHandler().mutate(password);
        } else {
            this.password = password;
        }
        this.nonce = nonce;
        this.f143nc = nc;
        this.cnonce = cnonce;
        this.qop = qop;
        this.realmName = realmName;
        this.md5a2 = md5a2;
        this.authMethod = authMethod;
    }

    @Override // javax.security.auth.callback.CallbackHandler
    public void handle(Callback[] callbacks) throws UnsupportedCallbackException, IOException {
        char[] passwordcontents;
        for (Callback callback : callbacks) {
            if (callback instanceof NameCallback) {
                if (this.realm.getContainer().getLogger().isTraceEnabled()) {
                    this.realm.getContainer().getLogger().trace(f142sm.getString("jaasCallback.username", this.username));
                }
                ((NameCallback) callback).setName(this.username);
            } else if (callback instanceof PasswordCallback) {
                if (this.password != null) {
                    passwordcontents = this.password.toCharArray();
                } else {
                    passwordcontents = new char[0];
                }
                ((PasswordCallback) callback).setPassword(passwordcontents);
            } else if (callback instanceof TextInputCallback) {
                TextInputCallback cb = (TextInputCallback) callback;
                if (cb.getPrompt().equals("nonce")) {
                    cb.setText(this.nonce);
                } else if (cb.getPrompt().equals("nc")) {
                    cb.setText(this.f143nc);
                } else if (cb.getPrompt().equals("cnonce")) {
                    cb.setText(this.cnonce);
                } else if (cb.getPrompt().equals("qop")) {
                    cb.setText(this.qop);
                } else if (cb.getPrompt().equals("realmName")) {
                    cb.setText(this.realmName);
                } else if (cb.getPrompt().equals("md5a2")) {
                    cb.setText(this.md5a2);
                } else if (cb.getPrompt().equals("authMethod")) {
                    cb.setText(this.authMethod);
                } else if (cb.getPrompt().equals("catalinaBase")) {
                    cb.setText(this.realm.getContainer().getCatalinaBase().getAbsolutePath());
                } else {
                    throw new UnsupportedCallbackException(callback);
                }
            } else {
                throw new UnsupportedCallbackException(callback);
            }
        }
    }
}
