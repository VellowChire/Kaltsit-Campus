package com.smartdigimkt.p1396r1;

import com.smartdigimkt.p1341i1.C18052q;
import com.smartdigimkt.p1341i1.C18054s;
import com.smartdigimkt.p1343i3.AbstractC18079h;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.sdk.basead.p1406ui.MraidMediaView;
import com.smartdigimkt.sdk.basead.p1406ui.OwnNativeATView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.y3 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18759y3 implements InterfaceC18731u3 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MraidMediaView f68755a;

    public C18759y3(MraidMediaView mraidMediaView) {
        this.f68755a = mraidMediaView;
    }

    @Override // com.smartdigimkt.p1396r1.InterfaceC18731u3
    /* JADX INFO: renamed from: a */
    public final void mo77552a(String str) {
        InterfaceC18766z3 interfaceC18766z3 = this.f68755a.f69316l;
        if (interfaceC18766z3 != null) {
            C18054s c18054s = ((C18052q) interfaceC18766z3).f66698a;
            AbstractC18079h abstractC18079h = c18054s.f66702b;
            if (abstractC18079h != null) {
                abstractC18079h.f66780l = str;
            }
            c18054s.m77045a(c18054s.f66699F, 1, 13, false);
        }
    }

    @Override // com.smartdigimkt.p1396r1.InterfaceC18731u3
    /* JADX INFO: renamed from: b */
    public final void mo77553b() {
    }

    @Override // com.smartdigimkt.p1396r1.InterfaceC18731u3
    /* JADX INFO: renamed from: c */
    public final void mo77554c() {
    }

    @Override // com.smartdigimkt.p1396r1.InterfaceC18731u3
    /* JADX INFO: renamed from: a */
    public final void mo77551a() {
        C18054s c18054s;
        OwnNativeATView ownNativeATView;
        MraidMediaView mraidMediaView = this.f68755a;
        mraidMediaView.f69317m = true;
        synchronized (mraidMediaView) {
            if (mraidMediaView.f69317m && mraidMediaView.f69318n && !mraidMediaView.f69319o) {
                mraidMediaView.f69319o = true;
                AbstractC19029h.m77921a(mraidMediaView.f69072a, mraidMediaView.f69074c);
            }
        }
        InterfaceC18766z3 interfaceC18766z3 = this.f68755a.f69316l;
        if (interfaceC18766z3 == null || (ownNativeATView = (c18054s = ((C18052q) interfaceC18766z3).f66698a).f66683q) == null) {
            return;
        }
        c18054s.m77044a(ownNativeATView);
    }
}
