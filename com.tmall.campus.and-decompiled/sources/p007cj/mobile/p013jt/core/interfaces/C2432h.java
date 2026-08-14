package p007cj.mobile.p013jt.core.interfaces;

import p007cj.mobile.p013jt.common.utils.InterfaceC2320i;
import p007cj.mobile.p013jt.core.modle.AdError;
import p007cj.mobile.p013jt.core.modle.AdErrorCode;

/* JADX INFO: renamed from: cj.mobile.jt.core.interfaces.h */
/* JADX INFO: loaded from: classes.dex */
public final class C2432h implements InterfaceC2320i {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC2320i f3569a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC2437m f3570b;

    public C2432h(AbstractC2437m abstractC2437m, C2430f c2430f) {
        this.f3570b = abstractC2437m;
        this.f3569a = c2430f;
    }

    @Override // p007cj.mobile.p013jt.common.utils.InterfaceC2320i
    /* JADX INFO: renamed from: a */
    public final void mo1501a(boolean z) {
        if (z) {
            this.f3569a.mo1501a(true);
            return;
        }
        InterfaceC2426b interfaceC2426b = this.f3570b.f3579c;
        if (interfaceC2426b != null) {
            interfaceC2426b.onShowError(new AdError.Builder().fromAdErrorCode(AdErrorCode.RENDER_FAIL).build());
        }
    }
}
