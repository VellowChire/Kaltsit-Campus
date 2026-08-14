package com.alipay.sdk.p048m.p076n0;

import android.content.Context;
import com.alipay.sdk.p048m.p072l0.C3729f;

/* JADX INFO: renamed from: com.alipay.sdk.m.n0.a */
/* JADX INFO: loaded from: classes2.dex */
public class C3739a {
    /* JADX INFO: renamed from: a */
    public static String m2748a(Context context) {
        C3740b c3740bM2765b = C3741c.m2765b(context);
        return (c3740bM2765b == null || C3729f.m2673a(c3740bM2765b.m2758c())) ? "ffffffffffffffffffffffff" : c3740bM2765b.m2758c();
    }

    /* JADX INFO: renamed from: b */
    public static String m2749b(Context context) {
        String strM2774a = C3742d.m2766a(context).m2774a();
        return (strM2774a == null || C3729f.m2673a(strM2774a)) ? "ffffffffffffffffffffffff" : strM2774a;
    }

    @Deprecated
    /* JADX INFO: renamed from: c */
    public static String m2750c(Context context) {
        return m2748a(context);
    }

    @Deprecated
    /* JADX INFO: renamed from: d */
    public static String m2751d(Context context) {
        return m2749b(context);
    }
}
