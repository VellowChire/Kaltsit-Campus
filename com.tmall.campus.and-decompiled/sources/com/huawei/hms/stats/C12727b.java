package com.huawei.hms.stats;

import android.content.Context;
import com.huawei.hianalytics.process.HiAnalyticsInstance;
import com.huawei.hms.utils.HMSBIInitializer;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: com.huawei.hms.stats.b */
/* JADX INFO: compiled from: HiAnalyticsOfCpUtils.java */
/* JADX INFO: loaded from: classes5.dex */
public class C12727b {

    /* JADX INFO: renamed from: a */
    public static HiAnalyticsInstance f53616a;

    /* JADX INFO: renamed from: a */
    public static HiAnalyticsInstance m57301a(Context context) {
        HiAnalyticsInstance analyticsInstance = HMSBIInitializer.getInstance(context).getAnalyticsInstance();
        f53616a = analyticsInstance;
        return analyticsInstance;
    }

    /* JADX INFO: renamed from: a */
    public static void m57304a(Context context, String str, String str2) {
        if (m57301a(context) != null) {
            f53616a.onEvent(context, str, str2);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m57303a(Context context, int i, String str, LinkedHashMap<String, String> linkedHashMap) {
        if (m57301a(context) != null) {
            f53616a.onEvent(i, str, linkedHashMap);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m57302a(Context context, int i) {
        if (m57301a(context) != null) {
            f53616a.onReport(i);
        }
    }
}
