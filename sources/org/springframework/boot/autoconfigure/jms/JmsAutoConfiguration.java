package org.springframework.boot.autoconfigure.jms;

import javax.jms.ConnectionFactory;
import javax.jms.Message;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnSingleCandidate;
import org.springframework.boot.autoconfigure.jms.JmsProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.context.properties.PropertyMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.jms.core.JmsMessageOperations;
import org.springframework.jms.core.JmsMessagingTemplate;
import org.springframework.jms.core.JmsOperations;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.jms.support.converter.MessageConverter;
import org.springframework.jms.support.destination.DestinationResolver;

@EnableConfigurationProperties({JmsProperties.class})
@Configuration(proxyBeanMethods = false)
@ConditionalOnClass({Message.class, JmsTemplate.class})
@ConditionalOnBean({ConnectionFactory.class})
@Import({JmsAnnotationDrivenConfiguration.class})
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-autoconfigure-2.6.13.jar:org/springframework/boot/autoconfigure/jms/JmsAutoConfiguration.class */
public class JmsAutoConfiguration {

    @Configuration(proxyBeanMethods = false)
    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-autoconfigure-2.6.13.jar:org/springframework/boot/autoconfigure/jms/JmsAutoConfiguration$JmsTemplateConfiguration.class */
    protected static class JmsTemplateConfiguration {
        private final JmsProperties properties;
        private final ObjectProvider<DestinationResolver> destinationResolver;
        private final ObjectProvider<MessageConverter> messageConverter;

        public JmsTemplateConfiguration(JmsProperties properties, ObjectProvider<DestinationResolver> destinationResolver, ObjectProvider<MessageConverter> messageConverter) {
            this.properties = properties;
            this.destinationResolver = destinationResolver;
            this.messageConverter = messageConverter;
        }

        @ConditionalOnMissingBean({JmsOperations.class})
        @Bean
        @ConditionalOnSingleCandidate(ConnectionFactory.class)
        public JmsTemplate jmsTemplate(ConnectionFactory connectionFactory) {
            PropertyMapper map = PropertyMapper.get();
            JmsTemplate template = new JmsTemplate(connectionFactory);
            template.setPubSubDomain(this.properties.isPubSubDomain());
            ObjectProvider<DestinationResolver> objectProvider = this.destinationResolver;
            objectProvider.getClass();
            PropertyMapper.Source sourceWhenNonNull = map.from(objectProvider::getIfUnique).whenNonNull();
            template.getClass();
            sourceWhenNonNull.m47to(template::setDestinationResolver);
            ObjectProvider<MessageConverter> objectProvider2 = this.messageConverter;
            objectProvider2.getClass();
            PropertyMapper.Source sourceWhenNonNull2 = map.from(objectProvider2::getIfUnique).whenNonNull();
            template.getClass();
            sourceWhenNonNull2.m47to(template::setMessageConverter);
            mapTemplateProperties(this.properties.getTemplate(), template);
            return template;
        }

        private void mapTemplateProperties(JmsProperties.Template properties, JmsTemplate template) {
            PropertyMapper map = PropertyMapper.get();
            properties.getClass();
            PropertyMapper.Source sourceWhenNonNull = map.from(properties::getDefaultDestination).whenNonNull();
            template.getClass();
            sourceWhenNonNull.m47to(template::setDefaultDestinationName);
            properties.getClass();
            PropertyMapper.Source sourceM46as = map.from(properties::getDeliveryDelay).whenNonNull().m46as((v0) -> {
                return v0.toMillis();
            });
            template.getClass();
            sourceM46as.m47to((v1) -> {
                r1.setDeliveryDelay(v1);
            });
            properties.getClass();
            PropertyMapper.Source sourceFrom = map.from(properties::determineQosEnabled);
            template.getClass();
            sourceFrom.m47to((v1) -> {
                r1.setExplicitQosEnabled(v1);
            });
            properties.getClass();
            PropertyMapper.Source sourceM46as2 = map.from(properties::getDeliveryMode).whenNonNull().m46as((v0) -> {
                return v0.getValue();
            });
            template.getClass();
            sourceM46as2.m47to((v1) -> {
                r1.setDeliveryMode(v1);
            });
            properties.getClass();
            PropertyMapper.Source sourceWhenNonNull2 = map.from(properties::getPriority).whenNonNull();
            template.getClass();
            sourceWhenNonNull2.m47to((v1) -> {
                r1.setPriority(v1);
            });
            properties.getClass();
            PropertyMapper.Source sourceM46as3 = map.from(properties::getTimeToLive).whenNonNull().m46as((v0) -> {
                return v0.toMillis();
            });
            template.getClass();
            sourceM46as3.m47to((v1) -> {
                r1.setTimeToLive(v1);
            });
            properties.getClass();
            PropertyMapper.Source sourceM46as4 = map.from(properties::getReceiveTimeout).whenNonNull().m46as((v0) -> {
                return v0.toMillis();
            });
            template.getClass();
            sourceM46as4.m47to((v1) -> {
                r1.setReceiveTimeout(v1);
            });
        }
    }

    @Configuration(proxyBeanMethods = false)
    @ConditionalOnClass({JmsMessagingTemplate.class})
    @Import({JmsTemplateConfiguration.class})
    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-autoconfigure-2.6.13.jar:org/springframework/boot/autoconfigure/jms/JmsAutoConfiguration$MessagingTemplateConfiguration.class */
    protected static class MessagingTemplateConfiguration {
        protected MessagingTemplateConfiguration() {
        }

        @ConditionalOnMissingBean({JmsMessageOperations.class})
        @Bean
        @ConditionalOnSingleCandidate(JmsTemplate.class)
        public JmsMessagingTemplate jmsMessagingTemplate(JmsProperties properties, JmsTemplate jmsTemplate) {
            JmsMessagingTemplate messagingTemplate = new JmsMessagingTemplate(jmsTemplate);
            mapTemplateProperties(properties.getTemplate(), messagingTemplate);
            return messagingTemplate;
        }

        private void mapTemplateProperties(JmsProperties.Template properties, JmsMessagingTemplate messagingTemplate) {
            PropertyMapper map = PropertyMapper.get().alwaysApplyingWhenNonNull();
            properties.getClass();
            PropertyMapper.Source sourceFrom = map.from(properties::getDefaultDestination);
            messagingTemplate.getClass();
            sourceFrom.m47to(messagingTemplate::setDefaultDestinationName);
        }
    }
}
