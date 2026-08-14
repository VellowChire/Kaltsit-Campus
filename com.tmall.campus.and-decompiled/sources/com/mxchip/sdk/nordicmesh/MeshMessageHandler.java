package com.mxchip.sdk.nordicmesh;

import android.content.Context;
import androidx.annotation.NonNull;
import com.mxchip.sdk.nordicmesh.transport.BaseMeshMessageHandler;
import com.mxchip.sdk.nordicmesh.transport.NetworkLayerCallbacks;
import com.mxchip.sdk.nordicmesh.transport.UpperTransportLayerCallbacks;
import com.mxchip.sdk.nordicmesh.utils.ExtendedInvalidCipherTextException;

/* JADX INFO: loaded from: classes6.dex */
public final class MeshMessageHandler extends BaseMeshMessageHandler {
    public MeshMessageHandler(@NonNull Context context, @NonNull InternalTransportCallbacks internalTransportCallbacks, @NonNull NetworkLayerCallbacks networkLayerCallbacks, @NonNull UpperTransportLayerCallbacks upperTransportLayerCallbacks) {
        super(context, internalTransportCallbacks, networkLayerCallbacks, upperTransportLayerCallbacks);
    }

    public void setMeshStatusCallbacks(@NonNull MeshStatusCallbacks meshStatusCallbacks) {
        this.mStatusCallbacks = meshStatusCallbacks;
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.BaseMeshMessageHandler
    public void parseMeshPduNotifications(@NonNull byte[] bArr, @NonNull MeshNetwork meshNetwork) throws ExtendedInvalidCipherTextException {
        super.parseMeshPduNotifications(bArr, meshNetwork);
    }
}
