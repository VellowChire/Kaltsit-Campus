package com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1533h;

import android.annotation.SuppressLint;
import android.content.Context;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.C23273e;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.C23274f;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23271c;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23272d;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.h.r */
/* JADX INFO: loaded from: classes7.dex */
class C23293r implements InterfaceC23272d {

    /* JADX INFO: renamed from: a */
    private final Context f72727a;

    /* JADX INFO: renamed from: b */
    private Class<?> f72728b;

    /* JADX INFO: renamed from: c */
    private Object f72729c;

    @SuppressLint({"PrivateApi"})
    public C23293r(Context context) {
        this.f72727a = context;
        try {
            Class<?> cls = Class.forName("com.android.id.impl.IdProviderImpl");
            this.f72728b = cls;
            this.f72729c = cls.newInstance();
        } catch (Exception e) {
            C23274f.m79850a(e);
        }
    }

    /* JADX INFO: renamed from: b */
    private String m79885b() {
        return (String) this.f72728b.getMethod("getOAID", Context.class).invoke(this.f72729c, this.f72727a);
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23272d
    /* JADX INFO: renamed from: a */
    public void mo79848a(InterfaceC23271c interfaceC23271c) {
        if (this.f72727a == null || interfaceC23271c == null) {
            return;
        }
        if (this.f72728b == null || this.f72729c == null) {
            interfaceC23271c.mo79839a(new C23273e("Xiaomi IdProvider not exists"));
            return;
        }
        try {
            String strM79885b = m79885b();
            if (strM79885b == null || strM79885b.length() == 0) {
                throw new C23273e("OAID query failed");
            }
            C23274f.m79850a("OAID query success: " + strM79885b);
            interfaceC23271c.mo79840a(strM79885b);
        } catch (Exception e) {
            C23274f.m79850a(e);
            interfaceC23271c.mo79839a(e);
        }
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23272d
    /* JADX INFO: renamed from: a */
    public boolean mo79849a() {
        return this.f72729c != null;
    }
}
