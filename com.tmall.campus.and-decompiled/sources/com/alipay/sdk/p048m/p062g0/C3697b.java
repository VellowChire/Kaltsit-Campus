package com.alipay.sdk.p048m.p062g0;

import android.content.Context;
import com.alipay.sdk.p048m.p056d0.C3674d;
import com.alipay.sdk.p048m.p056d0.InterfaceC3671a;
import com.alipay.sdk.p048m.p060f0.C3690b;
import com.alipay.sdk.p048m.p060f0.C3691c;
import com.alipay.sdk.p048m.p060f0.C3692d;

/* JADX INFO: renamed from: com.alipay.sdk.m.g0.b */
/* JADX INFO: loaded from: classes2.dex */
public class C3697b implements InterfaceC3696a {

    /* JADX INFO: renamed from: a */
    public static InterfaceC3696a f5010a;

    /* JADX INFO: renamed from: b */
    public static InterfaceC3671a f5011b;

    /* JADX INFO: renamed from: a */
    public static InterfaceC3696a m2534a(Context context, String str) {
        if (context == null) {
            return null;
        }
        if (f5010a == null) {
            f5011b = C3674d.m2500a(context, str);
            f5010a = new C3697b();
        }
        return f5010a;
    }

    @Override // com.alipay.sdk.p048m.p062g0.InterfaceC3696a
    /* JADX INFO: renamed from: a */
    public C3691c mo2533a(C3692d c3692d) {
        return C3690b.m2514a(f5011b.mo2495a(C3690b.m2515a(c3692d)));
    }

    @Override // com.alipay.sdk.p048m.p062g0.InterfaceC3696a
    public boolean logCollect(String str) {
        return f5011b.logCollect(str);
    }
}
