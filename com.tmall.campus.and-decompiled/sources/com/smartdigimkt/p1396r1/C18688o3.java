package com.smartdigimkt.p1396r1;

import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.sdk.basead.p1406ui.MraidBannerATView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.o3 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18688o3 implements InterfaceC18731u3 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MraidBannerATView f68666a;

    public C18688o3(MraidBannerATView mraidBannerATView) {
        this.f68666a = mraidBannerATView;
    }

    @Override // com.smartdigimkt.p1396r1.InterfaceC18731u3
    /* JADX INFO: renamed from: a */
    public final void mo77552a(String str) {
        MraidBannerATView mraidBannerATView = this.f68666a;
        mraidBannerATView.f69039c.f66780l = str;
        mraidBannerATView.mo77723a(1, 13);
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
        MraidBannerATView mraidBannerATView = this.f68666a;
        mraidBannerATView.f69292I = true;
        synchronized (mraidBannerATView) {
            if (mraidBannerATView.f69292I && mraidBannerATView.f69293J && !mraidBannerATView.f69294K) {
                mraidBannerATView.f69294K = true;
                AbstractC19029h.m77921a(mraidBannerATView.f69039c, mraidBannerATView.f69038b);
            }
        }
        try {
            this.f68666a.m77791l();
        } catch (Throwable unused) {
        }
    }
}
