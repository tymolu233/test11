package org.springframework.scripting;

import java.io.IOException;
import org.springframework.lang.Nullable;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-context-5.3.23.jar:org/springframework/scripting/ScriptFactory.class */
public interface ScriptFactory {
    String getScriptSourceLocator();

    @Nullable
    Class<?>[] getScriptInterfaces();

    boolean requiresConfigInterface();

    @Nullable
    Object getScriptedObject(ScriptSource scriptSource, @Nullable Class<?>... actualInterfaces) throws ScriptCompilationException, IOException;

    @Nullable
    Class<?> getScriptedObjectType(ScriptSource scriptSource) throws ScriptCompilationException, IOException;

    boolean requiresScriptedObjectRefresh(ScriptSource scriptSource);
}
