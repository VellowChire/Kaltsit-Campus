package com.mxchip.sdk.nordicmesh.transport;

import androidx.annotation.NonNull;
import com.mxchip.sdk.nordicmesh.utils.MeshParserUtils;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes6.dex */
public class ConfigNodeIdentityStatus extends ConfigStatusMessage {
    public int netKeyIndex;
    public int nodeIdentityState;

    @Override // com.mxchip.sdk.nordicmesh.transport.MeshMessage
    public int getOpCode() {
        return 32779;
    }

    public ConfigNodeIdentityStatus(@NonNull AccessMessage accessMessage) {
        super(accessMessage);
        this.mParameters = accessMessage.getParameters();
        parseStatusParameters();
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.ConfigStatusMessage
    public void parseStatusParameters() {
        byte[] bArr = this.mParameters;
        this.mStatusCode = bArr[0];
        this.netKeyIndex = ByteBuffer.wrap(new byte[]{(byte) (bArr[2] & 15), bArr[1]}).order(ByteOrder.BIG_ENDIAN).getShort();
        this.nodeIdentityState = MeshParserUtils.unsignedByteToInt(this.mParameters[3]);
    }

    public int getNodeIdentityState() {
        return this.nodeIdentityState;
    }
}
