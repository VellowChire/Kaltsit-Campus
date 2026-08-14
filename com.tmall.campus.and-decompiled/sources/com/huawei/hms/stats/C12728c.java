package com.huawei.hms.stats;

import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: renamed from: com.huawei.hms.stats.c */
/* JADX INFO: compiled from: HianalyticsExist.java */
/* JADX INFO: loaded from: classes5.dex */
public class C12728c {

    /* JADX INFO: renamed from: a */
    public static final Object f53617a = new Object();

    /* JADX INFO: renamed from: b */
    public static boolean f53618b = false;

    /* JADX INFO: renamed from: c */
    public static boolean f53619c = false;

    /* JADX INFO: renamed from: a */
    public static boolean m57305a() {
        synchronized (f53617a) {
            if (!f53618b) {
                try {
                    Class.forName("com.huawei.hianalytics.process.HiAnalyticsInstance");
                } catch (ClassNotFoundException unused) {
                    HMSLog.m57339i("HianalyticsExist", "In isHianalyticsExist, Failed to find class HiAnalyticsConfig.");
                }
                f53618b = true;
                HMSLog.m57339i("HianalyticsExist", "hianalytics exist: " + f53619c);
            }
        }
        return f53619c;
    }
}
