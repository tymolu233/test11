package org.springframework.core.p008io.buffer;

import java.nio.ByteBuffer;
import java.util.List;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-core-5.3.23.jar:org/springframework/core/io/buffer/DataBufferFactory.class */
public interface DataBufferFactory {
    DataBuffer allocateBuffer();

    DataBuffer allocateBuffer(int initialCapacity);

    DataBuffer wrap(ByteBuffer byteBuffer);

    DataBuffer wrap(byte[] bytes);

    DataBuffer join(List<? extends DataBuffer> dataBuffers);
}
