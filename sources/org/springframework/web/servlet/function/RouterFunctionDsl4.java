package org.springframework.web.servlet.function;

import java.util.function.BiFunction;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;

/* compiled from: RouterFunctionDsl.kt */
@Metadata(mv = {1, 1, 18}, bv = {1, 0, 3}, k = 3)
/* renamed from: org.springframework.web.servlet.function.RouterFunctionDslKt$sam$java_util_function_BiFunction$0, reason: use source file name */
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-webmvc-5.3.23.jar:org/springframework/web/servlet/function/RouterFunctionDslKt$sam$java_util_function_BiFunction$0.class */
final class RouterFunctionDsl4 implements BiFunction {
    private final /* synthetic */ Function2 function;

    RouterFunctionDsl4(Function2 function2) {
        this.function = function2;
    }

    @Override // java.util.function.BiFunction
    public final /* synthetic */ Object apply(Object p0, Object p1) {
        return this.function.invoke(p0, p1);
    }
}
