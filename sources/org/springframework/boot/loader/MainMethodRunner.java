package org.springframework.boot.loader;

import java.lang.reflect.Method;
import org.apache.shiro.config.IniSecurityManagerFactory;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:org/springframework/boot/loader/MainMethodRunner.class */
public class MainMethodRunner {
    private final String mainClassName;
    private final String[] args;

    public MainMethodRunner(String mainClass, String[] args) {
        this.mainClassName = mainClass;
        this.args = args != null ? (String[]) args.clone() : null;
    }

    public void run() throws Exception {
        Class<?> mainClass = Class.forName(this.mainClassName, false, Thread.currentThread().getContextClassLoader());
        Method mainMethod = mainClass.getDeclaredMethod(IniSecurityManagerFactory.MAIN_SECTION_NAME, String[].class);
        mainMethod.setAccessible(true);
        mainMethod.invoke(null, this.args);
    }
}
