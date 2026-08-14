package com.mxchip.sdk.nordicmesh;

import androidx.annotation.NonNull;
import com.mxchip.sdk.nordicmesh.transport.MeshMessage;

/* JADX INFO: loaded from: classes6.dex */
public interface MeshStatusCallbacks {
    void onMeshMessageReceived(int i, @NonNull MeshMessage meshMessage);
}
