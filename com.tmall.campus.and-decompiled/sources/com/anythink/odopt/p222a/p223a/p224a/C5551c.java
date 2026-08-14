package com.anythink.odopt.p222a.p223a.p224a;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.anythink.odopt.p222a.InterfaceC5547a;
import com.anythink.odopt.p222a.p223a.p224a.InterfaceC5550b;
import com.anythink.odopt.p222a.p223a.p224a.ServiceConnectionC5552d;

/* JADX INFO: renamed from: com.anythink.odopt.a.a.a.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C5551c {
    /* JADX INFO: renamed from: a */
    public final void m17063a(Context context, InterfaceC5547a interfaceC5547a) {
        try {
            if (m17062a(context)) {
                Intent intent = new Intent("com.bun.msa.action.bindto.service");
                intent.setClassName("com.mdid.msa", "com.mdid.msa.service.MsaIdService");
                intent.putExtra("com.bun.msa.param.pkgname", context.getPackageName());
                ServiceConnectionC5552d.m17065a(context, intent, interfaceC5547a, new ServiceConnectionC5552d.a() { // from class: com.anythink.odopt.a.a.a.c.1
                    @Override // com.anythink.odopt.p222a.p223a.p224a.ServiceConnectionC5552d.a
                    /* JADX INFO: renamed from: a */
                    public final String mo17064a(IBinder iBinder) {
                        InterfaceC5550b interfaceC5550bM17058a = InterfaceC5550b.b.m17058a(iBinder);
                        if (interfaceC5550bM17058a == null) {
                            throw new RuntimeException("MsaIdInterface is null");
                        }
                        if (!interfaceC5550bM17058a.mo17052a()) {
                            throw new RuntimeException("MsaIdInterface#isSupported return false");
                        }
                        return interfaceC5550bM17058a.mo17054c();
                    }
                });
            }
        } catch (Exception e) {
            interfaceC5547a.mo17048a(e.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m17062a(Context context) throws Exception {
        try {
            Intent intent = new Intent("com.bun.msa.action.start.service");
            intent.setClassName("com.mdid.msa", "com.mdid.msa.service.MsaKlService");
            intent.putExtra("com.bun.msa.param.pkgname", context.getPackageName());
            intent.putExtra("com.bun.msa.param.runinset", true);
            context.startForegroundService(intent);
            return true;
        } catch (Exception e) {
            throw new Exception(e);
        }
    }
}
