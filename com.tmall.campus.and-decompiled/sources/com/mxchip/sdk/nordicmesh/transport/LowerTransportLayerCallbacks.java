package com.mxchip.sdk.nordicmesh.transport;

/* JADX INFO: loaded from: classes6.dex */
public interface LowerTransportLayerCallbacks {
    void onIncompleteTimerExpired();

    void sendSegmentAcknowledgementMessage(ControlMessage controlMessage);
}
