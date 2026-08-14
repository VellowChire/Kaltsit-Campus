package com.mxchip.sdk.nordicmesh.transport;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ConfigMessage extends MeshMessage {
    @Override // com.mxchip.sdk.nordicmesh.transport.MeshMessage
    public final int getAid() {
        return 0;
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.MeshMessage
    public final int getAkf() {
        return 0;
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.MeshMessage
    public final byte[] getParameters() {
        return this.mParameters;
    }
}
