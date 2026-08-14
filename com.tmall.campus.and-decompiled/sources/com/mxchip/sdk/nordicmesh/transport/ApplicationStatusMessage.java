package com.mxchip.sdk.nordicmesh.transport;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ApplicationStatusMessage extends MeshMessage {
    @Override // com.mxchip.sdk.nordicmesh.transport.MeshMessage
    public final int getAkf() {
        return 1;
    }

    public abstract void parseStatusParameters();

    public ApplicationStatusMessage(@NonNull AccessMessage accessMessage) {
        this.mMessage = accessMessage;
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.MeshMessage
    public final int getAid() {
        return this.mMessage.getAid();
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.MeshMessage
    public final byte[] getParameters() {
        return this.mParameters;
    }

    public int getSrcAddress() {
        return this.mMessage.getSrc();
    }
}
