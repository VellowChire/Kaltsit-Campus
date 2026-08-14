package com.smartdigimkt.p1417u3;

import com.smartdigimkt.p1338h4.InterfaceC18021b;
import com.smartdigimkt.p1442y4.AbstractC19261y;
import com.smartdigimkt.sdk.api.AdError;

/* JADX INFO: renamed from: com.smartdigimkt.u3.i */
/* JADX INFO: loaded from: classes6.dex */
public final class C19030i implements InterfaceC18021b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C19033l f70196a;

    public C19030i(C19033l c19033l) {
        this.f70196a = c19033l;
    }

    @Override // com.smartdigimkt.p1338h4.InterfaceC18021b
    /* JADX INFO: renamed from: a */
    public final void mo76494a(int i) {
    }

    @Override // com.smartdigimkt.p1338h4.InterfaceC18021b
    /* JADX INFO: renamed from: a */
    public final void mo76495a(int i, Object obj) {
        try {
            this.f70196a.m77945a(((Integer) obj).intValue());
            C19033l c19033l = this.f70196a;
            c19033l.f70208i = false;
            AbstractC19261y.m78364a(c19033l.f70205f, "sdm_adx_rp_sdk", "LOG_SEND_TIME", System.currentTimeMillis());
        } catch (Throwable unused) {
            this.f70196a.f70208i = false;
        }
    }

    @Override // com.smartdigimkt.p1338h4.InterfaceC18021b
    /* JADX INFO: renamed from: a */
    public final void mo76496a(int i, String str, AdError adError) {
        this.f70196a.f70208i = false;
    }
}
