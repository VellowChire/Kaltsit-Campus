package com.smartdigimkt.p1369n;

import android.content.Context;
import android.content.Intent;
import com.smartdigimkt.p1363m.C18195b;
import com.smartdigimkt.p1363m.InterfaceC18194a;

/* JADX INFO: renamed from: com.smartdigimkt.n.m */
/* JADX INFO: loaded from: classes6.dex */
public final class C18284m {

    /* JADX INFO: renamed from: a */
    public Context f67847a;

    /* JADX INFO: renamed from: b */
    public ServiceConnectionC18282l f67848b;

    /* JADX INFO: renamed from: c */
    public InterfaceC18280k f67849c;

    /* JADX INFO: renamed from: d */
    public InterfaceC18194a f67850d;

    public C18284m(Context context) {
        this.f67847a = context;
    }

    /* JADX INFO: renamed from: a */
    public static void m77324a(C18284m c18284m) {
        ServiceConnectionC18282l serviceConnectionC18282l;
        Context context = c18284m.f67847a;
        if (context == null || (serviceConnectionC18282l = c18284m.f67848b) == null) {
            return;
        }
        try {
            context.unbindService(serviceConnectionC18282l);
        } catch (Throwable unused) {
        }
        c18284m.f67849c = null;
        c18284m.f67847a = null;
        c18284m.f67850d = null;
    }

    /* JADX INFO: renamed from: a */
    public final void m77325a(C18195b c18195b) {
        InterfaceC18194a interfaceC18194a;
        this.f67850d = c18195b;
        if (this.f67847a == null) {
            c18195b.mo77269a("mContext is null.");
            return;
        }
        this.f67848b = new ServiceConnectionC18282l(this);
        Intent intent = new Intent("com.uodis.opendevice.OPENIDS_SERVICE");
        intent.setPackage("com.huawei.hwid");
        if (this.f67847a.bindService(intent, this.f67848b, 1) || (interfaceC18194a = this.f67850d) == null) {
            return;
        }
        interfaceC18194a.mo77269a("Service binding failed.");
    }
}
