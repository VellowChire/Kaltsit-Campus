package com.mxchip.sdk.nordicmesh.transport;

import androidx.annotation.NonNull;
import com.mxchip.sdk.nordicmesh.utils.MeshParserUtils;

/* JADX INFO: loaded from: classes6.dex */
public class ConfigLowPowerNodePollTimeoutStatus extends ConfigStatusMessage {
    public int address;
    public int pollTimeout;

    @Override // com.mxchip.sdk.nordicmesh.transport.MeshMessage
    public int getOpCode() {
        return 32814;
    }

    public ConfigLowPowerNodePollTimeoutStatus(@NonNull AccessMessage accessMessage) {
        super(accessMessage);
        this.mParameters = accessMessage.getParameters();
        parseStatusParameters();
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.ConfigStatusMessage
    public void parseStatusParameters() {
        byte[] bArr = this.mParameters;
        this.address = MeshParserUtils.unsignedBytesToInt(bArr[0], bArr[1]);
        byte[] bArr2 = this.mParameters;
        this.pollTimeout = MeshParserUtils.convert24BitsToInt(new byte[]{bArr2[2], bArr2[3], bArr2[4]});
    }
}
