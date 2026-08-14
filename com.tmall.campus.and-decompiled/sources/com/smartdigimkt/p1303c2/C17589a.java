package com.smartdigimkt.p1303c2;

import com.smartdigimkt.p1330g2.InterfaceC17953e;
import com.smartdigimkt.p1396r1.InterfaceC18584b3;
import com.smartdigimkt.sdk.basead.p1406ui.CountDownView;

/* JADX INFO: renamed from: com.smartdigimkt.c2.a */
/* JADX INFO: loaded from: classes6.dex */
public final class C17589a implements InterfaceC17953e {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC17592d f65243a;

    public C17589a(AbstractC17592d abstractC17592d) {
        this.f65243a = abstractC17592d;
    }

    @Override // com.smartdigimkt.p1330g2.InterfaceC17953e
    /* JADX INFO: renamed from: a */
    public final void mo76567a(int i, int i2) {
        CountDownView countDownView = this.f65243a.f65259n;
        if (countDownView != null) {
            countDownView.setClickViewAlpha(1.0d);
        }
        if (this.f65243a.m76572b() != null && (this.f65243a.m76572b() instanceof InterfaceC18584b3)) {
            this.f65243a.m76572b().setClickViewAlpha(1.0d);
        }
        InterfaceC17953e interfaceC17953e = this.f65243a.f65249d;
        if (interfaceC17953e != null) {
            interfaceC17953e.mo76567a(i, i2);
        }
    }
}
