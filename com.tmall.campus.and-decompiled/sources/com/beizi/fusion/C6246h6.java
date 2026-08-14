package com.beizi.fusion;

import android.app.KeyguardManager;
import android.content.Context;
import java.util.Objects;

/* JADX INFO: renamed from: com.beizi.fusion.h6 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6246h6 implements InterfaceC6001ae {

    /* JADX INFO: renamed from: a */
    private final Context f24370a;

    /* JADX INFO: renamed from: b */
    private final KeyguardManager f24371b;

    public C6246h6(Context context) {
        this.f24370a = context;
        this.f24371b = (KeyguardManager) context.getSystemService("keyguard");
    }

    @Override // com.beizi.fusion.InterfaceC6001ae
    /* JADX INFO: renamed from: a */
    public boolean mo19516a() {
        KeyguardManager keyguardManager;
        if (this.f24370a == null || (keyguardManager = this.f24371b) == null) {
            return false;
        }
        try {
            Object objInvoke = keyguardManager.getClass().getDeclaredMethod("isSupported", null).invoke(this.f24371b, null);
            Objects.requireNonNull(objInvoke);
            return ((Boolean) objInvoke).booleanValue();
        } catch (Exception e) {
            AbstractC6092bk.m20226a(e);
            return false;
        }
    }

    @Override // com.beizi.fusion.InterfaceC6001ae
    /* JADX INFO: renamed from: a */
    public void mo19515a(InterfaceC6391mc interfaceC6391mc) {
        if (this.f24370a == null || interfaceC6391mc == null) {
            return;
        }
        KeyguardManager keyguardManager = this.f24371b;
        if (keyguardManager == null) {
            interfaceC6391mc.mo23004a(new C6738wj("KeyguardManager not found"));
            return;
        }
        try {
            Object objInvoke = keyguardManager.getClass().getDeclaredMethod("obtainOaid", null).invoke(this.f24371b, null);
            if (objInvoke != null) {
                String string = objInvoke.toString();
                AbstractC6092bk.m20226a("OAID obtain success: " + string);
                interfaceC6391mc.mo23005a(string);
                return;
            }
            throw new C6738wj("OAID obtain failed");
        } catch (Exception e) {
            AbstractC6092bk.m20226a(e);
        }
    }
}
