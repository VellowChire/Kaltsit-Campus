package com.huawei.updatesdk.p874b.p884h;

import android.content.Context;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.List;

/* JADX INFO: renamed from: com.huawei.updatesdk.b.h.d */
/* JADX INFO: loaded from: classes5.dex */
public class C12854d {
    /* JADX INFO: renamed from: a */
    public static int m57902a(long j, long j2) {
        if (j2 <= 0) {
            return 0;
        }
        return Math.min((int) Math.round((j / j2) * 100.0d), 100);
    }

    /* JADX INFO: renamed from: a */
    public static String m57903a(int i) {
        NumberFormat percentInstance = NumberFormat.getPercentInstance();
        percentInstance.setMinimumFractionDigits(0);
        return percentInstance.format(((double) i) / 100.0d);
    }

    /* JADX INFO: renamed from: a */
    public static String m57904a(Context context, long j) {
        if (j == 0) {
            return context.getString(C12853c.m57900c(context, "upsdk_storage_utils"), "0");
        }
        DecimalFormat decimalFormat = j > 104857 ? new DecimalFormat("###.#") : j > 10485 ? new DecimalFormat("###.##") : null;
        return decimalFormat != null ? context.getString(C12853c.m57900c(context, "upsdk_storage_utils"), decimalFormat.format(j / 1048576.0d)) : context.getString(C12853c.m57900c(context, "upsdk_storage_utils"), "0.01");
    }

    /* JADX INFO: renamed from: a */
    public static boolean m57905a(List list) {
        return list == null || list.size() <= 0;
    }
}
