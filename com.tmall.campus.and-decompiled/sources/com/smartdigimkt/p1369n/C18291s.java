package com.smartdigimkt.p1369n;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.smartdigimkt.p1363m.C18195b;
import com.smartdigimkt.p1363m.InterfaceC18194a;
import com.smartdigimkt.p1442y4.AbstractC19235a0;

/* JADX INFO: renamed from: com.smartdigimkt.n.s */
/* JADX INFO: loaded from: classes6.dex */
public final class C18291s {

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ int f67858e = 0;

    /* JADX INFO: renamed from: a */
    public Context f67859a;

    /* JADX INFO: renamed from: b */
    public ServiceConnectionC18290r f67860b;

    /* JADX INFO: renamed from: c */
    public InterfaceC18288p f67861c;

    /* JADX INFO: renamed from: d */
    public InterfaceC18194a f67862d;

    public C18291s(Context context) {
        this.f67859a = context;
    }

    /* JADX INFO: renamed from: a */
    public final void m77329a(C18195b c18195b) {
        InterfaceC18194a interfaceC18194a;
        try {
            if (this.f67859a != null) {
                String str = (String) Class.forName(AbstractC19235a0.m78242a("frp1klkrqru1dgv1lghqwlilhu1DgyhuwlvlqjLgFolhqw'Lqir")).getDeclaredField("id").get(Class.forName(AbstractC19235a0.m78242a("frp1klkrqru1dgv1lghqwlilhu1DgyhuwlvlqjLgFolhqw")).getMethod(AbstractC19235a0.m78242a("jhwDgyhuwlvlqjLgLqir"), Context.class).invoke(null, this.f67859a.getApplicationContext()));
                if (!TextUtils.isEmpty(str)) {
                    c18195b.mo77270a(str, false);
                    return;
                }
            }
        } catch (Throwable unused) {
        }
        this.f67862d = c18195b;
        if (this.f67859a == null) {
            return;
        }
        this.f67860b = new ServiceConnectionC18290r(this);
        try {
            Intent intent = new Intent("com.hihonor.id.HnOaIdService");
            intent.setPackage("com.hihonor.id");
            if (this.f67859a.bindService(intent, this.f67860b, 1) || (interfaceC18194a = this.f67862d) == null) {
                return;
            }
            interfaceC18194a.mo77269a("Service binding failed.");
        } catch (Throwable th) {
            InterfaceC18194a interfaceC18194a2 = this.f67862d;
            if (interfaceC18194a2 != null) {
                interfaceC18194a2.mo77269a(th.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m77328a(C18291s c18291s) {
        ServiceConnectionC18290r serviceConnectionC18290r;
        Context context = c18291s.f67859a;
        if (context == null || (serviceConnectionC18290r = c18291s.f67860b) == null) {
            return;
        }
        try {
            context.unbindService(serviceConnectionC18290r);
        } catch (Throwable unused) {
        }
        c18291s.f67861c = null;
        c18291s.f67859a = null;
        c18291s.f67862d = null;
    }
}
