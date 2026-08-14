package com.mxchip.sdk.nordicmesh.transport;

import com.mxchip.sdk.nordicmesh.NetworkKey;
import com.mxchip.sdk.nordicmesh.Provisioner;

/* JADX INFO: loaded from: classes6.dex */
public interface NetworkLayerCallbacks {
    NetworkKey getNetworkKey(int i);

    NetworkKey getPrimaryNetworkKey();

    Provisioner getProvisioner();
}
