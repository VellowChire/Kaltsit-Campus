package com.alipay.sdk.p048m.p087u;

import android.content.Context;
import android.net.NetworkInfo;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p089w.C3789b;

/* JADX INFO: renamed from: com.alipay.sdk.m.u.c */
/* JADX INFO: loaded from: classes2.dex */
public class C3775c {

    /* JADX INFO: renamed from: a */
    public static final String f5562a = "00:00:00:00:00:00";

    /* JADX INFO: renamed from: b */
    public static C3775c f5563b;

    public C3775c(Context context) {
    }

    /* JADX INFO: renamed from: b */
    public static C3775c m2943b(Context context) {
        if (f5563b == null) {
            f5563b = new C3775c(context);
        }
        return f5563b;
    }

    /* JADX INFO: renamed from: c */
    public static String m2944c(Context context) {
        if (context == null) {
            return "";
        }
        try {
            return context.getResources().getConfiguration().locale.toString();
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: d */
    public static EnumC3779g m2945d(Context context) {
        try {
            NetworkInfo networkInfoM3062a = C3789b.m3062a(null, context);
            return (networkInfoM3062a == null || networkInfoM3062a.getType() != 0) ? (networkInfoM3062a == null || networkInfoM3062a.getType() != 1) ? EnumC3779g.NONE : EnumC3779g.WIFI : EnumC3779g.m2961a(networkInfoM3062a.getSubtype());
        } catch (Exception unused) {
            return EnumC3779g.NONE;
        }
    }

    /* JADX INFO: renamed from: a */
    public String m2946a() {
        String str = m2947b() + "|";
        String strM2948c = m2948c();
        if (TextUtils.isEmpty(strM2948c)) {
            return str + "000000000000000";
        }
        return str + strM2948c;
    }

    /* JADX INFO: renamed from: b */
    public String m2947b() {
        return "000000000000000";
    }

    /* JADX INFO: renamed from: c */
    public String m2948c() {
        return "000000000000000";
    }

    /* JADX INFO: renamed from: d */
    public String m2949d() {
        return f5562a;
    }

    /* JADX INFO: renamed from: a */
    public static String m2942a(Context context) {
        return m2943b(context).m2946a().substring(0, 8);
    }
}
