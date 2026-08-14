package com.mxchip.sdk.nordicmesh.transport;

import androidx.annotation.NonNull;
import com.mxchip.sdk.nordicmesh.InternalTransportCallbacks;
import com.mxchip.sdk.nordicmesh.MeshStatusCallbacks;

/* JADX INFO: loaded from: classes6.dex */
public class ProxyConfigMessageState extends MeshMessageState {
    public ProxyConfigMessageState(int i, int i2, @NonNull MeshMessage meshMessage, @NonNull MeshTransport meshTransport, @NonNull InternalMeshMsgHandlerCallbacks internalMeshMsgHandlerCallbacks, @NonNull InternalTransportCallbacks internalTransportCallbacks, @NonNull MeshStatusCallbacks meshStatusCallbacks) {
        super(meshMessage, meshTransport, internalMeshMsgHandlerCallbacks, internalTransportCallbacks, meshStatusCallbacks);
        this.mSrc = i;
        this.mDst = i2;
        createControlMessage();
    }

    public final void createControlMessage() {
        ProxyConfigMessage proxyConfigMessage = (ProxyConfigMessage) this.mMeshMessage;
        ControlMessage controlMessageCreateProxyConfigurationMessage = this.mMeshTransport.createProxyConfigurationMessage(this.mSrc, this.mDst, proxyConfigMessage.getOpCode(), proxyConfigMessage.getParameters());
        this.message = controlMessageCreateProxyConfigurationMessage;
        proxyConfigMessage.setMessage(controlMessageCreateProxyConfigurationMessage);
    }
}
