package com.octopus.p1218ad.p1232d.p1233a.p1255b;

import android.app.KeyguardManager;
import android.content.Context;
import com.octopus.p1218ad.p1232d.p1233a.C17168e;
import com.octopus.p1218ad.p1232d.p1233a.C17169f;
import com.octopus.p1218ad.p1232d.p1233a.InterfaceC17166c;
import com.octopus.p1218ad.p1232d.p1233a.InterfaceC17167d;
import java.util.Objects;

/* JADX INFO: renamed from: com.octopus.ad.d.a.b.c */
/* JADX INFO: compiled from: CooseaImpl.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17152c implements InterfaceC17167d {

    /* JADX INFO: renamed from: a */
    private final Context f63037a;

    /* JADX INFO: renamed from: b */
    private final KeyguardManager f63038b;

    public C17152c(Context context) {
        this.f63037a = context;
        this.f63038b = (KeyguardManager) context.getSystemService("keyguard");
    }

    @Override // com.octopus.p1218ad.p1232d.p1233a.InterfaceC17167d
    /* JADX INFO: renamed from: a */
    public boolean mo74393a() {
        KeyguardManager keyguardManager;
        if (this.f63037a == null || (keyguardManager = this.f63038b) == null) {
            return false;
        }
        try {
            Object objInvoke = keyguardManager.getClass().getDeclaredMethod("isSupported", new Class[0]).invoke(this.f63038b, new Object[0]);
            Objects.requireNonNull(objInvoke);
            return ((Boolean) objInvoke).booleanValue();
        } catch (Exception e) {
            C17169f.m74406a(e);
            return false;
        }
    }

    @Override // com.octopus.p1218ad.p1232d.p1233a.InterfaceC17167d
    /* JADX INFO: renamed from: a */
    public void mo74392a(InterfaceC17166c interfaceC17166c) {
        if (this.f63037a == null || interfaceC17166c == null) {
            return;
        }
        KeyguardManager keyguardManager = this.f63038b;
        if (keyguardManager == null) {
            interfaceC17166c.mo74331a(new C17168e("KeyguardManager not found"));
            return;
        }
        try {
            Object objInvoke = keyguardManager.getClass().getDeclaredMethod("obtainOaid", new Class[0]).invoke(this.f63038b, new Object[0]);
            if (objInvoke == null) {
                throw new C17168e("OAID obtain failed");
            }
            String string = objInvoke.toString();
            C17169f.m74406a("OAID obtain success: " + string);
            interfaceC17166c.mo74332a(string);
        } catch (Exception e) {
            C17169f.m74406a(e);
        }
    }
}
