package com.mxchip.sdk.nordicmesh.transport;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ProxyConfigStatusMessage extends MeshMessage {
    @Override // com.mxchip.sdk.nordicmesh.transport.MeshMessage
    public int getAid() {
        return -1;
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.MeshMessage
    public int getAkf() {
        return -1;
    }

    public ProxyConfigStatusMessage(@NonNull ControlMessage controlMessage) {
        this.mMessage = controlMessage;
    }
}
