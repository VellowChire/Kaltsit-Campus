package com.alipay.sdk.p048m.p053c;

import android.content.Context;
import com.alipay.sdk.p048m.p051b.InterfaceC3649b;
import com.alipay.sdk.p048m.p055d.C3670a;
import com.alipay.sdk.p048m.p080p0.C3758e;

/* JADX INFO: renamed from: com.alipay.sdk.m.c.h */
/* JADX INFO: loaded from: classes2.dex */
public class C3664h implements InterfaceC3649b {
    @Override // com.alipay.sdk.p048m.p051b.InterfaceC3649b
    /* JADX INFO: renamed from: a */
    public String mo2461a(Context context) {
        if (context == null) {
            return null;
        }
        boolean zM2844c = C3758e.m2844c(context);
        C3670a.m2491b("getOAID", "isSupported", Boolean.valueOf(zM2844c));
        if (zM2844c) {
            return C3758e.m2840a(context);
        }
        return null;
    }
}
