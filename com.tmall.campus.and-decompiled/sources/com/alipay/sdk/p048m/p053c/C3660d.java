package com.alipay.sdk.p048m.p053c;

import android.content.Context;
import com.alipay.sdk.p048m.p051b.InterfaceC3649b;
import com.alipay.sdk.p048m.p055d.C3670a;
import com.alipay.sdk.p048m.p066i0.C3707b;

/* JADX INFO: renamed from: com.alipay.sdk.m.c.d */
/* JADX INFO: loaded from: classes2.dex */
public class C3660d implements InterfaceC3649b {
    @Override // com.alipay.sdk.p048m.p051b.InterfaceC3649b
    /* JADX INFO: renamed from: a */
    public String mo2461a(Context context) {
        if (context == null) {
            return null;
        }
        boolean zM2552a = C3707b.m2552a();
        C3670a.m2491b("getOAID", "isSupported", Boolean.valueOf(zM2552a));
        if (zM2552a) {
            return C3707b.m2553b(context);
        }
        return null;
    }
}
