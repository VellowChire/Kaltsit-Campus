package com.smartdigimkt.p1369n;

import android.content.Context;
import android.content.Intent;
import com.smartdigimkt.p1363m.C18195b;

/* JADX INFO: renamed from: com.smartdigimkt.n.m0 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18285m0 {

    /* JADX INFO: renamed from: a */
    public final Context f67851a;

    /* JADX INFO: renamed from: b */
    public C18281k0 f67852b;

    /* JADX INFO: renamed from: c */
    public final ServiceConnectionC18283l0 f67853c = new ServiceConnectionC18283l0(this);

    public C18285m0(Context context) {
        this.f67851a = context;
    }

    /* JADX INFO: renamed from: a */
    public final void m77326a(C18195b c18195b) {
        C18281k0 c18281k0;
        try {
            Intent intent = new Intent();
            intent.setClassName("com.zui.deviceidservice", "com.zui.deviceidservice.DeviceidService");
            if (!this.f67851a.bindService(intent, this.f67853c, 1) || (c18281k0 = this.f67852b) == null) {
                c18195b.mo77269a("Service unbind");
            } else {
                c18195b.mo77270a(c18281k0.m77323a(), false);
            }
        } catch (Throwable th) {
            c18195b.mo77269a(th.getMessage());
        }
    }
}
