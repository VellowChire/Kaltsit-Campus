package com.mxchip.sdk.nordicmesh.transport;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ProxyConfigMessage extends MeshMessage {
    @Override // com.mxchip.sdk.nordicmesh.transport.MeshMessage
    public int getAid() {
        return -1;
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.MeshMessage
    public int getAkf() {
        return -1;
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.MeshMessage
    public abstract byte[] getParameters();
}
