package com.beizi.fusion;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: renamed from: com.beizi.fusion.ik */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6287ik {
    /* JADX INFO: renamed from: a */
    public static String m22145a(Context context) {
        String strM24514b;
        return context == null ? "" : ((AbstractC6593t3.m24553a() == null || (!AbstractC6593t3.m24559b() && AbstractC6593t3.m24553a().mo24714d())) && (strM24514b = AbstractC6584sm.m24514b(context, "__HONOROAID__")) != null) ? strM24514b : "";
    }

    /* JADX INFO: renamed from: b */
    public static String m22146b(Context context) {
        String strM24514b;
        if (context == null) {
            return "";
        }
        String strMo24711a = AbstractC6593t3.m24553a() != null ? AbstractC6593t3.m24553a().mo24711a() : null;
        return !TextUtils.isEmpty(strMo24711a) ? strMo24711a : ((AbstractC6593t3.m24553a() == null || (!AbstractC6593t3.m24559b() && AbstractC6593t3.m24553a().mo24714d())) && (strM24514b = AbstractC6584sm.m24514b(context, "__OAID__")) != null) ? strM24514b : "";
    }
}
