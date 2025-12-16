package org.springframework.boot.jarmode.layertools;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-jarmode-layertools-2.6.13.jar:org/springframework/boot/jarmode/layertools/UnknownOptionException.class */
class UnknownOptionException extends RuntimeException {
    private final String optionName;

    UnknownOptionException(String optionName) {
        this.optionName = optionName;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return "--" + this.optionName;
    }
}
