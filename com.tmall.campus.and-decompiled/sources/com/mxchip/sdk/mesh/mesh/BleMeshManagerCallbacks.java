package com.mxchip.sdk.mesh.mesh;

import com.p1574uc.webview.export.media.MessageID;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: BleMeshManagerCallbacks.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006J'\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u0012\u0010\u0011¨\u0006\u0013"}, m86443d2 = {"Lcom/mxchip/sdk/mesh/mesh/BleMeshManagerCallbacks;", "", "", "deviceMac", "", "onDeviceDisconnected", "(Ljava/lang/String;)V", "onDeviceReady", "message", "", "errorCode", MessageID.onError, "(Ljava/lang/String;Ljava/lang/String;I)V", "mtu", "", "pdu", "onDataReceived", "(Ljava/lang/String;I[B)V", "onDataSent", "lib-mesh_release"}, m86444k = 1, m86445mv = {1, 8, 0})
public interface BleMeshManagerCallbacks {
    void onDataReceived(@NotNull String deviceMac, int mtu, @NotNull byte[] pdu);

    void onDataSent(@NotNull String deviceMac, int mtu, @NotNull byte[] pdu);

    void onDeviceDisconnected(@NotNull String deviceMac);

    void onDeviceReady(@NotNull String deviceMac);

    void onError(@NotNull String deviceMac, @NotNull String message, int errorCode);
}
