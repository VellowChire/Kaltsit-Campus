package com.smartdigimkt.p1417u3;

import com.smartdigimkt.p1331g3.C17980d;
import com.smartdigimkt.p1331g3.C17986j;
import com.smartdigimkt.p1367m3.C18241d;
import com.smartdigimkt.p1380o4.InterfaceC18415c;
import com.smartdigimkt.p1440y2.C19229g;

/* JADX INFO: renamed from: com.smartdigimkt.u3.q */
/* JADX INFO: loaded from: classes6.dex */
public final class C19038q implements InterfaceC18415c {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18241d f70224a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C19040s f70225b;

    public C19038q(C19040s c19040s, C18241d c18241d) {
        this.f70225b = c19040s;
        this.f70224a = c18241d;
    }

    @Override // com.smartdigimkt.p1380o4.InterfaceC18415c
    /* JADX INFO: renamed from: a */
    public final void mo77399a(Object obj) {
        String str = this.f70225b.f70229a;
        this.f70224a.getClass();
        C17986j.m76975a(C17980d.m76955a(C19229g.m78213f().m78225d())).m76976a(this.f70224a);
        this.f70225b.f70230b.decrementAndGet();
    }

    @Override // com.smartdigimkt.p1380o4.InterfaceC18415c
    /* JADX INFO: renamed from: a */
    public final void mo77400a(Throwable th) {
        String str = this.f70225b.f70229a;
        this.f70224a.getClass();
        th.getMessage();
        this.f70225b.f70230b.decrementAndGet();
    }
}
