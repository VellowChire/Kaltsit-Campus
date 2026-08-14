package p007cj.mobile.p013jt.core.interstitial;

import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.core.controller.C2413b;
import p007cj.mobile.p013jt.core.interfaces.AbstractC2427c;
import p007cj.mobile.p013jt.core.modle.AdError;
import p007cj.mobile.p013jt.core.modle.IJuTuiBiddingAdData;
import p007cj.mobile.p013jt.core.utils.C2634b;

/* JADX INFO: renamed from: cj.mobile.jt.core.interstitial.a */
/* JADX INFO: loaded from: classes.dex */
public final class C2442a extends AbstractC2427c {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2451b f3604a;

    public C2442a(C2451b c2451b) {
        this.f3604a = c2451b;
    }

    @Override // p007cj.mobile.p013jt.core.interfaces.AbstractC2427c, p007cj.mobile.p013jt.core.interfaces.InterfaceC2439o
    public final void onAdClicked() {
        C2168a.m1335a("onAdvertClick");
        JuTuiInterstitialListener juTuiInterstitialListener = this.f3604a.f3621d;
        if (juTuiInterstitialListener != null) {
            juTuiInterstitialListener.onAdClicked();
        }
    }

    @Override // p007cj.mobile.p013jt.core.interfaces.AbstractC2427c, p007cj.mobile.p013jt.core.interfaces.InterfaceC2439o
    public final void onAdDismissed() {
        C2413b c2413b = this.f3604a.f3620c;
        if (c2413b != null) {
            c2413b.m1627c();
        }
        C2168a.m1335a("onAdvertDismiss");
        JuTuiInterstitialListener juTuiInterstitialListener = this.f3604a.f3621d;
        if (juTuiInterstitialListener != null) {
            juTuiInterstitialListener.onAdDismissed();
        }
        C2451b c2451b = this.f3604a;
        if (c2451b.f3624g) {
            return;
        }
        c2451b.f3624g = true;
        c2451b.f3618a.m1624a();
        c2451b.f3620c.f3529a.clear();
        c2451b.f3619b.m1805a();
        c2451b.f3621d = null;
        c2451b.f3623f = false;
        c2451b.f3622e = false;
    }

    @Override // p007cj.mobile.p013jt.core.interfaces.AbstractC2427c, p007cj.mobile.p013jt.core.interfaces.InterfaceC2426b
    /* JADX INFO: renamed from: onAdLoaded */
    public final void mo1638a(IJuTuiBiddingAdData iJuTuiBiddingAdData) {
        C2168a.m1335a("onAdvertLoadSuccess");
        C2413b c2413b = this.f3604a.f3620c;
        if (c2413b != null) {
            c2413b.m1625a();
        }
        JuTuiInterstitialListener juTuiInterstitialListener = this.f3604a.f3621d;
        if (juTuiInterstitialListener != null) {
            juTuiInterstitialListener.onAdLoaded(iJuTuiBiddingAdData);
        }
        C2634b c2634b = this.f3604a.f3619b;
        if (c2634b != null) {
            c2634b.f4185a = true;
            this.f3604a.f3619b.m1807b();
        }
        this.f3604a.f3622e = true;
    }

    @Override // p007cj.mobile.p013jt.core.interfaces.AbstractC2427c, p007cj.mobile.p013jt.core.interfaces.InterfaceC2439o
    public final void onAdPresent() {
        C2413b c2413b = this.f3604a.f3620c;
        if (c2413b != null) {
            c2413b.m1627c();
        }
        JuTuiInterstitialListener juTuiInterstitialListener = this.f3604a.f3621d;
        if (juTuiInterstitialListener != null) {
            juTuiInterstitialListener.onAdPresent();
        }
        this.f3604a.f3623f = true;
    }

    @Override // p007cj.mobile.p013jt.core.interfaces.AbstractC2427c, p007cj.mobile.p013jt.core.interfaces.InterfaceC2439o
    public final void onShowError(AdError adError) {
        this.f3604a.f3620c.m1627c();
        C2168a.m1335a("onShowError");
        JuTuiInterstitialListener juTuiInterstitialListener = this.f3604a.f3621d;
        if (juTuiInterstitialListener != null) {
            juTuiInterstitialListener.onShowError(adError);
        }
    }

    @Override // p007cj.mobile.p013jt.core.interfaces.AbstractC2427c, p007cj.mobile.p013jt.core.interfaces.InterfaceC2426b
    /* JADX INFO: renamed from: a */
    public final void mo1637a(AdError adError) {
        C2168a.m1335a("onAdvertLoadFail" + adError.getMessage() + " index = " + adError.getCode());
        C2413b c2413b = this.f3604a.f3620c;
        if (c2413b != null) {
            c2413b.m1625a();
        }
        JuTuiInterstitialListener juTuiInterstitialListener = this.f3604a.f3621d;
        if (juTuiInterstitialListener != null) {
            juTuiInterstitialListener.onNoAd(adError);
        }
        C2634b c2634b = this.f3604a.f3619b;
        if (c2634b != null) {
            c2634b.f4185a = true;
            this.f3604a.f3619b.m1807b();
        }
    }
}
