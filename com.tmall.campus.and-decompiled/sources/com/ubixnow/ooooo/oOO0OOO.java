package com.ubixnow.ooooo;

import android.app.KeyguardManager;
import android.content.Context;
import java.util.Objects;

/* JADX INFO: compiled from: CooseaImpl.java */
/* JADX INFO: loaded from: classes8.dex */
public class oOO0OOO implements oOO0O00O {
    private final Context OooO00o;
    private final KeyguardManager OooO0O0;

    public oOO0OOO(Context context) {
        this.OooO00o = context;
        this.OooO0O0 = (KeyguardManager) context.getSystemService("keyguard");
    }

    @Override // com.ubixnow.ooooo.oOO0O00O
    public boolean OooO00o() {
        KeyguardManager keyguardManager;
        if (this.OooO00o == null || (keyguardManager = this.OooO0O0) == null) {
            return false;
        }
        try {
            Object objInvoke = keyguardManager.getClass().getDeclaredMethod("isSupported", new Class[0]).invoke(this.OooO0O0, new Object[0]);
            Objects.requireNonNull(objInvoke);
            return ((Boolean) objInvoke).booleanValue();
        } catch (Throwable th) {
            oOO0O0O0.OooO00o(th);
            return false;
        }
    }

    @Override // com.ubixnow.ooooo.oOO0O00O
    public void OooO00o(oOO0O000 ooo0o000) {
        if (this.OooO00o == null || ooo0o000 == null) {
            return;
        }
        KeyguardManager keyguardManager = this.OooO0O0;
        if (keyguardManager == null) {
            ooo0o000.OooO00o(new oOO0O0("KeyguardManager not found"));
            return;
        }
        try {
            Object objInvoke = keyguardManager.getClass().getDeclaredMethod("obtainOaid", new Class[0]).invoke(this.OooO0O0, new Object[0]);
            if (objInvoke != null) {
                String string = objInvoke.toString();
                oOO0O0O0.OooO00o("OAID obtain success: " + string);
                ooo0o000.OooO00o(string);
                return;
            }
            throw new oOO0O0("OAID obtain failed");
        } catch (Exception e) {
            oOO0O0O0.OooO00o(e);
        }
    }
}
