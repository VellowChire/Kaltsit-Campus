package com.mxchip.sdk.nordicmesh.transport;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mxchip.sdk.nordicmesh.InternalTransportCallbacks;
import com.mxchip.sdk.nordicmesh.MeshStatusCallbacks;
import com.mxchip.sdk.nordicmesh.logger.MeshLogger;
import java.util.UUID;

/* JADX INFO: loaded from: classes6.dex */
public class VendorModelMessageUnackedState extends ApplicationMessageState {
    public VendorModelMessageUnackedState(int i, int i2, @NonNull VendorModelMessageUnacked vendorModelMessageUnacked, @NonNull MeshTransport meshTransport, @NonNull InternalMeshMsgHandlerCallbacks internalMeshMsgHandlerCallbacks, @NonNull InternalTransportCallbacks internalTransportCallbacks, @NonNull MeshStatusCallbacks meshStatusCallbacks) throws IllegalArgumentException {
        this(i, i2, null, vendorModelMessageUnacked, meshTransport, internalMeshMsgHandlerCallbacks, internalTransportCallbacks, meshStatusCallbacks);
    }

    public VendorModelMessageUnackedState(int i, int i2, @Nullable UUID uuid, @NonNull VendorModelMessageUnacked vendorModelMessageUnacked, @NonNull MeshTransport meshTransport, @NonNull InternalMeshMsgHandlerCallbacks internalMeshMsgHandlerCallbacks, @NonNull InternalTransportCallbacks internalTransportCallbacks, @NonNull MeshStatusCallbacks meshStatusCallbacks) throws IllegalArgumentException {
        super(i, i2, vendorModelMessageUnacked, meshTransport, internalMeshMsgHandlerCallbacks, internalTransportCallbacks, meshStatusCallbacks);
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.ApplicationMessageState
    public final void createAccessMessage() {
        AccessMessage accessMessageCreateMeshMessage = this.mMeshTransport.createMeshMessage(this.mSrc, this.mDst, this.mLabel, this.mMeshMessage);
        this.message = accessMessageCreateMeshMessage;
        this.mMeshMessage.setMessage(accessMessageCreateMeshMessage);
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.MeshMessageState
    public void executeSend() {
        MeshLogger.debug("VendorModelMessageUnackedState", "Sending acknowledged vendor model message");
        super.executeSend();
    }
}
