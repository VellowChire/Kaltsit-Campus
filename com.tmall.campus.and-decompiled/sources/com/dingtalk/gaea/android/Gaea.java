package com.dingtalk.gaea.android;

import android.content.Context;
import android.util.Log;
import com.dingtalk.gaea.android.bridge.NetworkInterfaceMonitorManager;
import com.dingtalk.gaea.android.bridge.SystemInfoManager;
import com.dingtalk.gaea.android.bridge.base.AndroidUtils;
import com.dingtalk.gaea.android.bridgeimpl.NetworkInterfaceMonitorImpl;
import com.dingtalk.gaea.android.bridgeimpl.SystemInfoImpl;

/* JADX INFO: loaded from: classes4.dex */
public class Gaea {
    static {
        try {
            System.loadLibrary("gaea");
        } catch (Exception unused) {
            Log.e("gaea.bridge", "load gaea library failure .");
        } catch (Throwable unused2) {
            Log.e("gaea.bridge", "load gaea library failure .");
        }
        try {
            System.loadLibrary("gaea_bridge");
        } catch (Exception unused3) {
            Log.e("gaea.bridge", "load gaea bridge library failure .");
        } catch (Throwable unused4) {
            Log.e("gaea.bridge", "load gaea bridge library failure .");
        }
    }

    public static void Initialize(Context context) {
        try {
            AndroidUtils.setContext(context);
            SystemInfoManager.sharedManager().setSystemInfoProvider(new SystemInfoImpl());
            NetworkInterfaceMonitorImpl networkInterfaceMonitorImpl = new NetworkInterfaceMonitorImpl();
            NetworkInterfaceMonitorManager.sharedManager().setNetworkInterfaceMonitorProvider(networkInterfaceMonitorImpl);
            networkInterfaceMonitorImpl.start();
        } catch (Exception e) {
            Log.e("gaea.bridge", "Initialize failed", e);
        }
    }
}
