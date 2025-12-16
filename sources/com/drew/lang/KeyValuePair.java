package com.drew.lang;

import com.drew.lang.annotations.NotNull;
import com.drew.metadata.StringValue;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/lang/KeyValuePair.class */
public class KeyValuePair {
    private final String _key;
    private final StringValue _value;

    public KeyValuePair(@NotNull String key, @NotNull StringValue value) {
        this._key = key;
        this._value = value;
    }

    @NotNull
    public String getKey() {
        return this._key;
    }

    @NotNull
    public StringValue getValue() {
        return this._value;
    }

    public String toString() {
        return this._key + ": " + this._value;
    }
}
