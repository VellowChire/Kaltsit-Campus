package com.mxchip.sdk.nordicmesh.transport;

import androidx.annotation.NonNull;
import com.mxchip.sdk.nordicmesh.ApplicationKey;
import com.mxchip.sdk.nordicmesh.NetworkKey;
import com.mxchip.sdk.nordicmesh.logger.MeshLogger;
import com.mxchip.sdk.nordicmesh.utils.MeshParserUtils;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes6.dex */
public class ConfigAppKeyAdd extends ConfigMessage {
    public final ApplicationKey mAppKey;
    public final NetworkKey mNetKey;

    @Override // com.mxchip.sdk.nordicmesh.transport.MeshMessage
    public int getOpCode() {
        return 0;
    }

    public ConfigAppKeyAdd(@NonNull NetworkKey networkKey, @NonNull ApplicationKey applicationKey) throws IllegalArgumentException {
        if (networkKey.getKey().length != 16) {
            throw new IllegalArgumentException("Network key must be 16 bytes");
        }
        if (applicationKey.getKey().length != 16) {
            throw new IllegalArgumentException("App key must be 16 bytes");
        }
        this.mNetKey = networkKey;
        this.mAppKey = applicationKey;
        assembleMessageParameters();
    }

    public void assembleMessageParameters() {
        MeshLogger.debug("ConfigAppKeyAdd", "NetKeyIndex: " + this.mNetKey.getKeyIndex());
        MeshLogger.debug("ConfigAppKeyAdd", "AppKeyIndex: " + this.mAppKey.getKeyIndex());
        byte[] bArrAddKeyIndexPadding = MeshParserUtils.addKeyIndexPadding(Integer.valueOf(this.mNetKey.getKeyIndex()));
        byte[] bArrAddKeyIndexPadding2 = MeshParserUtils.addKeyIndexPadding(Integer.valueOf(this.mAppKey.getKeyIndex()));
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(19).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.put(bArrAddKeyIndexPadding[1]);
        byteBufferOrder.put((byte) ((bArrAddKeyIndexPadding[0] & 15) | ((bArrAddKeyIndexPadding2[1] & 255) << 4)));
        byteBufferOrder.put((byte) (((bArrAddKeyIndexPadding2[0] & 255) << 4) | ((bArrAddKeyIndexPadding2[1] & 255) >> 4)));
        byteBufferOrder.put(this.mAppKey.getKey());
        this.mParameters = byteBufferOrder.array();
    }
}
