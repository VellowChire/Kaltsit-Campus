package com.xiaomi.push;

/* JADX INFO: renamed from: com.xiaomi.push.iu */
/* JADX INFO: loaded from: classes8.dex */
public class C24393iu {

    /* JADX INFO: renamed from: a */
    public final AbstractC24401jb f77732a;

    /* JADX INFO: renamed from: a */
    public final C24410jk f77733a;

    public C24393iu(InterfaceC24403jd interfaceC24403jd) {
        C24410jk c24410jk = new C24410jk();
        this.f77733a = c24410jk;
        this.f77732a = interfaceC24403jd.mo85826a(c24410jk);
    }

    /* JADX INFO: renamed from: a */
    public void m85786a(InterfaceC24389iq interfaceC24389iq, byte[] bArr) {
        try {
            this.f77733a.m85839a(bArr);
            interfaceC24389iq.mo84780a(this.f77732a);
        } finally {
            this.f77732a.m85831k();
        }
    }
}
