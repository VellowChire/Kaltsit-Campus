package com.alipay.sdk.p048m.p053c;

import android.content.Context;
import com.alipay.sdk.p048m.p051b.InterfaceC3649b;
import com.alipay.sdk.p048m.p055d.C3670a;
import com.alipay.sdk.p048m.p068j0.C3717b;

/* JADX INFO: renamed from: com.alipay.sdk.m.c.i */
/* JADX INFO: loaded from: classes2.dex */
public class C3665i implements InterfaceC3649b {
    @Override // com.alipay.sdk.p048m.p051b.InterfaceC3649b
    /* JADX INFO: renamed from: a */
    public String mo2461a(Context context) {
        if (context == null) {
            return null;
        }
        boolean zM2594a = C3717b.m2594a();
        C3670a.m2491b("getOAID", "isSupported", Boolean.valueOf(zM2594a));
        if (zM2594a) {
            return C3717b.m2595b(context);
        }
        return null;
    }
}
