package com.mxchip.sdk.nordicmesh.transport;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mxchip.sdk.nordicmesh.InternalTransportCallbacks;
import com.mxchip.sdk.nordicmesh.MeshStatusCallbacks;
import com.mxchip.sdk.nordicmesh.utils.MeshAddress;
import java.util.UUID;

/* JADX INFO: loaded from: classes6.dex */
public class ApplicationMessageState extends MeshMessageState {
    public UUID mLabel;

    public ApplicationMessageState(int i, int i2, @NonNull MeshMessage meshMessage, @NonNull MeshTransport meshTransport, @NonNull InternalMeshMsgHandlerCallbacks internalMeshMsgHandlerCallbacks, @NonNull InternalTransportCallbacks internalTransportCallbacks, @NonNull MeshStatusCallbacks meshStatusCallbacks) throws IllegalArgumentException {
        this(i, i2, null, meshMessage, meshTransport, internalMeshMsgHandlerCallbacks, internalTransportCallbacks, meshStatusCallbacks);
    }

    public ApplicationMessageState(int i, int i2, @Nullable UUID uuid, @NonNull MeshMessage meshMessage, @NonNull MeshTransport meshTransport, @NonNull InternalMeshMsgHandlerCallbacks internalMeshMsgHandlerCallbacks, @NonNull InternalTransportCallbacks internalTransportCallbacks, @NonNull MeshStatusCallbacks meshStatusCallbacks) throws IllegalArgumentException {
        super(meshMessage, meshTransport, internalMeshMsgHandlerCallbacks, internalTransportCallbacks, meshStatusCallbacks);
        this.mSrc = i;
        if (!MeshAddress.isAddressInRange(i)) {
            throw new IllegalArgumentException("Invalid address, a source address must be a valid 16-bit value!");
        }
        this.mDst = i2;
        if (!MeshAddress.isAddressInRange(i2)) {
            throw new IllegalArgumentException("Invalid address, a destination address must be a valid 16-bit value");
        }
        this.mLabel = uuid;
        createAccessMessage();
    }

    public void createAccessMessage() {
        AccessMessage accessMessageCreateMeshMessage = this.mMeshTransport.createMeshMessage(this.mSrc, this.mDst, this.mLabel, this.mMeshMessage);
        this.message = accessMessageCreateMeshMessage;
        this.mMeshMessage.setMessage(accessMessageCreateMeshMessage);
    }
}
