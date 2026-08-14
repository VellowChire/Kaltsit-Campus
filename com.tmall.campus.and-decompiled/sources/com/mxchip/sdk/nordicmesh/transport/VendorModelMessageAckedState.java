package com.mxchip.sdk.nordicmesh.transport;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mxchip.sdk.nordicmesh.InternalTransportCallbacks;
import com.mxchip.sdk.nordicmesh.MeshStatusCallbacks;
import com.mxchip.sdk.nordicmesh.logger.MeshLogger;
import java.util.UUID;

/* JADX INFO: loaded from: classes6.dex */
public class VendorModelMessageAckedState extends ApplicationMessageState {
    public VendorModelMessageAckedState(int i, int i2, @NonNull VendorModelMessageAcked vendorModelMessageAcked, @NonNull MeshTransport meshTransport, @NonNull InternalMeshMsgHandlerCallbacks internalMeshMsgHandlerCallbacks, @NonNull InternalTransportCallbacks internalTransportCallbacks, @NonNull MeshStatusCallbacks meshStatusCallbacks) throws IllegalArgumentException {
        this(i, i2, null, vendorModelMessageAcked, meshTransport, internalMeshMsgHandlerCallbacks, internalTransportCallbacks, meshStatusCallbacks);
    }

    public VendorModelMessageAckedState(int i, int i2, @Nullable UUID uuid, @NonNull VendorModelMessageAcked vendorModelMessageAcked, @NonNull MeshTransport meshTransport, @NonNull InternalMeshMsgHandlerCallbacks internalMeshMsgHandlerCallbacks, @NonNull InternalTransportCallbacks internalTransportCallbacks, @NonNull MeshStatusCallbacks meshStatusCallbacks) throws IllegalArgumentException {
        super(i, i2, uuid, vendorModelMessageAcked, meshTransport, internalMeshMsgHandlerCallbacks, internalTransportCallbacks, meshStatusCallbacks);
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.ApplicationMessageState
    public final void createAccessMessage() {
        AccessMessage accessMessageCreateMeshMessage = this.mMeshTransport.createMeshMessage(this.mSrc, this.mDst, this.mLabel, this.mMeshMessage);
        this.message = accessMessageCreateMeshMessage;
        this.mMeshMessage.setMessage(accessMessageCreateMeshMessage);
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.MeshMessageState
    public void executeSend() {
        MeshLogger.debug("VendorModelMessageAckedState", "Sending acknowledged vendor model message");
        super.executeSend();
    }
}
