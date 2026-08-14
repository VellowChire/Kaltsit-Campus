package com.mxchip.sdk.nordicmesh.provisionerstates;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import com.mxchip.sdk.nordicmesh.InternalTransportCallbacks;
import com.mxchip.sdk.nordicmesh.MeshProvisioningStatusCallbacks;
import com.mxchip.sdk.nordicmesh.provisionerstates.ProvisioningState;

/* JADX INFO: loaded from: classes6.dex */
public class ProvisioningInputCompleteState extends ProvisioningState {
    public final MeshProvisioningStatusCallbacks mMeshProvisioningStatusCallbacks;
    public final UnprovisionedMeshNode mNode;

    @Override // com.mxchip.sdk.nordicmesh.provisionerstates.ProvisioningState
    public void executeSend() {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public ProvisioningInputCompleteState(@NonNull UnprovisionedMeshNode unprovisionedMeshNode, @NonNull InternalTransportCallbacks internalTransportCallbacks, @NonNull MeshProvisioningStatusCallbacks meshProvisioningStatusCallbacks) {
        this.mNode = unprovisionedMeshNode;
        this.mMeshProvisioningStatusCallbacks = meshProvisioningStatusCallbacks;
    }

    @Override // com.mxchip.sdk.nordicmesh.provisionerstates.ProvisioningState
    public ProvisioningState.State getState() {
        return ProvisioningState.State.PROVISIONING_INPUT_COMPLETE;
    }

    public boolean parseData(@NonNull byte[] bArr) {
        if (bArr.length != 2 || bArr[0] != 3 || bArr[1] != 4) {
            return false;
        }
        this.mMeshProvisioningStatusCallbacks.onProvisioningStateChanged(this.mNode, ProvisioningState.States.PROVISIONING_INPUT_COMPLETE, null);
        return true;
    }
}
