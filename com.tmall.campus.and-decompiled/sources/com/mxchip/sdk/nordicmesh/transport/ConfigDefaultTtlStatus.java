package com.mxchip.sdk.nordicmesh.transport;

import androidx.annotation.NonNull;
import com.mxchip.sdk.nordicmesh.utils.MeshParserUtils;

/* JADX INFO: loaded from: classes6.dex */
public class ConfigDefaultTtlStatus extends ConfigStatusMessage {
    public int mTtl;

    @Override // com.mxchip.sdk.nordicmesh.transport.MeshMessage
    public int getOpCode() {
        return 32782;
    }

    public ConfigDefaultTtlStatus(@NonNull AccessMessage accessMessage) {
        super(accessMessage);
        this.mParameters = accessMessage.getParameters();
        parseStatusParameters();
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.ConfigStatusMessage
    public void parseStatusParameters() {
        this.mTtl = MeshParserUtils.unsignedByteToInt(this.mParameters[0]);
    }

    public int getTtl() {
        return this.mTtl;
    }
}
