package com.anythink.odopt.p222a.p223a;

import android.app.KeyguardManager;
import android.content.Context;
import com.anythink.odopt.p222a.InterfaceC5547a;

/* JADX INFO: renamed from: com.anythink.odopt.a.a.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C5555d {

    /* JADX INFO: renamed from: a */
    private Context f20209a;

    /* JADX INFO: renamed from: b */
    private KeyguardManager f20210b;

    public C5555d(Context context) {
        this.f20209a = context;
    }

    /* JADX INFO: renamed from: a */
    public final void m17069a(InterfaceC5547a interfaceC5547a) {
        Context context = this.f20209a;
        if (context == null) {
            return;
        }
        if (this.f20210b == null) {
            this.f20210b = (KeyguardManager) context.getSystemService("keyguard");
        }
        KeyguardManager keyguardManager = this.f20210b;
        if (keyguardManager == null) {
            interfaceC5547a.mo17048a("KeyguardManager not found");
            return;
        }
        try {
            Object objInvoke = keyguardManager.getClass().getDeclaredMethod("obtainOaid", new Class[0]).invoke(this.f20210b, new Object[0]);
            if (objInvoke != null) {
                interfaceC5547a.mo17049a(objInvoke.toString(), false);
            } else {
                interfaceC5547a.mo17048a("CoolSea OAID obtain failed.");
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
