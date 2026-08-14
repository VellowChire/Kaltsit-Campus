package com.p1274qq.p1275e.comm.managers.status;

import com.p1274qq.p1275e.comm.managers.C17398a;

/* JADX INFO: loaded from: classes6.dex */
public class SDKStatus {
    public static final int SDK_CHANNEL = 101;
    public static final String SDK_EX1 = "";
    public static final String SDK_EX2 = "";
    public static final int STUB_IDENTITY = 1;
    public static final boolean isNoPlugin = false;

    public static final int getBuildInPluginVersion() {
        return 1560;
    }

    public static final String getIntegrationSDKVersion() {
        return "4.690." + getBuildInPluginVersion();
    }

    public static final int getPluginVersion() {
        if (C17398a.m76213b().m76219d()) {
            return C17398a.m76213b().m76218c().getPluginVersion();
        }
        return 0;
    }

    public static final String getSDKVersion() {
        return "4.690";
    }
}
