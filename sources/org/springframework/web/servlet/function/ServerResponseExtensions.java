package org.springframework.web.servlet.function;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.pdfbox.pdmodel.interactive.measurement.PDNumberFormatDictionary;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.web.servlet.function.ServerResponse;
import org.thymeleaf.standard.processor.StandardRemoveTagProcessor;

/* compiled from: ServerResponseExtensions.kt */
@Metadata(mv = {1, 1, 18}, bv = {1, 0, 3}, k = 2, d1 = {"��\u0014\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010��\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a&\u0010��\u001a\u00020\u0001\"\n\b��\u0010\u0002\u0018\u0001*\u00020\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u0002H\u0002H\u0086\b¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"bodyWithType", "Lorg/springframework/web/servlet/function/ServerResponse;", PDNumberFormatDictionary.FRACTIONAL_DISPLAY_TRUNCATE, "", "Lorg/springframework/web/servlet/function/ServerResponse$BodyBuilder;", StandardRemoveTagProcessor.VALUE_BODY, "(Lorg/springframework/web/servlet/function/ServerResponse$BodyBuilder;Ljava/lang/Object;)Lorg/springframework/web/servlet/function/ServerResponse;", "spring-webmvc"})
/* renamed from: org.springframework.web.servlet.function.ServerResponseExtensionsKt, reason: use source file name */
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-webmvc-5.3.23.jar:org/springframework/web/servlet/function/ServerResponseExtensionsKt.class */
public final class ServerResponseExtensions {
    public static final /* synthetic */ <T> ServerResponse bodyWithType(ServerResponse.BodyBuilder $this$bodyWithType, T t) {
        Intrinsics.checkParameterIsNotNull($this$bodyWithType, "$this$bodyWithType");
        Intrinsics.checkParameterIsNotNull(t, StandardRemoveTagProcessor.VALUE_BODY);
        Intrinsics.needClassReification();
        ServerResponse serverResponseBody = $this$bodyWithType.body(t, new ParameterizedTypeReference<T>() { // from class: org.springframework.web.servlet.function.ServerResponseExtensionsKt.bodyWithType.1
        });
        Intrinsics.checkExpressionValueIsNotNull(serverResponseBody, "body(body, object : Para…zedTypeReference<T>() {})");
        return serverResponseBody;
    }
}
