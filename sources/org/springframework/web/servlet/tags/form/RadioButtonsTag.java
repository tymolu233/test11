package org.springframework.web.servlet.tags.form;

import org.thymeleaf.spring5.processor.SpringInputRadioFieldTagProcessor;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-webmvc-5.3.23.jar:org/springframework/web/servlet/tags/form/RadioButtonsTag.class */
public class RadioButtonsTag extends AbstractMultiCheckedElementTag {
    @Override // org.springframework.web.servlet.tags.form.AbstractCheckedElementTag
    protected String getInputType() {
        return SpringInputRadioFieldTagProcessor.RADIO_INPUT_TYPE_ATTR_VALUE;
    }
}
