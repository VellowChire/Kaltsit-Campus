package com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1533h;

import android.app.KeyguardManager;
import android.content.Context;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.C23273e;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.C23274f;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23271c;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23272d;
import java.util.Objects;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.h.c */
/* JADX INFO: loaded from: classes7.dex */
public class C23278c implements InterfaceC23272d {

    /* JADX INFO: renamed from: a */
    private final Context f72692a;

    /* JADX INFO: renamed from: b */
    private final KeyguardManager f72693b;

    public C23278c(Context context) {
        this.f72692a = context;
        this.f72693b = (KeyguardManager) context.getSystemService("keyguard");
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23272d
    /* JADX INFO: renamed from: a */
    public void mo79848a(InterfaceC23271c interfaceC23271c) {
        if (this.f72692a == null || interfaceC23271c == null) {
            return;
        }
        KeyguardManager keyguardManager = this.f72693b;
        if (keyguardManager == null) {
            interfaceC23271c.mo79839a(new C23273e("KeyguardManager not found"));
            return;
        }
        try {
            Object objInvoke = keyguardManager.getClass().getDeclaredMethod("obtainOaid", new Class[0]).invoke(this.f72693b, new Object[0]);
            if (objInvoke == null) {
                throw new C23273e("OAID obtain failed");
            }
            String string = objInvoke.toString();
            C23274f.m79850a("OAID obtain success: " + string);
            interfaceC23271c.mo79840a(string);
        } catch (Exception e) {
            C23274f.m79850a(e);
        }
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23272d
    /* JADX INFO: renamed from: a */
    public boolean mo79849a() {
        KeyguardManager keyguardManager;
        if (this.f72692a == null || (keyguardManager = this.f72693b) == null) {
            return false;
        }
        try {
            Object objInvoke = keyguardManager.getClass().getDeclaredMethod("isSupported", new Class[0]).invoke(this.f72693b, new Object[0]);
            Objects.requireNonNull(objInvoke);
            return ((Boolean) objInvoke).booleanValue();
        } catch (Throwable th) {
            C23274f.m79850a(th);
            return false;
        }
    }
}
