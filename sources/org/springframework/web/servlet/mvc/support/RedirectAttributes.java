package org.springframework.web.servlet.mvc.support;

import java.util.Collection;
import java.util.Map;
import org.springframework.lang.Nullable;
import org.springframework.p009ui.Model;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-webmvc-5.3.23.jar:org/springframework/web/servlet/mvc/support/RedirectAttributes.class */
public interface RedirectAttributes extends Model {
    @Override // org.springframework.p009ui.Model
    RedirectAttributes addAttribute(String attributeName, @Nullable Object attributeValue);

    @Override // org.springframework.p009ui.Model
    RedirectAttributes addAttribute(Object attributeValue);

    @Override // org.springframework.p009ui.Model
    RedirectAttributes addAllAttributes(Collection<?> attributeValues);

    @Override // org.springframework.p009ui.Model
    RedirectAttributes mergeAttributes(Map<String, ?> attributes);

    RedirectAttributes addFlashAttribute(String attributeName, @Nullable Object attributeValue);

    RedirectAttributes addFlashAttribute(Object attributeValue);

    Map<String, ?> getFlashAttributes();

    @Override // org.springframework.p009ui.Model
    /* bridge */ /* synthetic */ default Model mergeAttributes(Map attributes) {
        return mergeAttributes((Map<String, ?>) attributes);
    }

    @Override // org.springframework.p009ui.Model
    /* bridge */ /* synthetic */ default Model addAllAttributes(Collection attributeValues) {
        return addAllAttributes((Collection<?>) attributeValues);
    }
}
