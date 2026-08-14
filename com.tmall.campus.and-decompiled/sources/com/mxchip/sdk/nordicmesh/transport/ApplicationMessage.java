package com.mxchip.sdk.nordicmesh.transport;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mxchip.sdk.nordicmesh.ApplicationKey;
import com.mxchip.sdk.nordicmesh.utils.SecureUtils;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ApplicationMessage extends MeshMessage {
    public byte mAid;
    public final ApplicationKey mAppKey;
    public final int mCompanyIdentifier;
    public final int mModelIdentifier;
    public final int mOpCode;

    @Override // com.mxchip.sdk.nordicmesh.transport.MeshMessage
    public final int getAkf() {
        return 1;
    }

    public ApplicationMessage(@NonNull ApplicationKey applicationKey, int i, int i2, int i3, @Nullable byte[] bArr) {
        this.mAppKey = applicationKey;
        this.mModelIdentifier = i;
        this.mCompanyIdentifier = i2;
        this.mOpCode = i3;
        this.mParameters = bArr;
        assembleMessageParameters();
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.MeshMessage
    public final int getAid() {
        return this.mAid;
    }

    public final ApplicationKey getAppKey() {
        return this.mAppKey;
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.MeshMessage
    public final byte[] getParameters() {
        return this.mParameters;
    }

    public void assembleMessageParameters() {
        this.mAid = SecureUtils.calculateK4(this.mAppKey.getKey());
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.MeshMessage
    public int getOpCode() {
        return this.mOpCode;
    }

    public final int getCompanyIdentifier() {
        return this.mCompanyIdentifier;
    }
}
