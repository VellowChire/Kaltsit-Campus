package com.mxchip.sdk.nordicmesh.transport;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mxchip.sdk.nordicmesh.ApplicationKey;

/* JADX INFO: loaded from: classes6.dex */
public class VendorModelMessageUnacked extends ApplicationMessage {
    @Override // com.mxchip.sdk.nordicmesh.transport.ApplicationMessage
    public /* bridge */ /* synthetic */ void assembleMessageParameters() {
        super.assembleMessageParameters();
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.ApplicationMessage, com.mxchip.sdk.nordicmesh.transport.MeshMessage
    public /* bridge */ /* synthetic */ int getOpCode() {
        return super.getOpCode();
    }

    public VendorModelMessageUnacked(@NonNull ApplicationKey applicationKey, int i, int i2, int i3, @Nullable byte[] bArr) {
        super(applicationKey, i, i2, i3, bArr);
    }
}
