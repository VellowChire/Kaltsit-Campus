package com.beizi.fusion;

import android.content.Context;

/* JADX INFO: renamed from: com.beizi.fusion.gb */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6223gb {

    /* JADX INFO: renamed from: a */
    protected final Context f24183a;

    /* JADX INFO: renamed from: b */
    private final boolean f24184b;

    public C6223gb(Context context, boolean z) {
        this.f24183a = context;
        this.f24184b = z;
    }

    /* JADX INFO: renamed from: a */
    public void m21480a(String str, InterfaceC6628ua interfaceC6628ua) {
        C6567s5 c6567s5Mo21479a = mo21479a(EnumC6206fm.GET, str, interfaceC6628ua);
        if (c6567s5Mo21479a != null) {
            c6567s5Mo21479a.m24425a(this.f24183a);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m21481a(String str, String str2, InterfaceC6628ua interfaceC6628ua) {
        C6567s5 c6567s5Mo21479a = mo21479a(EnumC6206fm.POST, str, interfaceC6628ua);
        if (c6567s5Mo21479a != null) {
            c6567s5Mo21479a.m24423a(str2.getBytes()).m24425a(this.f24183a);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m21482a(String str, byte[] bArr, InterfaceC6628ua interfaceC6628ua) {
        C6567s5 c6567s5Mo21479a = mo21479a(EnumC6206fm.STREAM, str, interfaceC6628ua);
        if (c6567s5Mo21479a != null) {
            c6567s5Mo21479a.m24423a(bArr).m24425a(this.f24183a);
        }
    }

    /* JADX INFO: renamed from: a */
    public C6567s5 mo21479a(EnumC6206fm enumC6206fm, String str, InterfaceC6628ua interfaceC6628ua) {
        C6567s5 c6567s5M24421a = new C6567s5().m24422a(this.f24184b).m24421a(interfaceC6628ua);
        if (EnumC6206fm.POST == enumC6206fm) {
            c6567s5M24421a.m24430c(str);
        }
        if (EnumC6206fm.GET == enumC6206fm) {
            c6567s5M24421a.m24429b(str);
        }
        if (EnumC6206fm.STREAM == enumC6206fm) {
            c6567s5M24421a.m24431d(str);
            c6567s5M24421a.m24428a("Content-Type", "application/octet-stream");
        }
        return c6567s5M24421a;
    }
}
