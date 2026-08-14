package p007cj.mobile.p013jt.core.interfaces;

import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.common.utils.InterfaceC2320i;
import p007cj.mobile.p013jt.core.modle.AdError;
import p007cj.mobile.p013jt.core.modle.AdErrorCode;

/* JADX INFO: renamed from: cj.mobile.jt.core.interfaces.f */
/* JADX INFO: loaded from: classes.dex */
public final class C2430f implements InterfaceC2320i {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC2437m f3567a;

    public C2430f(AbstractC2437m abstractC2437m) {
        this.f3567a = abstractC2437m;
    }

    @Override // p007cj.mobile.p013jt.common.utils.InterfaceC2320i
    /* JADX INFO: renamed from: a */
    public final void mo1501a(boolean z) {
        if (z) {
            C2168a.m1335a("onAdPresent");
            this.f3567a.f3579c.onAdPresent();
        } else {
            this.f3567a.f3579c.onShowError(new AdError.Builder().fromAdErrorCode(AdErrorCode.RENDER_FAIL).build());
        }
    }
}
