package com.meishu.sdk.core.utils;

import android.content.Context;

/* JADX INFO: renamed from: com.meishu.sdk.core.utils.m */
/* JADX INFO: compiled from: DimensionUtils.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16099m {
    /* JADX INFO: renamed from: a */
    public static float m71929a(Context context, float f) {
        return f * context.getResources().getDisplayMetrics().density;
    }

    /* JADX INFO: renamed from: b */
    public static float m71931b(Context context, float f) {
        return f / context.getResources().getDisplayMetrics().density;
    }

    /* JADX INFO: renamed from: a */
    public static int m71930a(Context context) {
        try {
            return (int) Math.min(((double) C16135y0.m72028l(context).widthPixels) / 0.46d, r5.heightPixels);
        } catch (Throwable th) {
            th.printStackTrace();
            return 0;
        }
    }
}
