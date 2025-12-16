package ch.qos.logback.core.util;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/logback-core-1.2.11.jar:ch/qos/logback/core/util/CharSequenceState.class */
class CharSequenceState {

    /* renamed from: c */
    final char f16c;
    int occurrences = 1;

    public CharSequenceState(char c) {
        this.f16c = c;
    }

    void incrementOccurrences() {
        this.occurrences++;
    }
}
