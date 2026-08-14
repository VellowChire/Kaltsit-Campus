package com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0;

import android.content.Context;
import android.text.TextUtils;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1533h.C23288m;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.a */
/* JADX INFO: loaded from: classes7.dex */
public final class C23269a implements InterfaceC23271c {

    /* JADX INFO: renamed from: a */
    private String f72678a;

    /* JADX INFO: renamed from: b */
    private String f72679b;

    private C23269a() {
    }

    /* JADX INFO: renamed from: a */
    public static void m79838a(Context context, InterfaceC23271c interfaceC23271c) {
        C23288m.m79877a(context).mo79848a(interfaceC23271c);
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23271c
    /* JADX INFO: renamed from: a */
    public void mo79839a(Exception exc) {
        C23274f.m79850a("Client id is " + this.f72678a);
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23271c
    /* JADX INFO: renamed from: a */
    public void mo79840a(String str) {
        if (TextUtils.isEmpty(str)) {
            mo79839a(new C23273e("OAID is empty"));
            return;
        }
        this.f72678a = str;
        this.f72679b = str;
        C23274f.m79850a("Client id is OAID/AAID: " + this.f72678a);
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23271c
    /* JADX INFO: renamed from: a */
    public boolean mo79841a() {
        return false;
    }
}
