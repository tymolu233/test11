package org.springframework.boot.autoconfigure.amqp;

import java.util.List;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.boot.autoconfigure.amqp.RabbitProperties;
import org.springframework.boot.autoconfigure.amqp.RabbitRetryTemplateCustomizer;
import org.springframework.boot.context.properties.PropertyMapper;
import org.springframework.util.Assert;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-autoconfigure-2.6.13.jar:org/springframework/boot/autoconfigure/amqp/RabbitTemplateConfigurer.class */
public class RabbitTemplateConfigurer {
    private MessageConverter messageConverter;
    private List<RabbitRetryTemplateCustomizer> retryTemplateCustomizers;
    private RabbitProperties rabbitProperties;

    @Deprecated
    public RabbitTemplateConfigurer() {
    }

    public RabbitTemplateConfigurer(RabbitProperties rabbitProperties) {
        Assert.notNull(rabbitProperties, "RabbitProperties must not be null");
        this.rabbitProperties = rabbitProperties;
    }

    public void setMessageConverter(MessageConverter messageConverter) {
        this.messageConverter = messageConverter;
    }

    public void setRetryTemplateCustomizers(List<RabbitRetryTemplateCustomizer> retryTemplateCustomizers) {
        this.retryTemplateCustomizers = retryTemplateCustomizers;
    }

    @Deprecated
    protected void setRabbitProperties(RabbitProperties rabbitProperties) {
        this.rabbitProperties = rabbitProperties;
    }

    protected final RabbitProperties getRabbitProperties() {
        return this.rabbitProperties;
    }

    public void configure(RabbitTemplate template, ConnectionFactory connectionFactory) {
        PropertyMapper map = PropertyMapper.get();
        template.setConnectionFactory(connectionFactory);
        if (this.messageConverter != null) {
            template.setMessageConverter(this.messageConverter);
        }
        template.setMandatory(determineMandatoryFlag());
        RabbitProperties.Template templateProperties = this.rabbitProperties.getTemplate();
        if (templateProperties.getRetry().isEnabled()) {
            template.setRetryTemplate(new RetryTemplateFactory(this.retryTemplateCustomizers).createRetryTemplate(templateProperties.getRetry(), RabbitRetryTemplateCustomizer.Target.SENDER));
        }
        templateProperties.getClass();
        PropertyMapper.Source sourceM46as = map.from(templateProperties::getReceiveTimeout).whenNonNull().m46as((v0) -> {
            return v0.toMillis();
        });
        template.getClass();
        sourceM46as.m47to((v1) -> {
            r1.setReceiveTimeout(v1);
        });
        templateProperties.getClass();
        PropertyMapper.Source sourceM46as2 = map.from(templateProperties::getReplyTimeout).whenNonNull().m46as((v0) -> {
            return v0.toMillis();
        });
        template.getClass();
        sourceM46as2.m47to((v1) -> {
            r1.setReplyTimeout(v1);
        });
        templateProperties.getClass();
        PropertyMapper.Source sourceFrom = map.from(templateProperties::getExchange);
        template.getClass();
        sourceFrom.m47to(template::setExchange);
        templateProperties.getClass();
        PropertyMapper.Source sourceFrom2 = map.from(templateProperties::getRoutingKey);
        template.getClass();
        sourceFrom2.m47to(template::setRoutingKey);
        templateProperties.getClass();
        PropertyMapper.Source sourceWhenNonNull = map.from(templateProperties::getDefaultReceiveQueue).whenNonNull();
        template.getClass();
        sourceWhenNonNull.m47to(template::setDefaultReceiveQueue);
    }

    private boolean determineMandatoryFlag() {
        Boolean mandatory = this.rabbitProperties.getTemplate().getMandatory();
        return mandatory != null ? mandatory.booleanValue() : this.rabbitProperties.isPublisherReturns();
    }
}
