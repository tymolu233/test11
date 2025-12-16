package org.apache.shiro.crypto.hash.format;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.apache.shiro.util.ClassUtils;
import org.apache.shiro.util.StringUtils;
import org.apache.shiro.util.UnknownClassException;

/* JADX WARN: Classes with same name are omitted:
  DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/crypto/hash/format/DefaultHashFormatFactory.class
 */
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-crypto-hash-1.13.0.jar:org/apache/shiro/crypto/hash/format/DefaultHashFormatFactory.class */
public class DefaultHashFormatFactory implements HashFormatFactory {
    private Set<String> searchPackages = new HashSet();
    private Map<String, String> formatClassNames = new HashMap();

    public Map<String, String> getFormatClassNames() {
        return this.formatClassNames;
    }

    public void setFormatClassNames(Map<String, String> formatClassNames) {
        this.formatClassNames = formatClassNames;
    }

    public Set<String> getSearchPackages() {
        return this.searchPackages;
    }

    public void setSearchPackages(Set<String> searchPackages) {
        this.searchPackages = searchPackages;
    }

    @Override // org.apache.shiro.crypto.hash.format.HashFormatFactory
    public HashFormat getInstance(String in) {
        if (in == null) {
            return null;
        }
        HashFormat hashFormat = null;
        Class clazz = null;
        if (in.startsWith("$")) {
            String test = in.substring("$".length());
            String[] tokens = test.split("\\$");
            String possibleMcfId = (tokens == null || tokens.length <= 0) ? null : tokens[0];
            if (possibleMcfId != null) {
                clazz = getHashFormatClass(possibleMcfId);
            }
        }
        if (clazz == null) {
            clazz = getHashFormatClass(in);
        }
        if (clazz != null) {
            hashFormat = newHashFormatInstance(clazz);
        }
        return hashFormat;
    }

    protected Class getHashFormatClass(String token) {
        ProvidedHashFormat provided;
        String value;
        Class clazz = null;
        if (this.formatClassNames != null && (value = this.formatClassNames.get(token)) != null) {
            clazz = lookupHashFormatClass(value);
        }
        if (clazz == null && (provided = ProvidedHashFormat.byId(token)) != null) {
            clazz = provided.getHashFormatClass();
        }
        if (clazz == null) {
            clazz = lookupHashFormatClass(token);
        }
        if (clazz == null && this.searchPackages != null) {
            for (String packageName : this.searchPackages) {
                clazz = getHashFormatClass(packageName, token);
                if (clazz != null) {
                    break;
                }
            }
        }
        if (clazz != null) {
            assertHashFormatImpl(clazz);
        }
        return clazz;
    }

    protected Class getHashFormatClass(String packageName, String token) {
        String pkg = packageName == null ? "" : packageName;
        Class clazz = lookupHashFormatClass(token);
        if (clazz == null) {
            String test = pkg + "." + token;
            clazz = lookupHashFormatClass(test);
        }
        if (clazz == null) {
            String test2 = pkg + "." + StringUtils.uppercaseFirstChar(token) + "Format";
            clazz = lookupHashFormatClass(test2);
        }
        if (clazz == null) {
            String test3 = pkg + "." + token + "Format";
            clazz = lookupHashFormatClass(test3);
        }
        if (clazz == null) {
            String test4 = pkg + "." + StringUtils.uppercaseFirstChar(token) + "HashFormat";
            clazz = lookupHashFormatClass(test4);
        }
        if (clazz == null) {
            String test5 = pkg + "." + token + "HashFormat";
            clazz = lookupHashFormatClass(test5);
        }
        if (clazz == null) {
            String test6 = pkg + "." + StringUtils.uppercaseFirstChar(token) + "CryptFormat";
            clazz = lookupHashFormatClass(test6);
        }
        if (clazz == null) {
            String test7 = pkg + "." + token + "CryptFormat";
            clazz = lookupHashFormatClass(test7);
        }
        if (clazz == null) {
            return null;
        }
        assertHashFormatImpl(clazz);
        return clazz;
    }

    protected Class lookupHashFormatClass(String name) {
        try {
            return ClassUtils.forName(name);
        } catch (UnknownClassException e) {
            return null;
        }
    }

    protected final void assertHashFormatImpl(Class clazz) {
        if (!HashFormat.class.isAssignableFrom(clazz) || clazz.isInterface()) {
            throw new IllegalArgumentException("Discovered class [" + clazz.getName() + "] is not a " + HashFormat.class.getName() + " implementation.");
        }
    }

    protected final HashFormat newHashFormatInstance(Class clazz) {
        assertHashFormatImpl(clazz);
        return (HashFormat) ClassUtils.newInstance(clazz);
    }
}
