package org.apache.shiro.crypto;

import org.apache.shiro.util.StringUtils;

/* JADX WARN: Classes with same name are omitted:
  DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/crypto/DefaultBlockCipherService.class
 */
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-crypto-cipher-1.13.0.jar:org/apache/shiro/crypto/DefaultBlockCipherService.class */
public class DefaultBlockCipherService extends AbstractSymmetricCipherService {
    private static final int DEFAULT_BLOCK_SIZE = 0;
    private static final String TRANSFORMATION_STRING_DELIMITER = "/";
    private static final int DEFAULT_STREAMING_BLOCK_SIZE = 8;
    private String modeName;
    private int blockSize;
    private String paddingSchemeName;
    private String streamingModeName;
    private int streamingBlockSize;
    private String streamingPaddingSchemeName;
    private String transformationString;
    private String streamingTransformationString;

    public DefaultBlockCipherService(String algorithmName) {
        super(algorithmName);
        this.modeName = OperationMode.CBC.name();
        this.paddingSchemeName = PaddingScheme.PKCS5.getTransformationName();
        this.blockSize = 0;
        this.streamingModeName = OperationMode.CBC.name();
        this.streamingPaddingSchemeName = PaddingScheme.PKCS5.getTransformationName();
        this.streamingBlockSize = 8;
    }

    public String getModeName() {
        return this.modeName;
    }

    public void setModeName(String modeName) {
        this.modeName = modeName;
        this.transformationString = null;
    }

    public void setMode(OperationMode mode) {
        setModeName(mode.name());
    }

    public String getPaddingSchemeName() {
        return this.paddingSchemeName;
    }

    public void setPaddingSchemeName(String paddingSchemeName) {
        this.paddingSchemeName = paddingSchemeName;
        this.transformationString = null;
    }

    public void setPaddingScheme(PaddingScheme paddingScheme) {
        setPaddingSchemeName(paddingScheme.getTransformationName());
    }

    public int getBlockSize() {
        return this.blockSize;
    }

    public void setBlockSize(int blockSize) {
        this.blockSize = Math.max(0, blockSize);
        this.transformationString = null;
    }

    public String getStreamingModeName() {
        return this.streamingModeName;
    }

    private boolean isModeStreamingCompatible(String modeName) {
        return (modeName == null || modeName.equalsIgnoreCase(OperationMode.ECB.name()) || modeName.equalsIgnoreCase(OperationMode.NONE.name())) ? false : true;
    }

    public void setStreamingModeName(String streamingModeName) {
        if (!isModeStreamingCompatible(streamingModeName)) {
            String msg = "mode [" + streamingModeName + "] is not a valid operation mode for block cipher streaming.";
            throw new IllegalArgumentException(msg);
        }
        this.streamingModeName = streamingModeName;
        this.streamingTransformationString = null;
    }

    public void setStreamingMode(OperationMode mode) {
        setStreamingModeName(mode.name());
    }

    public String getStreamingPaddingSchemeName() {
        return this.streamingPaddingSchemeName;
    }

    public void setStreamingPaddingSchemeName(String streamingPaddingSchemeName) {
        this.streamingPaddingSchemeName = streamingPaddingSchemeName;
        this.streamingTransformationString = null;
    }

    public void setStreamingPaddingScheme(PaddingScheme scheme) {
        setStreamingPaddingSchemeName(scheme.getTransformationName());
    }

    public int getStreamingBlockSize() {
        return this.streamingBlockSize;
    }

    public void setStreamingBlockSize(int streamingBlockSize) {
        this.streamingBlockSize = Math.max(0, streamingBlockSize);
        this.streamingTransformationString = null;
    }

    @Override // org.apache.shiro.crypto.JcaCipherService
    protected String getTransformationString(boolean streaming) {
        if (streaming) {
            if (this.streamingTransformationString == null) {
                this.streamingTransformationString = buildStreamingTransformationString();
            }
            return this.streamingTransformationString;
        }
        if (this.transformationString == null) {
            this.transformationString = buildTransformationString();
        }
        return this.transformationString;
    }

    private String buildTransformationString() {
        return buildTransformationString(getModeName(), getPaddingSchemeName(), getBlockSize());
    }

    private String buildStreamingTransformationString() {
        return buildTransformationString(getStreamingModeName(), getStreamingPaddingSchemeName(), 0);
    }

    private String buildTransformationString(String modeName, String paddingSchemeName, int blockSize) {
        StringBuilder sb = new StringBuilder(getAlgorithmName());
        if (StringUtils.hasText(modeName)) {
            sb.append("/").append(modeName);
        }
        if (blockSize > 0) {
            sb.append(blockSize);
        }
        if (StringUtils.hasText(paddingSchemeName)) {
            sb.append("/").append(paddingSchemeName);
        }
        return sb.toString();
    }

    private boolean isModeInitializationVectorCompatible(String modeName) {
        return (modeName == null || modeName.equalsIgnoreCase(OperationMode.ECB.name()) || modeName.equalsIgnoreCase(OperationMode.NONE.name())) ? false : true;
    }

    @Override // org.apache.shiro.crypto.JcaCipherService
    protected boolean isGenerateInitializationVectors(boolean streaming) {
        return streaming || (super.isGenerateInitializationVectors() && isModeInitializationVectorCompatible(getModeName()));
    }

    @Override // org.apache.shiro.crypto.JcaCipherService
    protected byte[] generateInitializationVector(boolean streaming) {
        if (streaming) {
            String streamingModeName = getStreamingModeName();
            if (!isModeInitializationVectorCompatible(streamingModeName)) {
                String msg = "streamingMode attribute value [" + streamingModeName + "] does not support Initialization Vectors.  Ensure the streamingMode value represents an operation mode that is compatible with initialization vectors.";
                throw new IllegalStateException(msg);
            }
        } else {
            String modeName = getModeName();
            if (!isModeInitializationVectorCompatible(modeName)) {
                String msg2 = "mode attribute value [" + modeName + "] does not support Initialization Vectors.  Ensure the mode value represents an operation mode that is compatible with initialization vectors.";
                throw new IllegalStateException(msg2);
            }
        }
        return super.generateInitializationVector(streaming);
    }
}
