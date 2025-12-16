package com.adobe.internal.xmp.options;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/xmpcore-6.1.11.jar:com/adobe/internal/xmp/options/ParseOptions.class */
public final class ParseOptions extends Options {
    public static final int REQUIRE_XMP_META = 1;
    public static final int STRICT_ALIASING = 4;
    public static final int FIX_CONTROL_CHARS = 8;
    public static final int ACCEPT_LATIN_1 = 16;
    public static final int OMIT_NORMALIZATION = 32;
    public static final int DISALLOW_DOCTYPE = 64;
    private Map<String, Integer> mXMPNodesToLimit = new HashMap();

    public ParseOptions() {
        setOption(88, true);
    }

    public boolean getRequireXMPMeta() {
        return getOption(1);
    }

    public ParseOptions setRequireXMPMeta(boolean value) {
        setOption(1, value);
        return this;
    }

    public boolean getStrictAliasing() {
        return getOption(4);
    }

    public ParseOptions setStrictAliasing(boolean value) {
        setOption(4, value);
        return this;
    }

    public boolean getFixControlChars() {
        return getOption(8);
    }

    public ParseOptions setFixControlChars(boolean value) {
        setOption(8, value);
        return this;
    }

    public boolean getAcceptLatin1() {
        return getOption(16);
    }

    public ParseOptions setOmitNormalization(boolean value) {
        setOption(32, value);
        return this;
    }

    public boolean getOmitNormalization() {
        return getOption(32);
    }

    public ParseOptions setDisallowDoctype(boolean value) {
        setOption(64, value);
        return this;
    }

    public boolean getDisallowDoctype() {
        return getOption(64);
    }

    public ParseOptions setAcceptLatin1(boolean value) {
        setOption(16, value);
        return this;
    }

    public boolean areXMPNodesLimited() {
        return this.mXMPNodesToLimit.size() > 0;
    }

    public ParseOptions setXMPNodesToLimit(Map<String, Integer> nodeMap) {
        this.mXMPNodesToLimit.putAll(nodeMap);
        return this;
    }

    public Map<String, Integer> getXMPNodesToLimit() {
        return Collections.unmodifiableMap(this.mXMPNodesToLimit);
    }

    @Override // com.adobe.internal.xmp.options.Options
    protected String defineOptionName(int option) {
        switch (option) {
            case 1:
                return "REQUIRE_XMP_META";
            case 4:
                return "STRICT_ALIASING";
            case 8:
                return "FIX_CONTROL_CHARS";
            case 16:
                return "ACCEPT_LATIN_1";
            case 32:
                return "OMIT_NORMALIZATION";
            case 64:
                return "DISALLOW_DOCTYPE";
            default:
                return null;
        }
    }

    @Override // com.adobe.internal.xmp.options.Options
    protected int getValidOptions() {
        return 125;
    }
}
