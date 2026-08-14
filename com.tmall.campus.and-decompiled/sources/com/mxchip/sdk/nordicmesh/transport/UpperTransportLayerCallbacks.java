package com.mxchip.sdk.nordicmesh.transport;

import androidx.annotation.Nullable;
import com.mxchip.sdk.nordicmesh.ApplicationKey;
import com.mxchip.sdk.nordicmesh.Group;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public interface UpperTransportLayerCallbacks {
    @Nullable
    List<Group> gerVirtualGroups();

    List<ApplicationKey> getApplicationKeys(int i);

    byte[] getIvIndex();

    ProvisionedMeshNode getNode(int i);
}
