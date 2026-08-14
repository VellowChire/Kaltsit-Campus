package com.smartdigimkt.p1371n1;

import com.smartdigimkt.p1330g2.C17967q;
import com.smartdigimkt.p1359l1.C18183t;
import com.smartdigimkt.p1359l1.InterfaceC18164a;
import com.smartdigimkt.p1419v.InterfaceC19077w;
import com.smartdigimkt.sdk.api.IOfferClickHandler;

/* JADX INFO: renamed from: com.smartdigimkt.n1.i */
/* JADX INFO: loaded from: classes6.dex */
public final class C18310i implements InterfaceC19077w {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f67896a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f67897b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C18314m f67898c;

    public C18310i(C18314m c18314m, int i, int i2) {
        this.f67898c = c18314m;
        this.f67896a = i;
        this.f67897b = i2;
    }

    @Override // com.smartdigimkt.p1419v.InterfaceC19077w
    /* JADX INFO: renamed from: a */
    public final void mo77035a() {
        InterfaceC18164a interfaceC18164a = this.f67898c.f67902g;
        if (interfaceC18164a != null) {
            C18183t c18183t = new C18183t();
            int i = this.f67896a;
            int i2 = this.f67897b;
            c18183t.f67577a = i;
            c18183t.f67578b = i2;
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
        InterfaceC18164a interfaceC18164a = this.f67898c.f67902g;
        if (interfaceC18164a != null) {
            interfaceC18164a.onDeeplinkCallback(z);
        }
    }
}
