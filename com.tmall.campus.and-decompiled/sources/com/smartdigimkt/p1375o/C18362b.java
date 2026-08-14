package com.smartdigimkt.p1375o;

import android.content.Context;
import android.content.Intent;
import com.smartdigimkt.p1363m.InterfaceC18194a;
import java.util.Objects;

/* JADX INFO: renamed from: com.smartdigimkt.o.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C18362b {

    /* JADX INFO: renamed from: a */
    public final String f68038a = C18362b.class.getSimpleName();

    /* JADX INFO: renamed from: a */
    public final void m77365a(Context context, InterfaceC18194a interfaceC18194a) {
        if (context == null && interfaceC18194a != null) {
            interfaceC18194a.mo77269a("context is null");
        }
        C18361a c18361a = new C18361a(this, interfaceC18194a);
        try {
            AbstractC18367g.m77367a(context);
            Intent intent = new Intent("com.bun.msa.action.bindto.service");
            intent.setClassName("com.mdid.msa", "com.mdid.msa.service.MsaIdService");
            intent.putExtra("com.bun.msa.param.pkgname", context.getPackageName());
            ServiceConnectionC18368h serviceConnectionC18368h = new ServiceConnectionC18368h(context, c18361a, new C18366f());
            try {
                if (!serviceConnectionC18368h.f68041a.bindService(intent, serviceConnectionC18368h, 1)) {
                    throw new RuntimeException("Service binding failed");
                }
                Objects.toString(intent);
            } catch (Exception e) {
                serviceConnectionC18368h.f68042b.mo77269a(e.getMessage());
            }
        } catch (Exception e2) {
            c18361a.mo77269a(e2.getMessage());
        }
    }
}
