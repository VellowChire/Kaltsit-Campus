package com.mxchip.sdk.nordicmesh;

import androidx.annotation.Nullable;
import com.mxchip.sdk.nordicmesh.provisionerstates.ProvisioningState;
import com.mxchip.sdk.nordicmesh.provisionerstates.UnprovisionedMeshNode;
import com.mxchip.sdk.nordicmesh.transport.ProvisionedMeshNode;

/* JADX INFO: loaded from: classes6.dex */
public interface MeshProvisioningStatusCallbacks {
    void onProvisioningCompleted(ProvisionedMeshNode provisionedMeshNode, ProvisioningState.States states, byte[] bArr);

    void onProvisioningFailed(String str, ProvisioningState.States states, byte[] bArr);

    void onProvisioningStateChanged(UnprovisionedMeshNode unprovisionedMeshNode, ProvisioningState.States states, @Nullable byte[] bArr);
}
