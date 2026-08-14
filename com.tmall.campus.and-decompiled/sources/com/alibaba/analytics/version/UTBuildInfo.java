package com.alibaba.analytics.version;

/* JADX INFO: loaded from: classes2.dex */
public class UTBuildInfo {
    public static UTBuildInfo s_instance = null;
    public static String sdk_version = "6.5.11.5";

    public static synchronized UTBuildInfo getInstance() {
        try {
            if (s_instance == null) {
                s_instance = new UTBuildInfo();
            }
        } catch (Throwable th) {
            throw th;
        }
        return s_instance;
    }

    public String getFullSDKVersion() {
        return sdk_version;
    }
}
