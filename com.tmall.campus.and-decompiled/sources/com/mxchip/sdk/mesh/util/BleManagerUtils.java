package com.mxchip.sdk.mesh.util;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: BleManagerUtils.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86442d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\u0006¨\u0006\u000b"}, m86443d2 = {"Lcom/mxchip/sdk/mesh/util/BleManagerUtils;", "", "", "state", "", "parseNewState", "(I)Ljava/lang/String;", "error", "parseConnectionError", "<init>", "()V", "lib-mesh_release"}, m86444k = 1, m86445mv = {1, 8, 0})
public final class BleManagerUtils {

    @NotNull
    public static final BleManagerUtils INSTANCE = new BleManagerUtils();

    @NotNull
    public final String parseNewState(int state) {
        if (state == 0) {
            return "DISCONNECTED";
        }
        if (state == 1) {
            return "CONNECTING";
        }
        if (state == 2) {
            return "CONNECTED";
        }
        if (state == 3) {
            return "DISCONNECTING";
        }
        return "UNKNOWN (" + state + ")";
    }

    @NotNull
    public final String parseConnectionError(int error) {
        if (error == 0) {
            return "SUCCESS";
        }
        if (error == 1) {
            return "GATT CONN L2C FAILURE";
        }
        if (error == 8) {
            return "GATT CONN TIMEOUT";
        }
        if (error == 19) {
            return "GATT CONN TERMINATE PEER USER";
        }
        if (error == 22) {
            return "GATT CONN TERMINATE LOCAL HOST";
        }
        if (error == 34) {
            return "GATT CONN LMP TIMEOUT";
        }
        if (error == 62) {
            return "GATT CONN FAIL ESTABLISH";
        }
        if (error == 133) {
            return "GATT ERROR";
        }
        if (error == 256) {
            return "GATT CONN CANCEL ";
        }
        return "UNKNOWN (" + error + ")";
    }
}
