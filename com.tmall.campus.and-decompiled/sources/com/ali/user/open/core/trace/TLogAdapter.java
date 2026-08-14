package com.ali.user.open.core.trace;

import com.taobao.tlog.adapter.AdapterForTLog;

/* JADX INFO: loaded from: classes2.dex */
public class TLogAdapter {
    /* JADX INFO: renamed from: i */
    public static void m1860i(String str, String str2) {
        AdapterForTLog.logi(str, str2);
    }

    /* JADX INFO: renamed from: e */
    public static void m1858e(String str, String str2, Throwable th) {
        AdapterForTLog.loge(str, str2, th);
    }

    /* JADX INFO: renamed from: e */
    public static void m1857e(String str, String str2) {
        AdapterForTLog.loge(str, str2);
    }

    /* JADX INFO: renamed from: e */
    public static void m1859e(String str, Throwable th) {
        m1858e(str, "", th);
    }

    /* JADX INFO: renamed from: d */
    public static void m1856d(String str, String str2) {
        AdapterForTLog.logd(str, str2);
    }

    /* JADX INFO: renamed from: w */
    public static void m1861w(String str, String str2) {
        AdapterForTLog.logw(str, str2);
    }
}
