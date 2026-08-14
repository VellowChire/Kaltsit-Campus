package com.smartdigimkt.p1396r1;

import com.anythink.core.common.inner.p124b.C4691b;
import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1419v.AbstractC19080z;
import com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView;
import com.smartdigimkt.sdk.basead.p1406ui.MraidEndCardView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.w3 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18745w3 implements InterfaceC18731u3 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MraidEndCardView f68739a;

    public C18745w3(MraidEndCardView mraidEndCardView) {
        this.f68739a = mraidEndCardView;
    }

    @Override // com.smartdigimkt.p1396r1.InterfaceC18731u3
    /* JADX INFO: renamed from: a */
    public final void mo77552a(String str) {
        InterfaceC18752x3 interfaceC18752x3 = this.f68739a.f69313f;
        if (interfaceC18752x3 != null) {
            String str2 = BaseScreenATView.TAG;
            BaseScreenATView baseScreenATView = ((C18742w0) interfaceC18752x3).f68735a;
            baseScreenATView.f69039c.f66780l = str;
            baseScreenATView.mo77723a(1, 13);
        }
    }

    @Override // com.smartdigimkt.p1396r1.InterfaceC18731u3
    /* JADX INFO: renamed from: b */
    public final void mo77553b() {
        InterfaceC18752x3 interfaceC18752x3 = this.f68739a.f69313f;
        if (interfaceC18752x3 != null) {
            C18742w0 c18742w0 = (C18742w0) interfaceC18752x3;
            BaseScreenATView baseScreenATView = c18742w0.f68735a;
            if (3 == baseScreenATView.f69084C) {
                AbstractC18074c abstractC18074c = baseScreenATView.f69039c;
                if (abstractC18074c.f66782n == 1 && abstractC18074c.m77082g()) {
                    return;
                }
                c18742w0.f68735a.m77753a(new C17633f(C4691b.f13856k, C4691b.f13834V));
                c18742w0.f68735a.mo77757c(5);
            }
        }
    }

    @Override // com.smartdigimkt.p1396r1.InterfaceC18731u3
    /* JADX INFO: renamed from: c */
    public final void mo77554c() {
        InterfaceC18752x3 interfaceC18752x3 = this.f68739a.f69313f;
    }

    @Override // com.smartdigimkt.p1396r1.InterfaceC18731u3
    /* JADX INFO: renamed from: a */
    public final void mo77551a() {
        InterfaceC18752x3 interfaceC18752x3 = this.f68739a.f69313f;
        if (interfaceC18752x3 != null) {
            C18742w0 c18742w0 = (C18742w0) interfaceC18752x3;
            BaseScreenATView baseScreenATView = c18742w0.f68735a;
            if (3 != baseScreenATView.f69084C || AbstractC19080z.m77995e(baseScreenATView.f69039c, baseScreenATView.f69038b)) {
                return;
            }
            BaseScreenATView baseScreenATView2 = c18742w0.f68735a;
            baseScreenATView2.m77724a(Math.max(0, baseScreenATView2.f69038b.f66605r.f66849S), new RunnableC18693p0(baseScreenATView2));
        }
    }
}
