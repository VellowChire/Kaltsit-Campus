package p007cj.mobile.p013jt.core.splash;

import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.core.controller.C2413b;
import p007cj.mobile.p013jt.core.interfaces.AbstractC2427c;
import p007cj.mobile.p013jt.core.modle.AdError;
import p007cj.mobile.p013jt.core.modle.IJuTuiBiddingAdData;
import p007cj.mobile.p013jt.core.utils.C2634b;

/* JADX INFO: renamed from: cj.mobile.jt.core.splash.f */
/* JADX INFO: loaded from: classes.dex */
public final class C2547f extends AbstractC2427c {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2548g f3909a;

    public C2547f(C2548g c2548g) {
        this.f3909a = c2548g;
    }

    @Override // p007cj.mobile.p013jt.core.interfaces.AbstractC2427c, p007cj.mobile.p013jt.core.interfaces.InterfaceC2439o
    public final void onAdClicked() {
        C2168a.m1335a("onAdvertClick");
        JuTuiSplashListener juTuiSplashListener = this.f3909a.f3910a;
        if (juTuiSplashListener != null) {
            juTuiSplashListener.onAdClicked();
        }
    }

    @Override // p007cj.mobile.p013jt.core.interfaces.AbstractC2427c, p007cj.mobile.p013jt.core.interfaces.InterfaceC2439o
    public final void onAdDismissed() {
        C2413b c2413b = this.f3909a.f3911b;
        if (c2413b != null) {
            c2413b.m1627c();
        }
        C2168a.m1335a("onAdvertDismiss");
        JuTuiSplashListener juTuiSplashListener = this.f3909a.f3910a;
        if (juTuiSplashListener != null) {
            juTuiSplashListener.onAdDismissed();
        }
        C2548g c2548g = this.f3909a;
        if (c2548g.f3916g) {
            return;
        }
        c2548g.f3916g = true;
        c2548g.f3912c.m1624a();
        c2548g.f3911b.f3529a.clear();
        c2548g.f3913d.m1805a();
        c2548g.f3910a = null;
        c2548g.f3915f = false;
        c2548g.f3914e = false;
    }

    @Override // p007cj.mobile.p013jt.core.interfaces.AbstractC2427c, p007cj.mobile.p013jt.core.interfaces.InterfaceC2426b
    /* JADX INFO: renamed from: onAdLoaded */
    public final void mo1638a(IJuTuiBiddingAdData iJuTuiBiddingAdData) {
        C2168a.m1335a("onAdvertLoadSuccess");
        C2413b c2413b = this.f3909a.f3911b;
        if (c2413b != null) {
            c2413b.m1625a();
        }
        JuTuiSplashListener juTuiSplashListener = this.f3909a.f3910a;
        if (juTuiSplashListener != null) {
            juTuiSplashListener.onAdLoaded(iJuTuiBiddingAdData);
        }
        C2634b c2634b = this.f3909a.f3913d;
        if (c2634b != null) {
            c2634b.f4185a = true;
            this.f3909a.f3913d.m1807b();
        }
        this.f3909a.f3914e = true;
    }

    @Override // p007cj.mobile.p013jt.core.interfaces.AbstractC2427c, p007cj.mobile.p013jt.core.interfaces.InterfaceC2439o
    public final void onAdPresent() {
        C2413b c2413b = this.f3909a.f3911b;
        if (c2413b != null) {
            c2413b.m1627c();
        }
        JuTuiSplashListener juTuiSplashListener = this.f3909a.f3910a;
        if (juTuiSplashListener != null) {
            juTuiSplashListener.onAdPresent();
        }
        this.f3909a.f3915f = true;
    }

    @Override // p007cj.mobile.p013jt.core.interfaces.AbstractC2427c, p007cj.mobile.p013jt.core.interfaces.InterfaceC2439o
    public final void onShowError(AdError adError) {
        this.f3909a.f3911b.m1627c();
        C2168a.m1335a("onShowError");
        JuTuiSplashListener juTuiSplashListener = this.f3909a.f3910a;
        if (juTuiSplashListener != null) {
            juTuiSplashListener.onShowError(adError);
        }
    }

    @Override // p007cj.mobile.p013jt.core.interfaces.AbstractC2427c, p007cj.mobile.p013jt.core.interfaces.InterfaceC2426b
    /* JADX INFO: renamed from: a */
    public final void mo1637a(AdError adError) {
        C2168a.m1335a("onAdvertLoadFail " + adError.getMessage() + " index = " + adError.getCode());
        C2413b c2413b = this.f3909a.f3911b;
        if (c2413b != null) {
            c2413b.m1625a();
        }
        JuTuiSplashListener juTuiSplashListener = this.f3909a.f3910a;
        if (juTuiSplashListener != null) {
            juTuiSplashListener.onNoAd(adError);
        }
        C2634b c2634b = this.f3909a.f3913d;
        if (c2634b != null) {
            c2634b.f4185a = true;
            this.f3909a.f3913d.m1807b();
        }
    }
}
