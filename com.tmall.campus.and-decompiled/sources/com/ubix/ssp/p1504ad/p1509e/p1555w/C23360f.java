package com.ubix.ssp.p1504ad.p1509e.p1555w;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.w.f */
/* JADX INFO: loaded from: classes7.dex */
public class C23360f {
    /* JADX INFO: renamed from: a */
    public static long m80384a(Context context, Object obj) {
        if (!AbstractViewOnClickListenerC23359e.f73142a) {
            return 0L;
        }
        return context.getSharedPreferences("UBIXVD_PROGRESS", 0).getLong("newVersion:" + obj.toString(), 0L);
    }

    /* JADX INFO: renamed from: a */
    public static Activity m80385a(Context context) {
        if (context == null) {
            return null;
        }
        try {
        } catch (Exception e) {
            C23329t.m80221d("catch error", e.toString());
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return m80385a(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static void m80386a(Context context, Object obj, long j) {
        if (AbstractViewOnClickListenerC23359e.f73142a) {
            if (j < 5000) {
                j = 0;
            }
            context.getSharedPreferences("UBIXVD_PROGRESS", 0).edit().putLong("newVersion:" + obj.toString(), j).apply();
        }
    }
}
