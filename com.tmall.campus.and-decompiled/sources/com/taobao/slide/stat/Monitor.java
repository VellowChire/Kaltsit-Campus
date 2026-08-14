package com.taobao.slide.stat;

import com.alibaba.mtl.appmonitor.AppMonitor;

/* JADX INFO: loaded from: classes6.dex */
public class Monitor {
    public static boolean mAppMonitorValid = true;

    public static void commitSuccess(String str, String str2) {
        if (mAppMonitorValid) {
            AppMonitor.Alarm.commitSuccess("slide", str, str2);
        }
    }

    public static void commitFail(String str, String str2, String str3, String str4) {
        if (mAppMonitorValid) {
            AppMonitor.Alarm.commitFail("slide", str, str2, str3, str4);
        }
    }

    public static void commitCount(String str, String str2) {
        if (mAppMonitorValid) {
            AppMonitor.Counter.commit("slide", str, str2, 1.0d);
        }
    }
}
