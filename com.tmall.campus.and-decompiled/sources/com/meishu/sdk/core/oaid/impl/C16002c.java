package com.meishu.sdk.core.oaid.impl;

import android.app.KeyguardManager;
import android.content.Context;
import com.meishu.sdk.core.oaid.InterfaceC15995a;
import com.meishu.sdk.core.oaid.InterfaceC15996b;
import com.meishu.sdk.core.oaid.OAIDException;
import com.meishu.sdk.core.utils.C16096l;
import java.util.Objects;

/* JADX INFO: renamed from: com.meishu.sdk.core.oaid.impl.c */
/* JADX INFO: compiled from: CooseaImpl.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16002c implements InterfaceC15996b {

    /* JADX INFO: renamed from: a */
    public final Context f59987a;

    /* JADX INFO: renamed from: b */
    public final KeyguardManager f59988b;

    public C16002c(Context context) {
        this.f59987a = context;
        this.f59988b = (KeyguardManager) context.getSystemService("keyguard");
    }

    @Override // com.meishu.sdk.core.oaid.InterfaceC15996b
    /* JADX INFO: renamed from: a */
    public boolean mo71759a() {
        KeyguardManager keyguardManager;
        if (this.f59987a == null || (keyguardManager = this.f59988b) == null) {
            return false;
        }
        try {
            Object objInvoke = keyguardManager.getClass().getDeclaredMethod("isSupported", new Class[0]).invoke(this.f59988b, new Object[0]);
            Objects.requireNonNull(objInvoke);
            return ((Boolean) objInvoke).booleanValue();
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.meishu.sdk.core.oaid.InterfaceC15996b
    /* JADX INFO: renamed from: a */
    public void mo71758a(InterfaceC15995a interfaceC15995a) {
        if (this.f59987a == null || interfaceC15995a == null) {
            return;
        }
        KeyguardManager keyguardManager = this.f59988b;
        if (keyguardManager == null) {
            ((C16096l) interfaceC15995a).m71925a(new OAIDException("KeyguardManager not found"));
            return;
        }
        try {
            Object objInvoke = keyguardManager.getClass().getDeclaredMethod("obtainOaid", new Class[0]).invoke(this.f59988b, new Object[0]);
            if (objInvoke != null) {
                ((C16096l) interfaceC15995a).m71926a(objInvoke.toString());
                return;
            }
            throw new OAIDException("OAID obtain failed");
        } catch (Exception unused) {
        }
    }
}
