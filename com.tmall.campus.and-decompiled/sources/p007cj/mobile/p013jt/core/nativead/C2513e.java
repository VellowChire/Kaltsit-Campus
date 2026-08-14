package p007cj.mobile.p013jt.core.nativead;

import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.common.utils.InterfaceC2320i;
import p007cj.mobile.p013jt.core.modle.AdErrorCode;

/* JADX INFO: renamed from: cj.mobile.jt.core.nativead.e */
/* JADX INFO: loaded from: classes.dex */
public final class C2513e implements InterfaceC2320i {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2517i f3812a;

    public C2513e(C2517i c2517i) {
        this.f3812a = c2517i;
    }

    @Override // p007cj.mobile.p013jt.common.utils.InterfaceC2320i
    /* JADX INFO: renamed from: a */
    public final void mo1501a(boolean z) {
        if (!z) {
            this.f3812a.m1724a(AdErrorCode.RENDER_FAIL);
            return;
        }
        C2168a.m1335a("onAdExposed");
        NativeAdEventListener nativeAdEventListener = this.f3812a.f3838q;
        if (nativeAdEventListener != null) {
            nativeAdEventListener.onAdExposed();
        }
    }
}
