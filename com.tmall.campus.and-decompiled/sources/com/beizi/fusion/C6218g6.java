package com.beizi.fusion;

import android.app.KeyguardManager;
import android.content.Context;
import java.util.Objects;

/* JADX INFO: renamed from: com.beizi.fusion.g6 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6218g6 implements InterfaceC6816zd {

    /* JADX INFO: renamed from: a */
    private final Context f24142a;

    /* JADX INFO: renamed from: b */
    private final KeyguardManager f24143b;

    public C6218g6(Context context) {
        this.f24142a = context;
        this.f24143b = (KeyguardManager) context.getSystemService("keyguard");
    }

    @Override // com.beizi.fusion.InterfaceC6816zd
    /* JADX INFO: renamed from: a */
    public boolean mo19443a() {
        KeyguardManager keyguardManager;
        if (this.f24142a == null || (keyguardManager = this.f24143b) == null) {
            return false;
        }
        try {
            Object objInvoke = keyguardManager.getClass().getDeclaredMethod("isSupported", null).invoke(this.f24143b, null);
            Objects.requireNonNull(objInvoke);
            return ((Boolean) objInvoke).booleanValue();
        } catch (Exception e) {
            AbstractC6007ak.m19535a(e);
            return false;
        }
    }

    @Override // com.beizi.fusion.InterfaceC6816zd
    /* JADX INFO: renamed from: a */
    public void mo19442a(InterfaceC6363lc interfaceC6363lc) {
        if (this.f24142a == null || interfaceC6363lc == null) {
            return;
        }
        KeyguardManager keyguardManager = this.f24143b;
        if (keyguardManager == null) {
            interfaceC6363lc.mo22725a(new C6665vj("KeyguardManager not found"));
            return;
        }
        try {
            Object objInvoke = keyguardManager.getClass().getDeclaredMethod("obtainOaid", null).invoke(this.f24143b, null);
            if (objInvoke != null) {
                String string = objInvoke.toString();
                AbstractC6007ak.m19535a("OAID obtain success: " + string);
                interfaceC6363lc.mo22726a(string);
                return;
            }
            throw new C6665vj("OAID obtain failed");
        } catch (Exception e) {
            AbstractC6007ak.m19535a(e);
        }
    }
}
