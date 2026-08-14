package com.smartdigimkt.p1369n;

import android.app.KeyguardManager;
import android.content.Context;
import com.smartdigimkt.p1363m.C18195b;

/* JADX INFO: renamed from: com.smartdigimkt.n.d */
/* JADX INFO: loaded from: classes6.dex */
public final class C18266d {

    /* JADX INFO: renamed from: a */
    public final Context f67824a;

    /* JADX INFO: renamed from: b */
    public KeyguardManager f67825b;

    public C18266d(Context context) {
        this.f67824a = context;
    }

    /* JADX INFO: renamed from: a */
    public final void m77315a(C18195b c18195b) {
        Context context = this.f67824a;
        if (context != null) {
            if (this.f67825b == null) {
                this.f67825b = (KeyguardManager) context.getSystemService("keyguard");
            }
            KeyguardManager keyguardManager = this.f67825b;
            if (keyguardManager == null) {
                c18195b.mo77269a("KeyguardManager not found");
                return;
            }
            try {
                Object objInvoke = keyguardManager.getClass().getDeclaredMethod("obtainOaid", null).invoke(this.f67825b, null);
                if (objInvoke != null) {
                    c18195b.mo77270a(objInvoke.toString(), false);
                } else {
                    c18195b.mo77269a("CoolSea OAID obtain failed.");
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }
}
