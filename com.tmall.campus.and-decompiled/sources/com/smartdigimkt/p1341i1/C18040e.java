package com.smartdigimkt.p1341i1;

import com.smartdigimkt.p1330g2.C17967q;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1343i3.AbstractC18079h;
import com.smartdigimkt.p1359l1.C18183t;
import com.smartdigimkt.p1359l1.InterfaceC18164a;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1419v.InterfaceC19077w;
import com.smartdigimkt.sdk.api.IOfferClickHandler;

/* JADX INFO: renamed from: com.smartdigimkt.i1.e */
/* JADX INFO: loaded from: classes6.dex */
public final class C18040e implements InterfaceC19077w {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f66667a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f66668b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC18047l f66669c;

    public C18040e(AbstractC18047l abstractC18047l, int i, int i2) {
        this.f66669c = abstractC18047l;
        this.f66667a = i;
        this.f66668b = i2;
    }

    @Override // com.smartdigimkt.p1419v.InterfaceC19077w
    /* JADX INFO: renamed from: a */
    public final void mo77035a() {
        if (this.f66669c.f66682p) {
            return;
        }
        AbstractC18079h abstractC18079h = this.f66669c.f66702b;
        if (abstractC18079h != null && abstractC18079h.m77164k()) {
            AbstractC18047l abstractC18047l = this.f66669c;
            AbstractC18079h abstractC18079h2 = abstractC18047l.f66702b;
            AbstractC18075d abstractC18075d = abstractC18079h2.f66791w;
            if (abstractC18075d == null || abstractC18075d.f66815G1 != 2) {
                AbstractC19029h.m77940b(1, abstractC18047l.f66703c, abstractC18079h2);
                return;
            }
            AbstractC19029h.m77940b(2, abstractC18047l.f66703c, abstractC18079h2);
        }
        AbstractC18047l abstractC18047l2 = this.f66669c;
        InterfaceC18164a interfaceC18164a = abstractC18047l2.f66705e;
        if (interfaceC18164a != null) {
            C18183t c18183t = new C18183t();
            int i = this.f66667a;
            int i2 = this.f66668b;
            c18183t.f67577a = i;
            c18183t.f67578b = i2;
            c18183t.f67581e = abstractC18047l2.f66703c.f66605r.f66820I0;
            interfaceC18164a.onAdClick(c18183t);
        }
    }

    @Override // com.smartdigimkt.p1419v.InterfaceC19077w
    /* JADX INFO: renamed from: a */
    public final boolean mo77037a(String str, IOfferClickHandler iOfferClickHandler) {
        return false;
    }

    @Override // com.smartdigimkt.p1419v.InterfaceC19077w
    /* JADX INFO: renamed from: b */
    public final void mo77038b() {
        this.f66669c.mo77055m();
    }

    @Override // com.smartdigimkt.p1419v.InterfaceC19077w
    /* JADX INFO: renamed from: c */
    public final void mo77039c() {
        C17967q c17967qM76943a = C17967q.m76943a();
        synchronized (c17967qM76943a.f66497b) {
            c17967qM76943a.f66499d = true;
        }
    }

    @Override // com.smartdigimkt.p1419v.InterfaceC19077w
    /* JADX INFO: renamed from: a */
    public final void mo77036a(boolean z) {
        InterfaceC18164a interfaceC18164a;
        AbstractC18075d abstractC18075d;
        if (this.f66669c.f66682p) {
            return;
        }
        AbstractC18079h abstractC18079h = this.f66669c.f66702b;
        if ((abstractC18079h == null || !abstractC18079h.m77164k() || (abstractC18075d = this.f66669c.f66702b.f66791w) == null || abstractC18075d.f66815G1 == 2) && (interfaceC18164a = this.f66669c.f66705e) != null) {
            interfaceC18164a.onDeeplinkCallback(z);
        }
    }
}
