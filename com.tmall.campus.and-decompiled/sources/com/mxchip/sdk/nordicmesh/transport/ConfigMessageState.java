package com.mxchip.sdk.nordicmesh.transport;

import androidx.annotation.NonNull;
import com.mxchip.sdk.nordicmesh.InternalTransportCallbacks;
import com.mxchip.sdk.nordicmesh.MeshStatusCallbacks;

/* JADX INFO: loaded from: classes6.dex */
public class ConfigMessageState extends MeshMessageState {
    public final byte[] mDeviceKey;

    public ConfigMessageState(int i, int i2, @NonNull byte[] bArr, @NonNull MeshMessage meshMessage, @NonNull MeshTransport meshTransport, @NonNull InternalMeshMsgHandlerCallbacks internalMeshMsgHandlerCallbacks, @NonNull InternalTransportCallbacks internalTransportCallbacks, @NonNull MeshStatusCallbacks meshStatusCallbacks) {
        super(meshMessage, meshTransport, internalMeshMsgHandlerCallbacks, internalTransportCallbacks, meshStatusCallbacks);
        this.mSrc = i;
        this.mDst = i2;
        this.mDeviceKey = bArr;
        createAccessMessage();
    }

    private void createAccessMessage() throws IllegalArgumentException {
        ConfigMessage configMessage = (ConfigMessage) this.mMeshMessage;
        AccessMessage accessMessageCreateMeshMessage = this.mMeshTransport.createMeshMessage(this.mSrc, this.mDst, configMessage.messageTtl, this.mDeviceKey, configMessage.getAkf(), configMessage.getAid(), configMessage.getAszmic(), configMessage.getOpCode(), configMessage.getParameters());
        this.message = accessMessageCreateMeshMessage;
        configMessage.setMessage(accessMessageCreateMeshMessage);
    }
}
