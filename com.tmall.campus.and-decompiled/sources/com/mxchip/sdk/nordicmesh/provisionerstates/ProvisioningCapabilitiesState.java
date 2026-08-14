package com.mxchip.sdk.nordicmesh.provisionerstates;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import com.mxchip.sdk.nordicmesh.MeshProvisioningStatusCallbacks;
import com.mxchip.sdk.nordicmesh.provisionerstates.ProvisioningState;

/* JADX INFO: loaded from: classes6.dex */
public class ProvisioningCapabilitiesState extends ProvisioningState {
    public static final String TAG = ProvisioningInviteState.class.getSimpleName();
    public ProvisioningCapabilities capabilities;
    public final MeshProvisioningStatusCallbacks mCallbacks;
    public final UnprovisionedMeshNode node;

    @Override // com.mxchip.sdk.nordicmesh.provisionerstates.ProvisioningState
    public void executeSend() {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public ProvisioningCapabilitiesState(UnprovisionedMeshNode unprovisionedMeshNode, MeshProvisioningStatusCallbacks meshProvisioningStatusCallbacks) {
        this.mCallbacks = meshProvisioningStatusCallbacks;
        this.node = unprovisionedMeshNode;
    }

    @Override // com.mxchip.sdk.nordicmesh.provisionerstates.ProvisioningState
    public ProvisioningState.State getState() {
        return ProvisioningState.State.PROVISIONING_CAPABILITIES;
    }

    public ProvisioningCapabilities getCapabilities() {
        return this.capabilities;
    }

    public boolean parseData(@NonNull byte[] bArr) {
        boolean provisioningCapabilities = parseProvisioningCapabilities(bArr);
        this.node.setProvisioningCapabilitiesPdu(bArr);
        this.node.setProvisioningCapabilities(this.capabilities);
        this.mCallbacks.onProvisioningStateChanged(this.node, ProvisioningState.States.PROVISIONING_CAPABILITIES, bArr);
        return provisioningCapabilities;
    }

    public final boolean parseProvisioningCapabilities(byte[] bArr) {
        this.capabilities = new ProvisioningCapabilities(bArr);
        return true;
    }
}
