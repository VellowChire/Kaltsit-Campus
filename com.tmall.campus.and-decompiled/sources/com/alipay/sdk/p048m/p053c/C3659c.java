package com.alipay.sdk.p048m.p053c;

import android.content.Context;
import com.alipay.sdk.p048m.p051b.InterfaceC3649b;
import com.alipay.sdk.p048m.p055d.C3670a;
import com.alipay.sdk.p048m.p084r0.C3769b;

/* JADX INFO: renamed from: com.alipay.sdk.m.c.c */
/* JADX INFO: loaded from: classes2.dex */
public class C3659c implements InterfaceC3649b {

    /* JADX INFO: renamed from: d */
    public static final int f4940d = 1;

    /* JADX INFO: renamed from: a */
    public C3769b f4941a;

    /* JADX INFO: renamed from: b */
    public boolean f4942b = false;

    /* JADX INFO: renamed from: c */
    public boolean f4943c = false;

    @Override // com.alipay.sdk.p048m.p051b.InterfaceC3649b
    /* JADX INFO: renamed from: a */
    public String mo2461a(Context context) {
        if (context == null) {
            return null;
        }
        if (!this.f4942b) {
            C3769b c3769b = new C3769b();
            this.f4941a = c3769b;
            this.f4943c = c3769b.m2866a(context, (C3769b.b<String>) null) == 1;
            this.f4942b = true;
        }
        C3670a.m2491b("getOAID", "isSupported", Boolean.valueOf(this.f4943c));
        if (this.f4943c && this.f4941a.m2872e()) {
            return this.f4941a.m2869b();
        }
        return null;
    }
}
