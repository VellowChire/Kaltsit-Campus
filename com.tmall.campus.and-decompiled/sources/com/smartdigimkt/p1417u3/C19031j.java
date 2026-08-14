package com.smartdigimkt.p1417u3;

import com.smartdigimkt.p1380o4.C18413a;
import com.smartdigimkt.p1380o4.InterfaceC18415c;
import com.smartdigimkt.p1442y4.AbstractC19261y;

/* JADX INFO: renamed from: com.smartdigimkt.u3.j */
/* JADX INFO: loaded from: classes6.dex */
public final class C19031j implements InterfaceC18415c {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C19033l f70197a;

    public C19031j(C19033l c19033l) {
        this.f70197a = c19033l;
    }

    @Override // com.smartdigimkt.p1380o4.InterfaceC18415c
    /* JADX INFO: renamed from: a */
    public final void mo77399a(Object obj) {
        if (obj instanceof C18413a) {
            this.f70197a.m77945a(((C18413a) obj).f68112d);
            C19033l c19033l = this.f70197a;
            c19033l.f70208i = false;
            AbstractC19261y.m78364a(c19033l.f70205f, "sdm_adx_rp_sdk", "LOG_SEND_TIME", System.currentTimeMillis());
        }
    }

    @Override // com.smartdigimkt.p1380o4.InterfaceC18415c
    /* JADX INFO: renamed from: a */
    public final void mo77400a(Throwable th) {
        this.f70197a.f70208i = false;
    }
}
