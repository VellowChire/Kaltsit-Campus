package com.alipay.sdk.p048m.p053c;

import android.content.Context;
import com.alipay.sdk.p048m.p051b.InterfaceC3649b;
import com.alipay.sdk.p048m.p055d.C3670a;
import com.alipay.sdk.p048m.p064h0.C3704a;

/* JADX INFO: renamed from: com.alipay.sdk.m.c.f */
/* JADX INFO: loaded from: classes2.dex */
public class C3662f implements InterfaceC3649b {

    /* JADX INFO: renamed from: a */
    public boolean f4945a = false;

    @Override // com.alipay.sdk.p048m.p051b.InterfaceC3649b
    /* JADX INFO: renamed from: a */
    public String mo2461a(Context context) {
        if (context == null) {
            return null;
        }
        if (!this.f4945a) {
            C3704a.m2544e(context);
            this.f4945a = true;
        }
        boolean zM2540a = C3704a.m2540a();
        C3670a.m2491b("getOAID", "isSupported", Boolean.valueOf(zM2540a));
        if (zM2540a) {
            return C3704a.m2541b(context);
        }
        return null;
    }
}
