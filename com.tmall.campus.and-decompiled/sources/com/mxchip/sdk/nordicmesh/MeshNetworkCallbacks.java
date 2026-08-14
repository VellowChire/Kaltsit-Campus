package com.mxchip.sdk.nordicmesh;

import androidx.annotation.NonNull;
import com.mxchip.sdk.nordicmesh.transport.ProvisionedMeshNode;

/* JADX INFO: loaded from: classes6.dex */
public interface MeshNetworkCallbacks {
    void onMeshNetworkUpdated();

    void onNodeDeleted(@NonNull ProvisionedMeshNode provisionedMeshNode);
}
