package com.mxchip.sdk.nordicmesh;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import com.mxchip.sdk.nordicmesh.provisionerstates.UnprovisionedMeshNode;
import com.mxchip.sdk.nordicmesh.transport.MeshMessage;
import com.mxchip.sdk.nordicmesh.transport.ProvisionedMeshNode;
import com.mxchip.sdk.nordicmesh.utils.ProxyFilter;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public interface InternalTransportCallbacks {
    void addGroup(Group group);

    List<ApplicationKey> getApplicationKeys(int i);

    MeshNetwork getMeshNetwork();

    ProvisionedMeshNode getNode(int i);

    ProxyFilter getProxyFilter();

    void onMeshNodeReset(ProvisionedMeshNode provisionedMeshNode);

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    void onMeshPduCreated(int i, byte[] bArr);

    void sendProvisioningPdu(UnprovisionedMeshNode unprovisionedMeshNode, byte[] bArr);

    void setProxyFilter(@NonNull ProxyFilter proxyFilter);

    void updateMeshNetwork(MeshMessage meshMessage);
}
