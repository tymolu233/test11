package org.springframework.boot.autoconfigure.netty;

import io.netty.util.NettyRuntime;
import io.netty.util.ResourceLeakDetector;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.netty.NettyProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@EnableConfigurationProperties({NettyProperties.class})
@Configuration(proxyBeanMethods = false)
@ConditionalOnClass({NettyRuntime.class})
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-autoconfigure-2.6.13.jar:org/springframework/boot/autoconfigure/netty/NettyAutoConfiguration.class */
public class NettyAutoConfiguration {
    public NettyAutoConfiguration(NettyProperties properties) {
        if (properties.getLeakDetection() != null) {
            NettyProperties.LeakDetection leakDetection = properties.getLeakDetection();
            ResourceLeakDetector.setLevel(ResourceLeakDetector.Level.valueOf(leakDetection.name()));
        }
    }
}
