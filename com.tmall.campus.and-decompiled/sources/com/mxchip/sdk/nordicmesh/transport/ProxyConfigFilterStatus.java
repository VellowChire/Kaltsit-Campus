package com.mxchip.sdk.nordicmesh.transport;

import androidx.annotation.NonNull;
import com.mxchip.sdk.nordicmesh.logger.MeshLogger;
import com.mxchip.sdk.nordicmesh.utils.MeshParserUtils;
import com.mxchip.sdk.nordicmesh.utils.ProxyFilterType;

/* JADX INFO: loaded from: classes6.dex */
public class ProxyConfigFilterStatus extends ProxyConfigStatusMessage {
    public int mAddressListSize;
    public ProxyFilterType mFilterType;

    @Override // com.mxchip.sdk.nordicmesh.transport.MeshMessage
    public int getOpCode() {
        return 3;
    }

    public ProxyConfigFilterStatus(@NonNull ControlMessage controlMessage) {
        super(controlMessage);
        this.mParameters = controlMessage.getParameters();
        parseStatusParameters();
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.MeshMessage
    public byte[] getParameters() {
        return this.mParameters;
    }

    public void parseStatusParameters() {
        this.mFilterType = new ProxyFilterType(MeshParserUtils.unsignedByteToInt(this.mParameters[0]));
        byte[] bArr = this.mParameters;
        this.mAddressListSize = MeshParserUtils.unsignedBytesToInt(bArr[2], bArr[1]);
        MeshLogger.debug("ProxyConfigFilterStatus", "Filter type: " + this.mFilterType.getFilterTypeName());
        MeshLogger.debug("ProxyConfigFilterStatus", "Filter size: " + this.mAddressListSize);
    }

    public ProxyFilterType getFilterType() {
        return this.mFilterType;
    }
}
