package org.android.netutil;

import androidx.annotation.Keep;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes8.dex */
@Keep
public class NetUtils {
    private static native long native_CreateAndRegister(long j, NetListener netListener);

    private static native String native_GetDefaultGateway(String str);

    private static native void native_UnRegister(long j);

    public static boolean registerNetListener(NetListener netListener) {
        if (netListener == null) {
            return false;
        }
        long jNative_CreateAndRegister = native_CreateAndRegister(netListener.netListenerType.getValue(), netListener);
        netListener.native_ptr = jNative_CreateAndRegister;
        return jNative_CreateAndRegister != 0;
    }

    public static void unRegisterNetListener(NetListener netListener) {
        if (netListener != null) {
            long j = netListener.native_ptr;
            if (j != 0) {
                native_UnRegister(j);
            }
        }
    }

    public static String getDefaultGateway(String str) {
        return native_GetDefaultGateway(str);
    }

    public static String getPreferNextHop(String str) {
        return getPreferNextHop(str, 1);
    }

    public static String getPreferNextHop(String str, int i) {
        Future<PingResponse> futureLaunch = new PingTask(str, 0, 1, 0, i).launch();
        if (futureLaunch == null) {
            return null;
        }
        try {
            PingResponse pingResponse = futureLaunch.get();
            if (pingResponse != null) {
                return pingResponse.getLastHopIPStr();
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
