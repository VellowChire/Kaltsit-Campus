package p007cj.mobile.p013jt.common.oaid.impl;

import android.app.KeyguardManager;
import android.content.Context;
import java.util.Objects;
import p007cj.mobile.p013jt.common.oaid.C2188c;
import p007cj.mobile.p013jt.common.oaid.InterfaceC2187b;
import p007cj.mobile.p013jt.common.utils.C2355w0;

/* JADX INFO: renamed from: cj.mobile.jt.common.oaid.impl.e */
/* JADX INFO: loaded from: classes.dex */
public final class C2216e implements InterfaceC2187b {

    /* JADX INFO: renamed from: a */
    public final Context f3135a;

    /* JADX INFO: renamed from: b */
    public final KeyguardManager f3136b;

    public C2216e(Context context) {
        this.f3135a = context;
        this.f3136b = (KeyguardManager) context.getSystemService("keyguard");
    }

    @Override // p007cj.mobile.p013jt.common.oaid.InterfaceC2187b
    /* JADX INFO: renamed from: a */
    public final boolean mo1369a() {
        KeyguardManager keyguardManager;
        if (this.f3135a != null && (keyguardManager = this.f3136b) != null) {
            try {
                Object objInvoke = keyguardManager.getClass().getDeclaredMethod("isSupported", new Class[0]).invoke(this.f3136b, new Object[0]);
                Objects.requireNonNull(objInvoke);
                return ((Boolean) objInvoke).booleanValue();
            } catch (Exception unused) {
            }
        }
        return false;
    }

    @Override // p007cj.mobile.p013jt.common.oaid.InterfaceC2187b
    /* JADX INFO: renamed from: a */
    public final void mo1368a(C2355w0 c2355w0) {
        if (this.f3135a != null) {
            KeyguardManager keyguardManager = this.f3136b;
            if (keyguardManager == null) {
                c2355w0.mo1366a(new C2188c("KeyguardManager not found"));
                return;
            }
            try {
                Object objInvoke = keyguardManager.getClass().getDeclaredMethod("obtainOaid", new Class[0]).invoke(this.f3136b, new Object[0]);
                if (objInvoke != null) {
                    c2355w0.mo1367a(objInvoke.toString());
                    return;
                }
                throw new C2188c("OAID obtain failed");
            } catch (Exception unused) {
            }
        }
    }
}
