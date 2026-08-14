package com.mxchip.sdk.nordicmesh;

import com.mxchip.sdk.nordicmesh.provisionerstates.UnprovisionedMeshNode;

/* JADX INFO: loaded from: classes6.dex */
public interface MeshManagerCallbacks {
    int getMtu(String str);

    void ivIndexChanged(int i);

    void onMeshPduCreated(String str, byte[] bArr);

    void onNetworkLoaded(MeshNetwork meshNetwork);

    void sendProvisioningPdu(UnprovisionedMeshNode unprovisionedMeshNode, byte[] bArr);
}
