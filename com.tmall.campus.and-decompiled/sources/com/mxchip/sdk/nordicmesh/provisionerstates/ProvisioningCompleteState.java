package com.mxchip.sdk.nordicmesh.provisionerstates;

import androidx.annotation.RestrictTo;
import com.mxchip.sdk.nordicmesh.provisionerstates.ProvisioningState;

/* JADX INFO: loaded from: classes6.dex */
public class ProvisioningCompleteState extends ProvisioningState {
    public final UnprovisionedMeshNode node;

    @Override // com.mxchip.sdk.nordicmesh.provisionerstates.ProvisioningState
    public void executeSend() {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public ProvisioningCompleteState(UnprovisionedMeshNode unprovisionedMeshNode) {
        this.node = unprovisionedMeshNode;
        unprovisionedMeshNode.setAsProvisioned();
        unprovisionedMeshNode.setProvisionedTime(System.currentTimeMillis());
    }

    @Override // com.mxchip.sdk.nordicmesh.provisionerstates.ProvisioningState
    public ProvisioningState.State getState() {
        return ProvisioningState.State.PROVISIONING_COMPLETE;
    }
}
