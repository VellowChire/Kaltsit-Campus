package com.taobao.phenix.compat.mtop;

/* JADX INFO: loaded from: classes6.dex */
public class DeviceLevelUtils {
    public static String getDeviceLevelStr(int i) {
        if (i == 1) {
            return "high";
        }
        if (i == 2) {
            return "medium";
        }
        if (i == 3) {
            return "low";
        }
        return "unknown";
    }
}
