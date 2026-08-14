package com.smartdigimkt.p1396r1;

import com.smartdigimkt.p1304c3.C17612b;
import com.smartdigimkt.p1304c3.C17613c;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1343i3.AbstractC18079h;
import com.smartdigimkt.p1359l1.C18183t;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1419v.InterfaceC19077w;
import com.smartdigimkt.sdk.api.IOfferClickHandler;
import com.smartdigimkt.sdk.basead.p1406ui.BaseATView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.t */
/* JADX INFO: loaded from: classes6.dex */
public final class C18720t implements InterfaceC19077w {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18183t f68712a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BaseATView f68713b;

    public C18720t(BaseATView baseATView, C18183t c18183t) {
        this.f68713b = baseATView;
        this.f68712a = c18183t;
    }

    @Override // com.smartdigimkt.p1419v.InterfaceC19077w
    /* JADX INFO: renamed from: a */
    public final void mo77035a() {
        AbstractC18075d abstractC18075d;
        if (this.f68713b.f69043g) {
            return;
        }
        AbstractC18074c abstractC18074c = this.f68713b.f69039c;
        if ((abstractC18074c instanceof AbstractC18079h) && ((AbstractC18079h) abstractC18074c).m77164k()) {
            BaseATView baseATView = this.f68713b;
            AbstractC18074c abstractC18074c2 = baseATView.f69039c;
            if (abstractC18074c2 == null || (abstractC18075d = abstractC18074c2.f66791w) == null || abstractC18075d.f66815G1 != 2) {
                AbstractC19029h.m77940b(1, baseATView.f69038b, abstractC18074c2);
                return;
            }
            AbstractC19029h.m77940b(2, baseATView.f69038b, abstractC18074c2);
        }
        this.f68713b.mo77726a(this.f68712a);
        BaseATView baseATView2 = this.f68713b;
        if (baseATView2.f69036A) {
            return;
        }
        baseATView2.f69036A = true;
        AbstractC18074c abstractC18074c3 = baseATView2.f69039c;
        if ((abstractC18074c3 instanceof AbstractC18079h) && baseATView2.f69038b.f66597j == 67) {
            if (((AbstractC18079h) abstractC18074c3).m77163a(true, false)) {
                C17613c.m76582a(baseATView2.getContext()).m76578a(baseATView2.f69039c.f66765a, 1, 0);
            }
            if (((AbstractC18079h) baseATView2.f69039c).m77163a(false, false)) {
                C17612b.m76581a(baseATView2.getContext()).m76578a(baseATView2.f69039c.f66767b, 1, 0);
            }
        }
    }

    @Override // com.smartdigimkt.p1419v.InterfaceC19077w
    /* JADX INFO: renamed from: b */
    public final void mo77038b() {
        this.f68713b.mo77737i();
    }

    @Override // com.smartdigimkt.p1419v.InterfaceC19077w
    /* JADX INFO: renamed from: c */
    public final void mo77039c() {
        this.f68713b.mo77736h();
    }

    @Override // com.smartdigimkt.p1419v.InterfaceC19077w
    /* JADX INFO: renamed from: a */
    public final void mo77036a(boolean z) {
        AbstractC18074c abstractC18074c;
        AbstractC18075d abstractC18075d;
        if (this.f68713b.f69043g) {
            return;
        }
        AbstractC18074c abstractC18074c2 = this.f68713b.f69039c;
        if (!(abstractC18074c2 instanceof AbstractC18079h) || !((AbstractC18079h) abstractC18074c2).m77164k() || (abstractC18074c = this.f68713b.f69039c) == null || (abstractC18075d = abstractC18074c.f66791w) == null || abstractC18075d.f66815G1 == 2) {
            this.f68713b.mo77728a(z);
        }
    }

    @Override // com.smartdigimkt.p1419v.InterfaceC19077w
    /* JADX INFO: renamed from: a */
    public final boolean mo77037a(String str, IOfferClickHandler iOfferClickHandler) {
        return this.f68713b.mo77730a(str, iOfferClickHandler);
    }
}
