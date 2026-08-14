package com.mxchip.sdk.nordicmesh.provisionerstates;

import androidx.annotation.RestrictTo;
import com.mxchip.sdk.nordicmesh.InternalTransportCallbacks;
import com.mxchip.sdk.nordicmesh.MeshProvisioningStatusCallbacks;
import com.mxchip.sdk.nordicmesh.provisionerstates.ProvisioningState;

/* JADX INFO: loaded from: classes6.dex */
public class ProvisioningInviteState extends ProvisioningState {
    public final String TAG = ProvisioningInviteState.class.getSimpleName();
    public final int attentionTimer;
    public final InternalTransportCallbacks mInternalTransportCallbacks;
    public final MeshProvisioningStatusCallbacks mStatusCallbacks;
    public final UnprovisionedMeshNode node;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public ProvisioningInviteState(UnprovisionedMeshNode unprovisionedMeshNode, int i, InternalTransportCallbacks internalTransportCallbacks, MeshProvisioningStatusCallbacks meshProvisioningStatusCallbacks) {
        this.node = unprovisionedMeshNode;
        this.attentionTimer = i;
        this.mStatusCallbacks = meshProvisioningStatusCallbacks;
        this.mInternalTransportCallbacks = internalTransportCallbacks;
    }

    @Override // com.mxchip.sdk.nordicmesh.provisionerstates.ProvisioningState
    public ProvisioningState.State getState() {
        return ProvisioningState.State.PROVISIONING_INVITE;
    }

    @Override // com.mxchip.sdk.nordicmesh.provisionerstates.ProvisioningState
    public void executeSend() {
        byte[] bArrCreateInvitePDU = createInvitePDU();
        this.node.setProvisioningInvitePdu(bArrCreateInvitePDU);
        this.mStatusCallbacks.onProvisioningStateChanged(this.node, ProvisioningState.States.PROVISIONING_INVITE, bArrCreateInvitePDU);
        this.mInternalTransportCallbacks.sendProvisioningPdu(this.node, bArrCreateInvitePDU);
    }

    public final byte[] createInvitePDU() {
        return new byte[]{3, 0, (byte) this.attentionTimer};
    }
}
